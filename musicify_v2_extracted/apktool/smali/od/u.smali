.class public final Lod/u;
.super Lqd/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lqd/g<",
        "Lod/v;",
        "Lod/u;",
        ">;"
    }
.end annotation


# static fields
.field public static final H:Lnd/e;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final x:Lnd/e;

.field public final y:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lnd/e;

    .line 2
    .line 3
    invoke-direct {v0}, Lnd/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lod/u;->H:Lnd/e;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lod/u;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2}, Lqd/g;-><init>(Lqd/g;I)V

    .line 5
    iput p3, p0, Lod/u;->y:I

    .line 6
    iget-object p1, p1, Lod/u;->x:Lnd/e;

    iput-object p1, p0, Lod/u;->x:Lnd/e;

    return-void
.end method

.method public constructor <init>(Lqd/a;Lwd/h;Lud/C;LBd/p;Lqd/d;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lqd/g;-><init>(Lqd/a;Lwd/h;Lud/C;LBd/p;Lqd/d;)V

    .line 2
    const-class p1, Lod/v;

    invoke-static {p1}, Lqd/f;->a(Ljava/lang/Class;)I

    move-result p1

    iput p1, p0, Lod/u;->y:I

    .line 3
    sget-object p1, Lod/u;->H:Lnd/e;

    iput-object p1, p0, Lod/u;->x:Lnd/e;

    return-void
.end method


# virtual methods
.method public final i(Lod/g;)Lud/n;
    .locals 5

    .line 1
    iget-object v0, p0, Lqd/f;->b:Lqd/a;

    .line 2
    .line 3
    iget-object v0, v0, Lqd/a;->a:Lud/o;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, Lud/o;->h1(Lod/g;)Lud/n;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v1, :cond_6

    .line 13
    .line 14
    invoke-virtual {p1}, Lod/g;->x1()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v1, :cond_4

    .line 20
    .line 21
    instance-of v1, p1, LAd/a;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    sget-object v1, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 27
    .line 28
    iget-object v1, p1, Lod/g;->b:Ljava/lang/Class;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Class;->getPackage()Ljava/lang/Package;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    if-nez v3, :cond_1

    .line 35
    .line 36
    move-object v3, v2

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-virtual {v3}, Ljava/lang/Package;->getName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    :goto_0
    if-eqz v3, :cond_4

    .line 43
    .line 44
    const-string v4, "java.lang"

    .line 45
    .line 46
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-nez v4, :cond_2

    .line 51
    .line 52
    const-string v4, "java.util"

    .line 53
    .line 54
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_4

    .line 59
    .line 60
    :cond_2
    const-class v3, Ljava/util/Collection;

    .line 61
    .line 62
    invoke-virtual {v3, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-nez v3, :cond_3

    .line 67
    .line 68
    const-class v3, Ljava/util/Map;

    .line 69
    .line 70
    invoke-virtual {v3, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    :cond_3
    invoke-static {p0, p1, p0}, Lud/o;->i1(Lqd/f;Lod/g;Lqd/f;)Lud/a;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-static {p0, p1, v1}, Lud/n;->d(Lqd/f;Lod/g;Lud/a;)Lud/n;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    :cond_4
    :goto_1
    if-nez v2, :cond_5

    .line 85
    .line 86
    invoke-static {p0, p1, p0}, Lud/o;->i1(Lqd/f;Lod/g;Lqd/f;)Lud/a;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    new-instance v2, Lud/w;

    .line 91
    .line 92
    invoke-direct {v2, p1, p0, v1}, Lud/w;-><init>(Lod/g;Lod/u;Lud/a;)V

    .line 93
    .line 94
    .line 95
    new-instance p0, Lud/n;

    .line 96
    .line 97
    invoke-direct {p0, v2}, Lud/n;-><init>(Lud/w;)V

    .line 98
    .line 99
    .line 100
    move-object v2, p0

    .line 101
    :cond_5
    iget-object p0, v0, Lud/o;->b:LBd/j;

    .line 102
    .line 103
    invoke-virtual {p0, p1, v2}, LBd/j;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    return-object v2

    .line 107
    :cond_6
    return-object v1
.end method

.method public final j(Lod/v;)Z
    .locals 0

    .line 1
    iget p0, p0, Lod/u;->y:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lod/v;->e()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    and-int/2addr p0, p1

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method
