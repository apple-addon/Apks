.class public Lca/m;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lca/m$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lca/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lca/b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/Object;

.field public c:Lca/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lca/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:Lca/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lca/g<",
            "TT;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public h:Lca/k;

.field public i:Lca/i;

.field public j:Lca/f;


# direct methods
.method public constructor <init>(Lca/b;Ljava/lang/Object;)V
    .locals 0
    .param p2    # Ljava/lang/Object;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation build LV9/c;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lca/b<",
            "TT;>;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lca/m;->a:Lca/b;

    .line 5
    .line 6
    iput-object p2, p0, Lca/m;->b:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lca/m;)Lca/k;
    .locals 0

    .line 1
    iget-object p0, p0, Lca/m;->h:Lca/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lca/m;)Lca/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lca/m;->i:Lca/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lca/m;)Lca/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lca/m;->g:Lca/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lca/m;)Lca/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lca/m;->c:Lca/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public e(Lca/f;)Lca/m;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lca/f;",
            ")",
            "Lca/m<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lca/m;->j:Lca/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public f(Lca/a;)Lca/d;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lca/a<",
            "TT;>;)",
            "Lca/d;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lca/m;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lca/n;

    .line 6
    .line 7
    invoke-direct {v0, p1}, Lca/n;-><init>(Lca/a;)V

    .line 8
    .line 9
    .line 10
    move-object p1, v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    iput-object p1, p0, Lca/m;->c:Lca/a;

    .line 14
    .line 15
    new-instance v1, Lca/e;

    .line 16
    .line 17
    iget-object v2, p0, Lca/m;->a:Lca/b;

    .line 18
    .line 19
    iget-object v3, p0, Lca/m;->b:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-direct {v1, v2, v3, p1}, Lca/e;-><init>(Lca/b;Ljava/lang/Object;Lca/a;)V

    .line 22
    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lca/n;->c(Lca/d;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object v0, p0, Lca/m;->j:Lca/f;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lca/f;->a(Lca/d;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    iget-object v0, p0, Lca/m;->g:Lca/g;

    .line 37
    .line 38
    if-nez v0, :cond_3

    .line 39
    .line 40
    iget-object v0, p0, Lca/m;->h:Lca/k;

    .line 41
    .line 42
    if-nez v0, :cond_3

    .line 43
    .line 44
    iget-object v0, p0, Lca/m;->i:Lca/i;

    .line 45
    .line 46
    if-eqz v0, :cond_4

    .line 47
    .line 48
    :cond_3
    new-instance p1, Lca/m$a;

    .line 49
    .line 50
    invoke-direct {p1, p0, v1}, Lca/m$a;-><init>(Lca/m;Lca/e;)V

    .line 51
    .line 52
    .line 53
    :cond_4
    iget-boolean v0, p0, Lca/m;->e:Z

    .line 54
    .line 55
    if-eqz v0, :cond_6

    .line 56
    .line 57
    iget-boolean v0, p0, Lca/m;->f:Z

    .line 58
    .line 59
    if-nez v0, :cond_5

    .line 60
    .line 61
    iget-object v0, p0, Lca/m;->a:Lca/b;

    .line 62
    .line 63
    iget-object v2, p0, Lca/m;->b:Ljava/lang/Object;

    .line 64
    .line 65
    invoke-interface {v0, p1, v2}, Lca/b;->a(Lca/a;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 70
    .line 71
    const-string v0, "Illegal combination of single() and onlyChanges()"

    .line 72
    .line 73
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p1

    .line 77
    :cond_6
    iget-object v0, p0, Lca/m;->a:Lca/b;

    .line 78
    .line 79
    iget-object v2, p0, Lca/m;->b:Ljava/lang/Object;

    .line 80
    .line 81
    invoke-interface {v0, p1, v2}, Lca/b;->b(Lca/a;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iget-boolean v0, p0, Lca/m;->f:Z

    .line 85
    .line 86
    if-nez v0, :cond_7

    .line 87
    .line 88
    iget-object v0, p0, Lca/m;->a:Lca/b;

    .line 89
    .line 90
    iget-object v2, p0, Lca/m;->b:Ljava/lang/Object;

    .line 91
    .line 92
    invoke-interface {v0, p1, v2}, Lca/b;->a(Lca/a;Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    :cond_7
    :goto_1
    return-object v1
.end method

.method public g(Lca/k;)Lca/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lca/k;",
            ")",
            "Lca/m<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lca/m;->h:Lca/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lca/m;->h:Lca/k;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "Only one scheduler allowed"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public h(Lca/i;)Lca/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lca/i;",
            ")",
            "Lca/m<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lca/m;->i:Lca/i;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lca/m;->i:Lca/i;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "Only one errorObserver allowed"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public i()Lca/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lca/m<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lca/m;->f:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public j()Lca/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lca/m<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lca/m;->e:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public k(Lca/g;)Lca/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TO:",
            "Ljava/lang/Object;",
            ">(",
            "Lca/g<",
            "TT;TTO;>;)",
            "Lca/m<",
            "TTO;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lca/m;->g:Lca/g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lca/m;->g:Lca/g;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "Only one transformer allowed"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public l()Lca/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lca/m<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lca/m;->d:Z

    .line 3
    .line 4
    return-object p0
.end method
