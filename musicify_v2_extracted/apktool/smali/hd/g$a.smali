.class public final enum Lhd/g$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhd/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lhd/g$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lhd/g$a;

.field public static final enum DEFAULT:Lhd/g$a;

.field public static final enum DELEGATING:Lhd/g$a;

.field public static final enum DISABLED:Lhd/g$a;

.field public static final enum PROPERTIES:Lhd/g$a;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lhd/g$a;

    .line 2
    .line 3
    const-string v1, "DEFAULT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lhd/g$a;->DEFAULT:Lhd/g$a;

    .line 10
    .line 11
    new-instance v1, Lhd/g$a;

    .line 12
    .line 13
    const-string v2, "DELEGATING"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lhd/g$a;->DELEGATING:Lhd/g$a;

    .line 20
    .line 21
    new-instance v2, Lhd/g$a;

    .line 22
    .line 23
    const-string v3, "PROPERTIES"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lhd/g$a;->PROPERTIES:Lhd/g$a;

    .line 30
    .line 31
    new-instance v3, Lhd/g$a;

    .line 32
    .line 33
    const-string v4, "DISABLED"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lhd/g$a;->DISABLED:Lhd/g$a;

    .line 40
    .line 41
    filled-new-array {v0, v1, v2, v3}, [Lhd/g$a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lhd/g$a;->$VALUES:[Lhd/g$a;

    .line 46
    .line 47
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lhd/g$a;
    .locals 1

    .line 1
    const-class v0, Lhd/g$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/g$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lhd/g$a;
    .locals 1

    .line 1
    sget-object v0, Lhd/g$a;->$VALUES:[Lhd/g$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lhd/g$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lhd/g$a;

    .line 8
    .line 9
    return-object v0
.end method
