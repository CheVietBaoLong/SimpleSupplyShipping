package edu.uc.cs3003.medava;

public class Hospital {
   public Hospital(String hospitalName) {
      name = hospitalName;
   }

   void receive(Transporter t) {
      while (!t.isEmpty()) {
         Shippable unloaded = t.unload();
         System.out.println(String.format("Checking whether Hospital can receive %s.", unloaded.getMedicineName()));
         if (unloaded.getSchedule() != MedicineSchedule.Uncontrolled) {
            System.out.println(String.format("Hospital cannot receive controlled substances and %s is a %s.",
                  unloaded.getMedicineName(), unloaded.getSchedule().asString()));
         } else {
            System.out.println(String.format("Accepted a shipment of %s.", unloaded.getMedicineName()));
         }
      }
   }

   /*
   void receiveReflectively(Transporter t) {
      while (!t.isEmpty()) {
         try {
            Object unloaded = t.unload();
            Method getScheduleMethod = unloaded.getClass().getMethod("getSchedule");
            MedicineSchedule schedule = (MedicineSchedule) getScheduleMethod.invoke(unloaded);
            Method getMedicineNameMethod = unloaded.getClass().getMethod("getMedicineName");
            String medicineName = (String) getMedicineNameMethod.invoke(unloaded);
            System.out.println(String.format("Checking whether Hospital can receive %s.", medicineName));
            if (schedule != MedicineSchedule.Uncontrolled) {
               System.out.println(String.format("Hospital cannot receive controlled substances and %s is a %s.",
                     medicineName, schedule.asString()));
            } else {
               System.out.println(String.format("Accepted a shipment of %s.", medicineName));
            }
         } catch (NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException
               | InvocationTargetException e) {
            // The object does not expose the methods required by the hospital.
         }
      }
   }
   */

   public String name() {
      return name;
   }

   private String name;
}