.class public Lr7/U;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr7/U$o;,
        Lr7/U$p;,
        Lr7/U$m;,
        Lr7/U$j;,
        Lr7/U$l;,
        Lr7/U$i;,
        Lr7/U$k;,
        Lr7/U$q;,
        Lr7/U$n;
    }
.end annotation


# static fields
.field public static n:Ljava/util/Hashtable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Hashtable<",
            "Ljava/lang/Class;",
            "Ljava/lang/reflect/Method;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public a:Lr7/U$q;

.field public b:Lr7/U$q;

.field public c:Lr7/U$q;

.field public d:Lr7/U$q;

.field public e:Lr7/U$q;

.field public f:Lr7/U$n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lr7/U$n<",
            "[B>;"
        }
    .end annotation
.end field

.field public g:Lr7/U$n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lr7/U$n<",
            "Lr7/G;",
            ">;"
        }
    .end annotation
.end field

.field public h:Lr7/U$n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lr7/U$n<",
            "[B>;"
        }
    .end annotation
.end field

.field public i:Lr7/I;

.field public j:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Lr7/U$q;",
            ">;"
        }
    .end annotation
.end field

.field public k:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public l:Ljava/nio/ByteOrder;

.field public m:Lr7/G;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lr7/U;->n:Ljava/util/Hashtable;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lr7/I;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lr7/U$a;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p0, v1}, Lr7/U$a;-><init>(Lr7/U;I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lr7/U;->a:Lr7/U$q;

    .line 11
    .line 12
    new-instance v0, Lr7/U$b;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-direct {v0, p0, v1}, Lr7/U$b;-><init>(Lr7/U;I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lr7/U;->b:Lr7/U$q;

    .line 19
    .line 20
    new-instance v0, Lr7/U$c;

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    invoke-direct {v0, p0, v1}, Lr7/U$c;-><init>(Lr7/U;I)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lr7/U;->c:Lr7/U$q;

    .line 27
    .line 28
    new-instance v0, Lr7/U$d;

    .line 29
    .line 30
    const/4 v1, 0x4

    .line 31
    invoke-direct {v0, p0, v1}, Lr7/U$d;-><init>(Lr7/U;I)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lr7/U;->d:Lr7/U$q;

    .line 35
    .line 36
    new-instance v0, Lr7/U$e;

    .line 37
    .line 38
    const/16 v1, 0x8

    .line 39
    .line 40
    invoke-direct {v0, p0, v1}, Lr7/U$e;-><init>(Lr7/U;I)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Lr7/U;->e:Lr7/U$q;

    .line 44
    .line 45
    new-instance v0, Lr7/U$f;

    .line 46
    .line 47
    invoke-direct {v0, p0}, Lr7/U$f;-><init>(Lr7/U;)V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lr7/U;->f:Lr7/U$n;

    .line 51
    .line 52
    new-instance v0, Lr7/U$g;

    .line 53
    .line 54
    invoke-direct {v0, p0}, Lr7/U$g;-><init>(Lr7/U;)V

    .line 55
    .line 56
    .line 57
    iput-object v0, p0, Lr7/U;->g:Lr7/U$n;

    .line 58
    .line 59
    new-instance v0, Lr7/U$h;

    .line 60
    .line 61
    invoke-direct {v0, p0}, Lr7/U$h;-><init>(Lr7/U;)V

    .line 62
    .line 63
    .line 64
    iput-object v0, p0, Lr7/U;->h:Lr7/U$n;

    .line 65
    .line 66
    new-instance v0, Ljava/util/LinkedList;

    .line 67
    .line 68
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 72
    .line 73
    new-instance v0, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object v0, p0, Lr7/U;->k:Ljava/util/ArrayList;

    .line 79
    .line 80
    sget-object v0, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 81
    .line 82
    iput-object v0, p0, Lr7/U;->l:Ljava/nio/ByteOrder;

    .line 83
    .line 84
    new-instance v0, Lr7/G;

    .line 85
    .line 86
    invoke-direct {v0}, Lr7/G;-><init>()V

    .line 87
    .line 88
    .line 89
    iput-object v0, p0, Lr7/U;->m:Lr7/G;

    .line 90
    .line 91
    iput-object p1, p0, Lr7/U;->i:Lr7/I;

    .line 92
    .line 93
    invoke-interface {p1, p0}, Lr7/I;->m(Ls7/d;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public static synthetic a(Lr7/U;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lr7/U;->k:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static b(Lr7/Z;)Ljava/lang/reflect/Method;
    .locals 7

    .line 1
    sget-object v0, Lr7/U;->n:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/reflect/Method;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    array-length v1, v0

    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    :goto_0
    if-ge v3, v1, :cond_2

    .line 28
    .line 29
    aget-object v4, v0, v3

    .line 30
    .line 31
    invoke-virtual {v4}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    const-string v6, "tap"

    .line 36
    .line 37
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_1

    .line 42
    .line 43
    sget-object v0, Lr7/U;->n:Ljava/util/Hashtable;

    .line 44
    .line 45
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {v0, p0, v4}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    return-object v4

    .line 53
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    array-length v0, p0

    .line 65
    const/4 v1, 0x1

    .line 66
    if-ne v0, v1, :cond_3

    .line 67
    .line 68
    aget-object p0, p0, v2

    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_3
    new-instance p0, Ljava/lang/AssertionError;

    .line 72
    .line 73
    const-string v0, "-keep class * extends com.koushikdutta.async.TapCallback {\n    *;\n}\n"

    .line 74
    .line 75
    invoke-direct {p0, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    throw p0
.end method


# virtual methods
.method public c()Lr7/U;
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/U;->a:Lr7/U$q;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public d()Lr7/U;
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/U;->b:Lr7/U$q;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public e(I)Lr7/U;
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lr7/U;->k()Lr7/U;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lr7/U;->f:Lr7/U$n;

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, Lr7/U;->f(ILr7/U$n;)Lr7/U;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    return-object p1
.end method

.method public f(ILr7/U$n;)Lr7/U;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lr7/U$n<",
            "[B>;)",
            "Lr7/U;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lr7/U$i;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2}, Lr7/U$i;-><init>(ILr7/U$n;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public g(I)Lr7/U;
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lr7/U;->l()Lr7/U;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lr7/U;->g:Lr7/U$n;

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, Lr7/U;->h(ILr7/U$n;)Lr7/U;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    return-object p1
.end method

.method public h(ILr7/U$n;)Lr7/U;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lr7/U$n<",
            "Lr7/G;",
            ">;)",
            "Lr7/U;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lr7/U$j;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2}, Lr7/U$j;-><init>(ILr7/U$n;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public i()Lr7/U;
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/U;->d:Lr7/U$q;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public j(Lr7/U$n;)Lr7/U;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr7/U$n<",
            "Ljava/lang/Integer;",
            ">;)",
            "Lr7/U;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lr7/U$k;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lr7/U$k;-><init>(Lr7/U$n;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public k()Lr7/U;
    .locals 3

    .line 1
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lr7/U$l;

    .line 4
    .line 5
    iget-object v2, p0, Lr7/U;->f:Lr7/U$n;

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lr7/U$l;-><init>(Lr7/U$n;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public l()Lr7/U;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/U;->g:Lr7/U$n;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lr7/U;->m(Lr7/U$n;)Lr7/U;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public m(Lr7/U$n;)Lr7/U;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr7/U$n<",
            "Lr7/G;",
            ">;)",
            "Lr7/U;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lr7/U$m;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lr7/U$m;-><init>(Lr7/U$n;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public n()Lr7/U;
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/U;->e:Lr7/U$q;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public o()Lr7/U;
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/U;->c:Lr7/U$q;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public p()Lr7/U;
    .locals 3

    .line 1
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lr7/U$l;

    .line 4
    .line 5
    iget-object v2, p0, Lr7/U;->h:Lr7/U$n;

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lr7/U$l;-><init>(Lr7/U$n;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public q(Ljava/nio/ByteOrder;)Lr7/U;
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/U;->l:Ljava/nio/ByteOrder;

    .line 2
    .line 3
    return-object p0
.end method

.method public r(Lr7/Z;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lr7/U$o;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lr7/U$o;-><init>(Lr7/U;Lr7/Z;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public s(BLs7/d;)Lr7/U;
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lr7/U$p;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2}, Lr7/U$p;-><init>(BLs7/d;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public w(Lr7/I;Lr7/G;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/U;->m:Lr7/G;

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Lr7/G;->j(Lr7/G;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    :goto_0
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/LinkedList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lr7/U;->m:Lr7/G;

    .line 15
    .line 16
    invoke-virtual {v0}, Lr7/G;->P()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/util/LinkedList;->peek()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lr7/U$q;

    .line 27
    .line 28
    iget v1, v1, Lr7/U$q;->a:I

    .line 29
    .line 30
    if-lt v0, v1, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lr7/U;->m:Lr7/G;

    .line 33
    .line 34
    iget-object v1, p0, Lr7/U;->l:Ljava/nio/ByteOrder;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lr7/G;->B(Ljava/nio/ByteOrder;)Lr7/G;

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/util/LinkedList;->poll()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Lr7/U$q;

    .line 46
    .line 47
    iget-object v1, p0, Lr7/U;->m:Lr7/G;

    .line 48
    .line 49
    invoke-virtual {v0, p1, v1}, Lr7/U$q;->a(Lr7/I;Lr7/G;)Lr7/U$q;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_0

    .line 54
    .line 55
    iget-object v1, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    iget-object p1, p0, Lr7/U;->j:Ljava/util/LinkedList;

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/util/LinkedList;->size()I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-nez p1, :cond_2

    .line 68
    .line 69
    iget-object p1, p0, Lr7/U;->m:Lr7/G;

    .line 70
    .line 71
    invoke-virtual {p1, p2}, Lr7/G;->j(Lr7/G;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    return-void
.end method
