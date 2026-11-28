.class public final Lud/n;
.super Lod/b;
.source "MusicApp"


# static fields
.field public static final j:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# instance fields
.field public final b:Lud/w;

.field public final c:Lqd/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqd/f<",
            "*>;"
        }
    .end annotation
.end field

.field public final d:Lod/a;

.field public final e:Lud/a;

.field public f:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public g:Z

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lud/p;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Lud/v;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Class;

    .line 3
    .line 4
    sput-object v0, Lud/n;->j:[Ljava/lang/Class;

    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(Lqd/f;Lod/g;Lud/a;)V
    .locals 1

    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 9
    invoke-direct {p0, p2}, Lod/b;-><init>(Lod/g;)V

    const/4 p2, 0x0

    .line 10
    iput-object p2, p0, Lud/n;->b:Lud/w;

    .line 11
    iput-object p1, p0, Lud/n;->c:Lqd/f;

    if-nez p1, :cond_0

    .line 12
    iput-object p2, p0, Lud/n;->d:Lod/a;

    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p1}, Lqd/f;->c()Lod/a;

    move-result-object p1

    iput-object p1, p0, Lud/n;->d:Lod/a;

    .line 14
    :goto_0
    iput-object p3, p0, Lud/n;->e:Lud/a;

    .line 15
    iput-object v0, p0, Lud/n;->h:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Lud/w;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lud/w;->d:Lod/g;

    invoke-direct {p0, v0}, Lod/b;-><init>(Lod/g;)V

    .line 2
    iput-object p1, p0, Lud/n;->b:Lud/w;

    .line 3
    iget-object v0, p1, Lud/w;->a:Lod/u;

    iput-object v0, p0, Lud/n;->c:Lqd/f;

    .line 4
    invoke-virtual {v0}, Lqd/f;->c()Lod/a;

    move-result-object v0

    iput-object v0, p0, Lud/n;->d:Lod/a;

    .line 5
    iget-object v0, p1, Lud/w;->e:Lud/a;

    iput-object v0, p0, Lud/n;->e:Lud/a;

    .line 6
    iget-object p1, p1, Lud/w;->g:Lod/a;

    invoke-virtual {p1, v0}, Lod/a;->r(Lde/f;)Lud/v;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 7
    invoke-virtual {p1, v0, v1}, Lod/a;->s(Lde/f;Lud/v;)Lud/v;

    move-result-object v1

    .line 8
    :cond_0
    iput-object v1, p0, Lud/n;->i:Lud/v;

    return-void
.end method

.method public static d(Lqd/f;Lod/g;Lud/a;)Lud/n;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqd/f<",
            "*>;",
            "Lod/g;",
            "Lud/a;",
            ")",
            "Lud/n;"
        }
    .end annotation

    .line 1
    new-instance v0, Lud/n;

    .line 2
    .line 3
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, p2}, Lud/n;-><init>(Lqd/f;Lod/g;Lud/a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lud/p;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lud/n;->h:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lud/n;->b:Lud/w;

    .line 6
    .line 7
    iget-boolean v1, v0, Lud/w;->j:Z

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lud/w;->f()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, v0, Lud/w;->k:Ljava/util/LinkedHashMap;

    .line 15
    .line 16
    new-instance v1, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lud/n;->h:Ljava/util/List;

    .line 26
    .line 27
    :cond_1
    iget-object p0, p0, Lud/n;->h:Ljava/util/List;

    .line 28
    .line 29
    return-object p0
.end method

.method public final b()Lhd/i$d;
    .locals 2

    .line 1
    iget-object v0, p0, Lud/n;->e:Lud/a;

    .line 2
    .line 3
    iget-object v1, p0, Lud/n;->d:Lod/a;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lod/a;->h(Lde/f;)Lhd/i$d;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    iget-object v0, v0, Lud/a;->c:Ljava/lang/Class;

    .line 16
    .line 17
    iget-object p0, p0, Lud/n;->c:Lqd/f;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lqd/f;->d(Ljava/lang/Class;)Lhd/i$d;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_2

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    invoke-virtual {v1, p0}, Lhd/i$d;->d(Lhd/i$d;)Lhd/i$d;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_2
    return-object v1
.end method

.method public final c()Lud/g;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, Lud/n;->b:Lud/w;

    .line 3
    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-boolean v1, p0, Lud/w;->j:Z

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lud/w;->f()V

    .line 12
    .line 13
    .line 14
    :cond_1
    iget-object v1, p0, Lud/w;->p:Ljava/util/LinkedList;

    .line 15
    .line 16
    if-eqz v1, :cond_3

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x1

    .line 24
    if-gt v1, v3, :cond_2

    .line 25
    .line 26
    iget-object p0, p0, Lud/w;->p:Ljava/util/LinkedList;

    .line 27
    .line 28
    invoke-virtual {p0, v2}, Ljava/util/LinkedList;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Lud/g;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_2
    iget-object v1, p0, Lud/w;->p:Ljava/util/LinkedList;

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/util/LinkedList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v2, p0, Lud/w;->p:Ljava/util/LinkedList;

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Ljava/util/LinkedList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    filled-new-array {v1, v2}, [Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const-string v2, "Multiple \'as-value\' properties defined (%s vs %s)"

    .line 52
    .line 53
    invoke-virtual {p0, v2, v1}, Lud/w;->g(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    throw v0

    .line 57
    :cond_3
    :goto_0
    return-object v0
.end method
