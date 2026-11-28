.class public interface abstract LXb/Q0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final A6:I = 0xea

.field public static final B6:I = 0x17e6

.field public static final C6:[I

.field public static final D6:[Ljava/lang/String;

.field public static final t6:I = 0x0

.field public static final u6:I = 0x5

.field public static final v6:I = 0x47

.field public static final w6:I = 0xe6

.field public static final x6:I = 0xe7

.field public static final y6:I = 0xe8

.field public static final z6:I = 0xe9


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, LXb/Q0;->C6:[I

    .line 9
    .line 10
    const-string v8, "More data is available."

    .line 11
    .line 12
    const-string v9, "The list of servers for this workgroup is not currently available."

    .line 13
    .line 14
    const-string v1, "The operation completed successfully."

    .line 15
    .line 16
    const-string v2, "Access is denied."

    .line 17
    .line 18
    const-string v3, "No more connections can be made to this remote computer at this time because there are already as many connections as the computer can accept."

    .line 19
    .line 20
    const-string v4, "The pipe state is invalid."

    .line 21
    .line 22
    const-string v5, "All pipe instances are busy."

    .line 23
    .line 24
    const-string v6, "The pipe is being closed."

    .line 25
    .line 26
    const-string v7, "No process is on the other end of the pipe."

    .line 27
    .line 28
    filled-new-array/range {v1 .. v9}, [Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, LXb/Q0;->D6:[Ljava/lang/String;

    .line 33
    .line 34
    return-void

    .line 35
    :array_0
    .array-data 4
        0x0
        0x5
        0x47
        0xe6
        0xe7
        0xe8
        0xe9
        0xea
        0x17e6
    .end array-data
.end method
