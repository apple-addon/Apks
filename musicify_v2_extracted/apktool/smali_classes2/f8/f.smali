.class public final enum Lf8/f;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lf8/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lf8/f;",
        ">;",
        "Lf8/g;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lf8/f;

.field public static final enum DUMMY:Lf8/f;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lf8/f;

    .line 2
    .line 3
    const-string v1, "DUMMY"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lf8/f;->DUMMY:Lf8/f;

    .line 10
    .line 11
    filled-new-array {v0}, [Lf8/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lf8/f;->$VALUES:[Lf8/f;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lf8/f;
    .locals 1

    .line 1
    const-class v0, Lf8/f;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lf8/f;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lf8/f;
    .locals 1

    .line 1
    sget-object v0, Lf8/f;->$VALUES:[Lf8/f;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lf8/f;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lf8/f;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final g(LZ6/f;Z)V
    .locals 0

    .line 1
    return-void
.end method
