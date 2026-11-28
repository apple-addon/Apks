.class public final enum Lhd/A$b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhd/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lhd/A$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lhd/A$b;

.field public static final enum CLASS:Lhd/A$b;

.field public static final enum CUSTOM:Lhd/A$b;

.field public static final enum MINIMAL_CLASS:Lhd/A$b;

.field public static final enum NAME:Lhd/A$b;

.field public static final enum NONE:Lhd/A$b;


# instance fields
.field private final _defaultPropertyName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lhd/A$b;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lhd/A$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lhd/A$b;->NONE:Lhd/A$b;

    .line 11
    .line 12
    new-instance v1, Lhd/A$b;

    .line 13
    .line 14
    const-string v2, "@class"

    .line 15
    .line 16
    const-string v4, "CLASS"

    .line 17
    .line 18
    const/4 v5, 0x1

    .line 19
    invoke-direct {v1, v4, v5, v2}, Lhd/A$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sput-object v1, Lhd/A$b;->CLASS:Lhd/A$b;

    .line 23
    .line 24
    new-instance v2, Lhd/A$b;

    .line 25
    .line 26
    const-string v4, "@c"

    .line 27
    .line 28
    const-string v5, "MINIMAL_CLASS"

    .line 29
    .line 30
    const/4 v6, 0x2

    .line 31
    invoke-direct {v2, v5, v6, v4}, Lhd/A$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sput-object v2, Lhd/A$b;->MINIMAL_CLASS:Lhd/A$b;

    .line 35
    .line 36
    new-instance v4, Lhd/A$b;

    .line 37
    .line 38
    const-string v5, "@type"

    .line 39
    .line 40
    const-string v6, "NAME"

    .line 41
    .line 42
    const/4 v7, 0x3

    .line 43
    invoke-direct {v4, v6, v7, v5}, Lhd/A$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sput-object v4, Lhd/A$b;->NAME:Lhd/A$b;

    .line 47
    .line 48
    new-instance v5, Lhd/A$b;

    .line 49
    .line 50
    const-string v6, "CUSTOM"

    .line 51
    .line 52
    const/4 v7, 0x4

    .line 53
    invoke-direct {v5, v6, v7, v3}, Lhd/A$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sput-object v5, Lhd/A$b;->CUSTOM:Lhd/A$b;

    .line 57
    .line 58
    filled-new-array {v0, v1, v2, v4, v5}, [Lhd/A$b;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sput-object v0, Lhd/A$b;->$VALUES:[Lhd/A$b;

    .line 63
    .line 64
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lhd/A$b;->_defaultPropertyName:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lhd/A$b;
    .locals 1

    .line 1
    const-class v0, Lhd/A$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/A$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lhd/A$b;
    .locals 1

    .line 1
    sget-object v0, Lhd/A$b;->$VALUES:[Lhd/A$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lhd/A$b;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lhd/A$b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lhd/A$b;->_defaultPropertyName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
