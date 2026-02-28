// package frc.robot.commands;

// import java.util.function.BooleanSupplier;
// import java.util.function.DoubleSupplier;
// import edu.wpi.first.wpilibj2.command.Command;
// import frc.robot.Constants;
// import frc.robot.subsystems.RobotArmSubsystem;

// public class Arm_Extend_Cmd extends Command{
//     private final RobotArmSubsystem extender;
//     private final double ArmSpeed;

//     public Arm_Extend_Cmd(RobotArmSubsystem extender, double ArmSpeed){
//         this.ArmSpeed = ArmSpeed;
//         this.extender = extender;
//         addRequirements(extender);
//     }

//     @Override
//     public void initialize() {}

//     @Override
//     public void execute() {
//         extender.ArmOut(ArmSpeed);
//     }


    
// }