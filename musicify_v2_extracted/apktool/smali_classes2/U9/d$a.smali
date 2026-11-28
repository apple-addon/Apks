.class public final enum LU9/d$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU9/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LU9/d$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LU9/d$a;

.field public static final enum SYNC_DELAY_PUSH_LOCAL_CHANGE_NOW:LU9/d$a;

.field public static final enum SYNC_DELAY_PUSH_LOCAL_CHANGE_SOON:LU9/d$a;

.field public static final enum SYNC_DELAY_PUSH_UNSCHEDULED_CHANGES:LU9/d$a;


# instance fields
.field private final delay:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LU9/d$a;

    .line 2
    .line 3
    const/16 v1, 0x708

    .line 4
    .line 5
    const-string v2, "SYNC_DELAY_PUSH_UNSCHEDULED_CHANGES"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, LU9/d$a;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LU9/d$a;->SYNC_DELAY_PUSH_UNSCHEDULED_CHANGES:LU9/d$a;

    .line 12
    .line 13
    new-instance v1, LU9/d$a;

    .line 14
    .line 15
    const-string v2, "SYNC_DELAY_PUSH_LOCAL_CHANGE_SOON"

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    const/16 v4, 0x14

    .line 19
    .line 20
    invoke-direct {v1, v2, v3, v4}, LU9/d$a;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    sput-object v1, LU9/d$a;->SYNC_DELAY_PUSH_LOCAL_CHANGE_SOON:LU9/d$a;

    .line 24
    .line 25
    new-instance v2, LU9/d$a;

    .line 26
    .line 27
    const-string v4, "SYNC_DELAY_PUSH_LOCAL_CHANGE_NOW"

    .line 28
    .line 29
    const/4 v5, 0x2

    .line 30
    invoke-direct {v2, v4, v5, v3}, LU9/d$a;-><init>(Ljava/lang/String;II)V

    .line 31
    .line 32
    .line 33
    sput-object v2, LU9/d$a;->SYNC_DELAY_PUSH_LOCAL_CHANGE_NOW:LU9/d$a;

    .line 34
    .line 35
    filled-new-array {v0, v1, v2}, [LU9/d$a;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, LU9/d$a;->$VALUES:[LU9/d$a;

    .line 40
    .line 41
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, LU9/d$a;->delay:I

    .line 5
    .line 6
    return-void
.end method

.method public static bridge synthetic a(LU9/d$a;)I
    .locals 0

    .line 1
    iget p0, p0, LU9/d$a;->delay:I

    .line 2
    .line 3
    return p0
.end method

.method public static valueOf(Ljava/lang/String;)LU9/d$a;
    .locals 1

    .line 1
    const-class v0, LU9/d$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LU9/d$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LU9/d$a;
    .locals 1

    .line 1
    sget-object v0, LU9/d$a;->$VALUES:[LU9/d$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [LU9/d$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LU9/d$a;

    .line 8
    .line 9
    return-object v0
.end method
