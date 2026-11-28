.class public final Ljk/y$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ljk/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public A:I

.field public B:J

.field public C:LV0/m0;

.field public a:Ljk/n;

.field public b:LI/k1;

.field public final c:Ljava/util/ArrayList;

.field public final d:Ljava/util/ArrayList;

.field public e:LJ4/R2;

.field public f:Z

.field public g:Ljk/b;

.field public h:Z

.field public i:Z

.field public j:Ljk/m;

.field public k:Ljk/c;

.field public l:Ljk/o;

.field public m:Ljava/net/Proxy;

.field public n:Ljava/net/ProxySelector;

.field public o:Ljk/b;

.field public p:Ljavax/net/SocketFactory;

.field public q:Ljavax/net/ssl/SSLSocketFactory;

.field public r:Ljavax/net/ssl/X509TrustManager;

.field public s:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljk/k;",
            ">;"
        }
    .end annotation
.end field

.field public t:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Ljk/z;",
            ">;"
        }
    .end annotation
.end field

.field public u:Ljavax/net/ssl/HostnameVerifier;

.field public v:Ljk/g;

.field public w:Lvk/c;

.field public x:I

.field public y:I

.field public z:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljk/n;

    .line 5
    .line 6
    invoke-direct {v0}, Ljk/n;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ljk/y$a;->a:Ljk/n;

    .line 10
    .line 11
    new-instance v0, LI/k1;

    .line 12
    .line 13
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 14
    .line 15
    const/4 v2, 0x5

    .line 16
    invoke-direct {v0, v2, v1}, LI/k1;-><init>(ILjava/util/concurrent/TimeUnit;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Ljk/y$a;->b:LI/k1;

    .line 20
    .line 21
    new-instance v0, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Ljk/y$a;->c:Ljava/util/ArrayList;

    .line 27
    .line 28
    new-instance v0, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Ljk/y$a;->d:Ljava/util/ArrayList;

    .line 34
    .line 35
    sget-object v0, Ljk/p;->NONE:Ljk/p;

    .line 36
    .line 37
    const-string v1, "<this>"

    .line 38
    .line 39
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    new-instance v1, LJ4/R2;

    .line 43
    .line 44
    invoke-direct {v1, v0}, LJ4/R2;-><init>(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iput-object v1, p0, Ljk/y$a;->e:LJ4/R2;

    .line 48
    .line 49
    const/4 v0, 0x1

    .line 50
    iput-boolean v0, p0, Ljk/y$a;->f:Z

    .line 51
    .line 52
    sget-object v1, Ljk/b;->a:Ljk/b;

    .line 53
    .line 54
    iput-object v1, p0, Ljk/y$a;->g:Ljk/b;

    .line 55
    .line 56
    iput-boolean v0, p0, Ljk/y$a;->h:Z

    .line 57
    .line 58
    iput-boolean v0, p0, Ljk/y$a;->i:Z

    .line 59
    .line 60
    sget-object v0, Ljk/m;->F:LMf/e;

    .line 61
    .line 62
    iput-object v0, p0, Ljk/y$a;->j:Ljk/m;

    .line 63
    .line 64
    sget-object v0, Ljk/o;->a:Ljk/o;

    .line 65
    .line 66
    iput-object v0, p0, Ljk/y$a;->l:Ljk/o;

    .line 67
    .line 68
    iput-object v1, p0, Ljk/y$a;->o:Ljk/b;

    .line 69
    .line 70
    invoke-static {}, Ljavax/net/SocketFactory;->getDefault()Ljavax/net/SocketFactory;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v1, "getDefault()"

    .line 75
    .line 76
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iput-object v0, p0, Ljk/y$a;->p:Ljavax/net/SocketFactory;

    .line 80
    .line 81
    sget-object v0, Ljk/y;->g0:Ljava/util/List;

    .line 82
    .line 83
    iput-object v0, p0, Ljk/y$a;->s:Ljava/util/List;

    .line 84
    .line 85
    sget-object v0, Ljk/y;->f0:Ljava/util/List;

    .line 86
    .line 87
    iput-object v0, p0, Ljk/y$a;->t:Ljava/util/List;

    .line 88
    .line 89
    sget-object v0, Lvk/d;->a:Lvk/d;

    .line 90
    .line 91
    iput-object v0, p0, Ljk/y$a;->u:Ljavax/net/ssl/HostnameVerifier;

    .line 92
    .line 93
    sget-object v0, Ljk/g;->c:Ljk/g;

    .line 94
    .line 95
    iput-object v0, p0, Ljk/y$a;->v:Ljk/g;

    .line 96
    .line 97
    const/16 v0, 0x2710

    .line 98
    .line 99
    iput v0, p0, Ljk/y$a;->y:I

    .line 100
    .line 101
    iput v0, p0, Ljk/y$a;->z:I

    .line 102
    .line 103
    iput v0, p0, Ljk/y$a;->A:I

    .line 104
    .line 105
    const-wide/16 v0, 0x400

    .line 106
    .line 107
    iput-wide v0, p0, Ljk/y$a;->B:J

    .line 108
    .line 109
    return-void
.end method


# virtual methods
.method public final a(JLjava/util/concurrent/TimeUnit;)V
    .locals 1

    .line 1
    const-string v0, "unit"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "timeout"

    .line 7
    .line 8
    invoke-static {v0, p1, p2, p3}, Lkk/b;->b(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Ljk/y$a;->y:I

    .line 13
    .line 14
    return-void
.end method

.method public final b(JLjava/util/concurrent/TimeUnit;)V
    .locals 1

    .line 1
    const-string v0, "unit"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "timeout"

    .line 7
    .line 8
    invoke-static {v0, p1, p2, p3}, Lkk/b;->b(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Ljk/y$a;->z:I

    .line 13
    .line 14
    return-void
.end method

.method public final c(JLjava/util/concurrent/TimeUnit;)V
    .locals 1

    .line 1
    const-string v0, "unit"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "timeout"

    .line 7
    .line 8
    invoke-static {v0, p1, p2, p3}, Lkk/b;->b(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Ljk/y$a;->A:I

    .line 13
    .line 14
    return-void
.end method
