.class public final enum Ljk/H;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljk/H$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ljk/H;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ljk/H;

.field public static final Companion:Ljk/H$a;

.field public static final enum SSL_3_0:Ljk/H;

.field public static final enum TLS_1_0:Ljk/H;

.field public static final enum TLS_1_1:Ljk/H;

.field public static final enum TLS_1_2:Ljk/H;

.field public static final enum TLS_1_3:Ljk/H;


# instance fields
.field private final javaName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Ljk/H;

    .line 2
    .line 3
    const-string v1, "TLSv1.3"

    .line 4
    .line 5
    const-string v2, "TLS_1_3"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Ljk/H;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Ljk/H;->TLS_1_3:Ljk/H;

    .line 12
    .line 13
    new-instance v1, Ljk/H;

    .line 14
    .line 15
    const-string v2, "TLSv1.2"

    .line 16
    .line 17
    const-string v3, "TLS_1_2"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v1, v3, v4, v2}, Ljk/H;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Ljk/H;->TLS_1_2:Ljk/H;

    .line 24
    .line 25
    new-instance v2, Ljk/H;

    .line 26
    .line 27
    const-string v3, "TLSv1.1"

    .line 28
    .line 29
    const-string v4, "TLS_1_1"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-direct {v2, v4, v5, v3}, Ljk/H;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, Ljk/H;->TLS_1_1:Ljk/H;

    .line 36
    .line 37
    new-instance v3, Ljk/H;

    .line 38
    .line 39
    const-string v4, "TLSv1"

    .line 40
    .line 41
    const-string v5, "TLS_1_0"

    .line 42
    .line 43
    const/4 v6, 0x3

    .line 44
    invoke-direct {v3, v5, v6, v4}, Ljk/H;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v3, Ljk/H;->TLS_1_0:Ljk/H;

    .line 48
    .line 49
    new-instance v4, Ljk/H;

    .line 50
    .line 51
    const-string v5, "SSLv3"

    .line 52
    .line 53
    const-string v6, "SSL_3_0"

    .line 54
    .line 55
    const/4 v7, 0x4

    .line 56
    invoke-direct {v4, v6, v7, v5}, Ljk/H;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v4, Ljk/H;->SSL_3_0:Ljk/H;

    .line 60
    .line 61
    filled-new-array {v0, v1, v2, v3, v4}, [Ljk/H;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Ljk/H;->$VALUES:[Ljk/H;

    .line 66
    .line 67
    new-instance v0, Ljk/H$a;

    .line 68
    .line 69
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 70
    .line 71
    .line 72
    sput-object v0, Ljk/H;->Companion:Ljk/H$a;

    .line 73
    .line 74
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
    iput-object p3, p0, Ljk/H;->javaName:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ljk/H;
    .locals 1

    .line 1
    const-class v0, Ljk/H;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljk/H;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ljk/H;
    .locals 1

    .line 1
    sget-object v0, Ljk/H;->$VALUES:[Ljk/H;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ljk/H;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ljk/H;->javaName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
