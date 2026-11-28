.class public abstract Lqd/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lqd/f<",
        "TT;>;>",
        "Ljava/lang/Object;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field public static final c:Lhd/i$d;

.field private static final serialVersionUID:J = 0x2L


# instance fields
.field public final a:I

.field public final b:Lqd/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lhd/p$b;->e:Lhd/p$b;

    .line 2
    .line 3
    sget-object v0, Lhd/i$d;->h:Lhd/i$d;

    .line 4
    .line 5
    sput-object v0, Lqd/f;->c:Lhd/i$d;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Lqd/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lqd/f;->b:Lqd/a;

    .line 3
    iput p2, p0, Lqd/f;->a:I

    return-void
.end method

.method public constructor <init>(Lqd/g;I)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iget-object p1, p1, Lqd/f;->b:Lqd/a;

    iput-object p1, p0, Lqd/f;->b:Lqd/a;

    .line 6
    iput p2, p0, Lqd/f;->a:I

    return-void
.end method

.method public static a(Ljava/lang/Class;)I
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<F:",
            "Ljava/lang/Enum<",
            "TF;>;:",
            "Lqd/b;",
            ">(",
            "Ljava/lang/Class<",
            "TF;>;)I"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, [Ljava/lang/Enum;

    .line 6
    .line 7
    array-length v0, p0

    .line 8
    const/4 v1, 0x0

    .line 9
    move v2, v1

    .line 10
    :goto_0
    if-ge v1, v0, :cond_1

    .line 11
    .line 12
    aget-object v3, p0, v1

    .line 13
    .line 14
    check-cast v3, Lqd/b;

    .line 15
    .line 16
    invoke-interface {v3}, Lqd/b;->a()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    invoke-interface {v3}, Lqd/b;->e()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    or-int/2addr v2, v3

    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return v2
.end method


# virtual methods
.method public final b(Ljava/lang/Class;)Lod/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lod/g;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lqd/f;->b:Lqd/a;

    .line 2
    .line 3
    iget-object p0, p0, Lqd/a;->c:LAd/n;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    sget-object v1, LAd/n;->d:LAd/m;

    .line 7
    .line 8
    invoke-virtual {p0, v0, p1, v1}, LAd/n;->b(LAd/c;Ljava/lang/reflect/Type;LAd/m;)Lod/g;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final c()Lod/a;
    .locals 1

    .line 1
    sget-object v0, Lod/n;->USE_ANNOTATIONS:Lod/n;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lqd/f;->g(Lod/n;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lqd/f;->b:Lqd/a;

    .line 10
    .line 11
    iget-object p0, p0, Lqd/a;->b:Lud/s;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, Lud/u;->a:Lud/u$a;

    .line 15
    .line 16
    return-object p0
.end method

.method public abstract d(Ljava/lang/Class;)Lhd/i$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lhd/i$d;"
        }
    .end annotation
.end method

.method public final e()V
    .locals 0

    .line 1
    iget-object p0, p0, Lqd/f;->b:Lqd/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final f(Lod/g;)Lud/n;
    .locals 2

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
    if-nez v1, :cond_0

    .line 13
    .line 14
    iget-object v0, v0, Lud/o;->b:LBd/j;

    .line 15
    .line 16
    iget-object v1, v0, LBd/j;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lud/n;

    .line 23
    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    invoke-static {p0, p1, p0}, Lud/o;->i1(Lqd/f;Lod/g;Lqd/f;)Lud/a;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {p0, p1, v1}, Lud/n;->d(Lqd/f;Lod/g;Lud/a;)Lud/n;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {v0, p1, p0}, LBd/j;->a(Ljava/io/Serializable;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_0
    return-object v1
.end method

.method public final g(Lod/n;)Z
    .locals 0

    .line 1
    iget p0, p0, Lqd/f;->a:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lod/n;->e()I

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
