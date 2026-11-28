.class public final enum LB8/a$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LB8/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LB8/a$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LB8/a$a;

.field public static final enum ERROR_EXPLICIT_ITEM_DETECTED:LB8/a$a;

.field public static final enum ERROR_LOW_BANDWIDTH:LB8/a$a;

.field public static final enum ERROR_LOW_SPACE:LB8/a$a;

.field public static final enum SERVER_CONSTRAINT_ERROR:LB8/a$a;

.field public static final enum SERVER_ERROR_ITEMS:LB8/a$a;

.field public static final enum SERVER_SLOT_UNAVAILABLE:LB8/a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, LB8/a$a;

    .line 2
    .line 3
    const-string v1, "SERVER_ERROR_ITEMS"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LB8/a$a;->SERVER_ERROR_ITEMS:LB8/a$a;

    .line 10
    .line 11
    new-instance v1, LB8/a$a;

    .line 12
    .line 13
    const-string v2, "SERVER_SLOT_UNAVAILABLE"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LB8/a$a;->SERVER_SLOT_UNAVAILABLE:LB8/a$a;

    .line 20
    .line 21
    new-instance v2, LB8/a$a;

    .line 22
    .line 23
    const-string v3, "SERVER_CONSTRAINT_ERROR"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, LB8/a$a;->SERVER_CONSTRAINT_ERROR:LB8/a$a;

    .line 30
    .line 31
    new-instance v3, LB8/a$a;

    .line 32
    .line 33
    const-string v4, "ERROR_LOW_SPACE"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, LB8/a$a;->ERROR_LOW_SPACE:LB8/a$a;

    .line 40
    .line 41
    new-instance v4, LB8/a$a;

    .line 42
    .line 43
    const-string v5, "ERROR_LOW_BANDWIDTH"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v4, LB8/a$a;->ERROR_LOW_BANDWIDTH:LB8/a$a;

    .line 50
    .line 51
    new-instance v5, LB8/a$a;

    .line 52
    .line 53
    const-string v6, "ERROR_EXPLICIT_ITEM_DETECTED"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v5, LB8/a$a;->ERROR_EXPLICIT_ITEM_DETECTED:LB8/a$a;

    .line 60
    .line 61
    filled-new-array/range {v0 .. v5}, [LB8/a$a;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, LB8/a$a;->$VALUES:[LB8/a$a;

    .line 66
    .line 67
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, LB8/a$a;->$ENTRIES:Lhi/a;

    .line 72
    .line 73
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)LB8/a$a;
    .locals 1

    .line 1
    const-class v0, LB8/a$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LB8/a$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LB8/a$a;
    .locals 1

    .line 1
    sget-object v0, LB8/a$a;->$VALUES:[LB8/a$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LB8/a$a;

    .line 8
    .line 9
    return-object v0
.end method
