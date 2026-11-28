.class public final enum LM5/i;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LM5/i;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LM5/i;

.field public static final enum CANCEL_AND_REENQUEUE:LM5/i;

.field public static final enum KEEP:LM5/i;

.field public static final enum REPLACE:LM5/i;
    .annotation runtime Lai/d;
    .end annotation
.end field

.field public static final enum UPDATE:LM5/i;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LM5/i;

    .line 2
    .line 3
    const-string v1, "REPLACE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LM5/i;->REPLACE:LM5/i;

    .line 10
    .line 11
    new-instance v1, LM5/i;

    .line 12
    .line 13
    const-string v2, "KEEP"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LM5/i;->KEEP:LM5/i;

    .line 20
    .line 21
    new-instance v2, LM5/i;

    .line 22
    .line 23
    const-string v3, "UPDATE"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, LM5/i;->UPDATE:LM5/i;

    .line 30
    .line 31
    new-instance v3, LM5/i;

    .line 32
    .line 33
    const-string v4, "CANCEL_AND_REENQUEUE"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, LM5/i;->CANCEL_AND_REENQUEUE:LM5/i;

    .line 40
    .line 41
    filled-new-array {v0, v1, v2, v3}, [LM5/i;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, LM5/i;->$VALUES:[LM5/i;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, LM5/i;->$ENTRIES:Lhi/a;

    .line 52
    .line 53
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)LM5/i;
    .locals 1

    .line 1
    const-class v0, LM5/i;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LM5/i;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LM5/i;
    .locals 1

    .line 1
    sget-object v0, LM5/i;->$VALUES:[LM5/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LM5/i;

    .line 8
    .line 9
    return-object v0
.end method
