.class public final enum Lxj/q;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lxj/q;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lxj/q;

.field public static final enum IN:Lxj/q;

.field public static final enum INV:Lxj/q;

.field public static final enum OUT:Lxj/q;


# instance fields
.field private final presentation:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lxj/q;

    .line 2
    .line 3
    const-string v1, "in"

    .line 4
    .line 5
    const-string v2, "IN"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lxj/q;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lxj/q;->IN:Lxj/q;

    .line 12
    .line 13
    new-instance v1, Lxj/q;

    .line 14
    .line 15
    const-string v2, "out"

    .line 16
    .line 17
    const-string v3, "OUT"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v1, v3, v4, v2}, Lxj/q;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lxj/q;->OUT:Lxj/q;

    .line 24
    .line 25
    new-instance v2, Lxj/q;

    .line 26
    .line 27
    const-string v3, ""

    .line 28
    .line 29
    const-string v4, "INV"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-direct {v2, v4, v5, v3}, Lxj/q;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, Lxj/q;->INV:Lxj/q;

    .line 36
    .line 37
    filled-new-array {v0, v1, v2}, [Lxj/q;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lxj/q;->$VALUES:[Lxj/q;

    .line 42
    .line 43
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lxj/q;->$ENTRIES:Lhi/a;

    .line 48
    .line 49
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
    iput-object p3, p0, Lxj/q;->presentation:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lxj/q;
    .locals 1

    .line 1
    const-class v0, Lxj/q;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lxj/q;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lxj/q;
    .locals 1

    .line 1
    sget-object v0, Lxj/q;->$VALUES:[Lxj/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lxj/q;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lxj/q;->presentation:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
