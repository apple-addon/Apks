.class public final enum Lzh/a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lzh/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lzh/a;

.field public static final enum BUFFER:Lzh/a;

.field public static final enum DROP:Lzh/a;

.field public static final enum ERROR:Lzh/a;

.field public static final enum LATEST:Lzh/a;

.field public static final enum MISSING:Lzh/a;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lzh/a;

    .line 2
    .line 3
    const-string v1, "MISSING"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lzh/a;->MISSING:Lzh/a;

    .line 10
    .line 11
    new-instance v1, Lzh/a;

    .line 12
    .line 13
    const-string v2, "ERROR"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lzh/a;->ERROR:Lzh/a;

    .line 20
    .line 21
    new-instance v2, Lzh/a;

    .line 22
    .line 23
    const-string v3, "BUFFER"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lzh/a;->BUFFER:Lzh/a;

    .line 30
    .line 31
    new-instance v3, Lzh/a;

    .line 32
    .line 33
    const-string v4, "DROP"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lzh/a;->DROP:Lzh/a;

    .line 40
    .line 41
    new-instance v4, Lzh/a;

    .line 42
    .line 43
    const-string v5, "LATEST"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Lzh/a;->LATEST:Lzh/a;

    .line 50
    .line 51
    filled-new-array {v0, v1, v2, v3, v4}, [Lzh/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lzh/a;->$VALUES:[Lzh/a;

    .line 56
    .line 57
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lzh/a;
    .locals 1

    .line 1
    const-class v0, Lzh/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lzh/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lzh/a;
    .locals 1

    .line 1
    sget-object v0, Lzh/a;->$VALUES:[Lzh/a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lzh/a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lzh/a;

    .line 8
    .line 9
    return-object v0
.end method
