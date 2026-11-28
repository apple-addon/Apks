.class public Lxd/c;
.super Lxd/k;
.source "MusicApp"


# annotations
.annotation runtime Lpd/a;
.end annotation


# static fields
.field public static final U:Lhd/p$a;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public transient H:Lyd/l;

.field public final L:Z

.field public final M:Ljava/lang/Object;

.field public final Q:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final transient T:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljd/e;

.field public final d:Lod/r;

.field public final e:Lod/g;

.field public final f:Lod/g;

.field public g:Lod/g;

.field public final h:Lud/g;

.field public transient j:Ljava/lang/reflect/Method;

.field public transient k:Ljava/lang/reflect/Field;

.field public l:Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public x:Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public y:Lvd/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lhd/p$a;->NON_EMPTY:Lhd/p$a;

    .line 2
    .line 3
    sput-object v0, Lxd/c;->U:Lhd/p$a;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 62
    sget-object v0, Lod/q;->k:Lod/q;

    .line 63
    invoke-direct {p0, v0}, Lud/r;-><init>(Lod/q;)V

    const/4 v0, 0x0

    .line 64
    iput-object v0, p0, Lxd/c;->h:Lud/g;

    .line 65
    iput-object v0, p0, Lxd/c;->c:Ljd/e;

    .line 66
    iput-object v0, p0, Lxd/c;->d:Lod/r;

    .line 67
    iput-object v0, p0, Lxd/c;->Q:[Ljava/lang/Class;

    .line 68
    iput-object v0, p0, Lxd/c;->e:Lod/g;

    .line 69
    iput-object v0, p0, Lxd/c;->l:Lod/l;

    .line 70
    iput-object v0, p0, Lxd/c;->H:Lyd/l;

    .line 71
    iput-object v0, p0, Lxd/c;->y:Lvd/d;

    .line 72
    iput-object v0, p0, Lxd/c;->f:Lod/g;

    .line 73
    iput-object v0, p0, Lxd/c;->j:Ljava/lang/reflect/Method;

    .line 74
    iput-object v0, p0, Lxd/c;->k:Ljava/lang/reflect/Field;

    const/4 v1, 0x0

    .line 75
    iput-boolean v1, p0, Lxd/c;->L:Z

    .line 76
    iput-object v0, p0, Lxd/c;->M:Ljava/lang/Object;

    .line 77
    iput-object v0, p0, Lxd/c;->x:Lod/l;

    return-void
.end method

.method public constructor <init>(Lud/p;Lud/g;LBd/a;Lod/g;Lod/l;Lvd/d;Lod/g;ZLjava/lang/Object;[Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lud/p;",
            "Lud/g;",
            "LBd/a;",
            "Lod/g;",
            "Lod/l<",
            "*>;",
            "Lvd/d;",
            "Lod/g;",
            "Z",
            "Ljava/lang/Object;",
            "[",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lud/p;->s()Lod/q;

    move-result-object p3

    invoke-direct {p0, p3}, Lud/r;-><init>(Lod/q;)V

    .line 2
    iput-object p2, p0, Lxd/c;->h:Lud/g;

    .line 3
    new-instance p3, Ljd/e;

    invoke-virtual {p1}, Lud/p;->t()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p3, v0}, Ljd/e;-><init>(Ljava/lang/String;)V

    iput-object p3, p0, Lxd/c;->c:Ljd/e;

    .line 4
    invoke-virtual {p1}, Lud/p;->w()V

    const/4 p1, 0x0

    iput-object p1, p0, Lxd/c;->d:Lod/r;

    .line 5
    iput-object p4, p0, Lxd/c;->e:Lod/g;

    .line 6
    iput-object p5, p0, Lxd/c;->l:Lod/l;

    if-nez p5, :cond_0

    .line 7
    sget-object p3, Lyd/l$b;->a:Lyd/l$b;

    goto :goto_0

    :cond_0
    move-object p3, p1

    :goto_0
    iput-object p3, p0, Lxd/c;->H:Lyd/l;

    .line 8
    iput-object p6, p0, Lxd/c;->y:Lvd/d;

    .line 9
    iput-object p7, p0, Lxd/c;->f:Lod/g;

    .line 10
    instance-of p3, p2, Lud/e;

    if-eqz p3, :cond_1

    .line 11
    iput-object p1, p0, Lxd/c;->j:Ljava/lang/reflect/Method;

    .line 12
    check-cast p2, Lud/e;

    .line 13
    iget-object p2, p2, Lud/e;->d:Ljava/lang/reflect/Field;

    .line 14
    iput-object p2, p0, Lxd/c;->k:Ljava/lang/reflect/Field;

    goto :goto_1

    .line 15
    :cond_1
    instance-of p3, p2, Lud/h;

    if-eqz p3, :cond_2

    .line 16
    check-cast p2, Lud/h;

    .line 17
    iget-object p2, p2, Lud/h;->e:Ljava/lang/reflect/Method;

    .line 18
    iput-object p2, p0, Lxd/c;->j:Ljava/lang/reflect/Method;

    .line 19
    iput-object p1, p0, Lxd/c;->k:Ljava/lang/reflect/Field;

    goto :goto_1

    .line 20
    :cond_2
    iput-object p1, p0, Lxd/c;->j:Ljava/lang/reflect/Method;

    .line 21
    iput-object p1, p0, Lxd/c;->k:Ljava/lang/reflect/Field;

    .line 22
    :goto_1
    iput-boolean p8, p0, Lxd/c;->L:Z

    .line 23
    iput-object p9, p0, Lxd/c;->M:Ljava/lang/Object;

    .line 24
    iput-object p1, p0, Lxd/c;->x:Lod/l;

    .line 25
    iput-object p10, p0, Lxd/c;->Q:[Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(Lxd/c;)V
    .locals 1

    .line 78
    iget-object v0, p1, Lxd/c;->c:Ljd/e;

    invoke-direct {p0, p1, v0}, Lxd/c;-><init>(Lxd/c;Ljd/e;)V

    return-void
.end method

.method public constructor <init>(Lxd/c;Ljd/e;)V
    .locals 1

    .line 26
    invoke-direct {p0, p1}, Lud/r;-><init>(Lxd/c;)V

    .line 27
    iput-object p2, p0, Lxd/c;->c:Ljd/e;

    .line 28
    iget-object p2, p1, Lxd/c;->d:Lod/r;

    iput-object p2, p0, Lxd/c;->d:Lod/r;

    .line 29
    iget-object p2, p1, Lxd/c;->h:Lud/g;

    iput-object p2, p0, Lxd/c;->h:Lud/g;

    .line 30
    iget-object p2, p1, Lxd/c;->e:Lod/g;

    iput-object p2, p0, Lxd/c;->e:Lod/g;

    .line 31
    iget-object p2, p1, Lxd/c;->j:Ljava/lang/reflect/Method;

    iput-object p2, p0, Lxd/c;->j:Ljava/lang/reflect/Method;

    .line 32
    iget-object p2, p1, Lxd/c;->k:Ljava/lang/reflect/Field;

    iput-object p2, p0, Lxd/c;->k:Ljava/lang/reflect/Field;

    .line 33
    iget-object p2, p1, Lxd/c;->l:Lod/l;

    iput-object p2, p0, Lxd/c;->l:Lod/l;

    .line 34
    iget-object p2, p1, Lxd/c;->x:Lod/l;

    iput-object p2, p0, Lxd/c;->x:Lod/l;

    .line 35
    iget-object p2, p1, Lxd/c;->T:Ljava/util/HashMap;

    if-eqz p2, :cond_0

    .line 36
    new-instance p2, Ljava/util/HashMap;

    iget-object v0, p1, Lxd/c;->T:Ljava/util/HashMap;

    invoke-direct {p2, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object p2, p0, Lxd/c;->T:Ljava/util/HashMap;

    .line 37
    :cond_0
    iget-object p2, p1, Lxd/c;->f:Lod/g;

    iput-object p2, p0, Lxd/c;->f:Lod/g;

    .line 38
    iget-object p2, p1, Lxd/c;->H:Lyd/l;

    iput-object p2, p0, Lxd/c;->H:Lyd/l;

    .line 39
    iget-boolean p2, p1, Lxd/c;->L:Z

    iput-boolean p2, p0, Lxd/c;->L:Z

    .line 40
    iget-object p2, p1, Lxd/c;->M:Ljava/lang/Object;

    iput-object p2, p0, Lxd/c;->M:Ljava/lang/Object;

    .line 41
    iget-object p2, p1, Lxd/c;->Q:[Ljava/lang/Class;

    iput-object p2, p0, Lxd/c;->Q:[Ljava/lang/Class;

    .line 42
    iget-object p2, p1, Lxd/c;->y:Lvd/d;

    iput-object p2, p0, Lxd/c;->y:Lvd/d;

    .line 43
    iget-object p1, p1, Lxd/c;->g:Lod/g;

    iput-object p1, p0, Lxd/c;->g:Lod/g;

    return-void
.end method

.method public constructor <init>(Lxd/c;Lod/r;)V
    .locals 1

    .line 44
    invoke-direct {p0, p1}, Lud/r;-><init>(Lxd/c;)V

    .line 45
    new-instance v0, Ljd/e;

    iget-object p2, p2, Lod/r;->a:Ljava/lang/String;

    invoke-direct {v0, p2}, Ljd/e;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lxd/c;->c:Ljd/e;

    .line 46
    iget-object p2, p1, Lxd/c;->d:Lod/r;

    iput-object p2, p0, Lxd/c;->d:Lod/r;

    .line 47
    iget-object p2, p1, Lxd/c;->e:Lod/g;

    iput-object p2, p0, Lxd/c;->e:Lod/g;

    .line 48
    iget-object p2, p1, Lxd/c;->h:Lud/g;

    iput-object p2, p0, Lxd/c;->h:Lud/g;

    .line 49
    iget-object p2, p1, Lxd/c;->j:Ljava/lang/reflect/Method;

    iput-object p2, p0, Lxd/c;->j:Ljava/lang/reflect/Method;

    .line 50
    iget-object p2, p1, Lxd/c;->k:Ljava/lang/reflect/Field;

    iput-object p2, p0, Lxd/c;->k:Ljava/lang/reflect/Field;

    .line 51
    iget-object p2, p1, Lxd/c;->l:Lod/l;

    iput-object p2, p0, Lxd/c;->l:Lod/l;

    .line 52
    iget-object p2, p1, Lxd/c;->x:Lod/l;

    iput-object p2, p0, Lxd/c;->x:Lod/l;

    .line 53
    iget-object p2, p1, Lxd/c;->T:Ljava/util/HashMap;

    if-eqz p2, :cond_0

    .line 54
    new-instance p2, Ljava/util/HashMap;

    iget-object v0, p1, Lxd/c;->T:Ljava/util/HashMap;

    invoke-direct {p2, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object p2, p0, Lxd/c;->T:Ljava/util/HashMap;

    .line 55
    :cond_0
    iget-object p2, p1, Lxd/c;->f:Lod/g;

    iput-object p2, p0, Lxd/c;->f:Lod/g;

    .line 56
    iget-object p2, p1, Lxd/c;->H:Lyd/l;

    iput-object p2, p0, Lxd/c;->H:Lyd/l;

    .line 57
    iget-boolean p2, p1, Lxd/c;->L:Z

    iput-boolean p2, p0, Lxd/c;->L:Z

    .line 58
    iget-object p2, p1, Lxd/c;->M:Ljava/lang/Object;

    iput-object p2, p0, Lxd/c;->M:Ljava/lang/Object;

    .line 59
    iget-object p2, p1, Lxd/c;->Q:[Ljava/lang/Class;

    iput-object p2, p0, Lxd/c;->Q:[Ljava/lang/Class;

    .line 60
    iget-object p2, p1, Lxd/c;->y:Lvd/d;

    iput-object p2, p0, Lxd/c;->y:Lvd/d;

    .line 61
    iget-object p1, p1, Lxd/c;->g:Lod/g;

    iput-object p1, p0, Lxd/c;->g:Lod/g;

    return-void
.end method


# virtual methods
.method public final a()Lud/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lxd/c;->h:Lud/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public d(Lyd/l;Ljava/lang/Class;Lod/w;)Lod/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyd/l;",
            "Ljava/lang/Class<",
            "*>;",
            "Lod/w;",
            ")",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxd/c;->g:Lod/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p3, p2, v0}, Lod/d;->a(Ljava/lang/Class;Lod/g;)Lod/g;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p3, p2, p0}, Lod/w;->k(Lod/g;Lod/c;)Lod/l;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    new-instance v0, Lyd/l$d;

    .line 17
    .line 18
    iget-object p2, p2, Lod/g;->b:Ljava/lang/Class;

    .line 19
    .line 20
    invoke-virtual {p1, p2, p3}, Lyd/l;->b(Ljava/lang/Class;Lod/l;)Lyd/l;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-direct {v0, p3, p2}, Lyd/l$d;-><init>(Lod/l;Lyd/l;)V

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iget-object v0, p3, Lod/w;->h:Lyd/m;

    .line 32
    .line 33
    invoke-virtual {v0, p2}, Lyd/m;->a(Ljava/lang/Class;)Lod/l;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    iget-object v0, p3, Lod/w;->c:Lge/A;

    .line 40
    .line 41
    invoke-virtual {v0, p2}, Lge/A;->a(Ljava/lang/Class;)Lod/l;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-nez v1, :cond_1

    .line 46
    .line 47
    iget-object v1, p3, Lod/w;->a:Lod/u;

    .line 48
    .line 49
    invoke-virtual {v1, p2}, Lqd/f;->b(Ljava/lang/Class;)Lod/g;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1}, Lge/A;->b(Lod/g;)Lod/l;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-nez v0, :cond_2

    .line 58
    .line 59
    invoke-virtual {p3, p2}, Lod/w;->d(Ljava/lang/Class;)Lod/l;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-nez v0, :cond_2

    .line 64
    .line 65
    invoke-virtual {p3, p2}, Lod/w;->p(Ljava/lang/Class;)Lod/l;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    goto :goto_0

    .line 70
    :cond_1
    move-object v0, v1

    .line 71
    :cond_2
    invoke-virtual {p3, v0, p0}, Lod/w;->q(Lod/l;Lod/c;)Lod/l;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    :goto_0
    new-instance v0, Lyd/l$d;

    .line 76
    .line 77
    invoke-virtual {p1, p2, p3}, Lyd/l;->b(Ljava/lang/Class;Lod/l;)Lyd/l;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-direct {v0, p3, p2}, Lyd/l$d;-><init>(Lod/l;Lyd/l;)V

    .line 82
    .line 83
    .line 84
    :goto_1
    iget-object p2, v0, Lyd/l$d;->b:Lyd/l;

    .line 85
    .line 86
    if-eq p1, p2, :cond_3

    .line 87
    .line 88
    iput-object p2, p0, Lxd/c;->H:Lyd/l;

    .line 89
    .line 90
    :cond_3
    iget-object p0, v0, Lyd/l$d;->a:Lod/l;

    .line 91
    .line 92
    return-object p0
.end method

.method public final e(Lod/w;Lod/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    sget-object p0, Lod/v;->FAIL_ON_SELF_REFERENCES:Lod/v;

    .line 2
    .line 3
    iget-object v0, p1, Lod/w;->a:Lod/u;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lod/u;->j(Lod/v;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p2}, Lod/l;->i()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_1

    .line 16
    .line 17
    instance-of p0, p2, Lzd/d;

    .line 18
    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const-string p0, "Direct self-reference leading to cycle"

    .line 23
    .line 24
    invoke-virtual {p1, p0}, Lod/w;->u(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x0

    .line 28
    throw p0

    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method public f(Lod/l;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxd/c;->x:Lod/l;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-ne v0, p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    iget-object p0, p0, Lxd/c;->x:Lod/l;

    .line 11
    .line 12
    invoke-static {p0}, LBd/g;->d(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p1}, LBd/g;->d(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v1, "Cannot override _nullSerializer: had a "

    .line 21
    .line 22
    const-string v2, ", trying to set to "

    .line 23
    .line 24
    invoke-static {v1, p0, v2, p1}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v0

    .line 32
    :cond_1
    :goto_0
    iput-object p1, p0, Lxd/c;->x:Lod/l;

    .line 33
    .line 34
    return-void
.end method

.method public g(Lod/l;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxd/c;->l:Lod/l;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-ne v0, p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    iget-object p0, p0, Lxd/c;->l:Lod/l;

    .line 11
    .line 12
    invoke-static {p0}, LBd/g;->d(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p1}, LBd/g;->d(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v1, "Cannot override _serializer: had a "

    .line 21
    .line 22
    const-string v2, ", trying to set to "

    .line 23
    .line 24
    invoke-static {v1, p0, v2, p1}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v0

    .line 32
    :cond_1
    :goto_0
    iput-object p1, p0, Lxd/c;->l:Lod/l;

    .line 33
    .line 34
    return-void
.end method

.method public h(LBd/n;)Lxd/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lxd/c;->c:Ljd/e;

    .line 2
    .line 3
    iget-object v1, v0, Ljd/e;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1, v1}, LBd/n;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, v0, Ljd/e;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-static {p1}, Lod/r;->a(Ljava/lang/String;)Lod/r;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance v0, Lxd/c;

    .line 23
    .line 24
    invoke-direct {v0, p0, p1}, Lxd/c;-><init>(Lxd/c;Lod/r;)V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method

.method public i(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxd/c;->j:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lxd/c;->k:Ljava/lang/reflect/Field;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    if-nez v0, :cond_2

    .line 18
    .line 19
    iget-object p0, p0, Lxd/c;->x:Lod/l;

    .line 20
    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, v1, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->p()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    iget-object v1, p0, Lxd/c;->l:Lod/l;

    .line 32
    .line 33
    if-nez v1, :cond_4

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget-object v2, p0, Lxd/c;->H:Lyd/l;

    .line 40
    .line 41
    invoke-virtual {v2, v1}, Lyd/l;->c(Ljava/lang/Class;)Lod/l;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    if-nez v3, :cond_3

    .line 46
    .line 47
    invoke-virtual {p0, v2, v1, p3}, Lxd/c;->d(Lyd/l;Ljava/lang/Class;Lod/w;)Lod/l;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    move-object v1, v3

    .line 53
    :cond_4
    :goto_1
    iget-object v2, p0, Lxd/c;->M:Ljava/lang/Object;

    .line 54
    .line 55
    if-eqz v2, :cond_6

    .line 56
    .line 57
    sget-object v3, Lxd/c;->U:Lhd/p$a;

    .line 58
    .line 59
    if-ne v3, v2, :cond_5

    .line 60
    .line 61
    invoke-virtual {v1, v0, p3}, Lod/l;->d(Ljava/lang/Object;Lod/w;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_6

    .line 66
    .line 67
    invoke-virtual {p0, p2, p3}, Lxd/c;->k(Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_5
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_6

    .line 76
    .line 77
    invoke-virtual {p0, p2, p3}, Lxd/c;->k(Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_6
    if-ne v0, p1, :cond_7

    .line 82
    .line 83
    invoke-virtual {p0, p3, v1}, Lxd/c;->e(Lod/w;Lod/l;)V

    .line 84
    .line 85
    .line 86
    :cond_7
    iget-object p0, p0, Lxd/c;->y:Lvd/d;

    .line 87
    .line 88
    if-nez p0, :cond_8

    .line 89
    .line 90
    invoke-virtual {v1, v0, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_8
    invoke-virtual {v1, v0, p2, p3, p0}, Lod/l;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public j(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxd/c;->j:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lxd/c;->k:Ljava/lang/reflect/Field;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    iget-object v2, p0, Lxd/c;->c:Ljd/e;

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-object p1, p0, Lxd/c;->x:Lod/l;

    .line 22
    .line 23
    if-eqz p1, :cond_5

    .line 24
    .line 25
    invoke-virtual {p2, v2}, Lcom/fasterxml/jackson/core/f;->o(Ljd/e;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lxd/c;->x:Lod/l;

    .line 29
    .line 30
    invoke-virtual {p0, v1, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    iget-object v1, p0, Lxd/c;->l:Lod/l;

    .line 35
    .line 36
    if-nez v1, :cond_3

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget-object v3, p0, Lxd/c;->H:Lyd/l;

    .line 43
    .line 44
    invoke-virtual {v3, v1}, Lyd/l;->c(Ljava/lang/Class;)Lod/l;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    if-nez v4, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0, v3, v1, p3}, Lxd/c;->d(Lyd/l;Ljava/lang/Class;Lod/w;)Lod/l;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    move-object v1, v4

    .line 56
    :cond_3
    :goto_1
    iget-object v3, p0, Lxd/c;->M:Ljava/lang/Object;

    .line 57
    .line 58
    if-eqz v3, :cond_6

    .line 59
    .line 60
    sget-object v4, Lxd/c;->U:Lhd/p$a;

    .line 61
    .line 62
    if-ne v4, v3, :cond_4

    .line 63
    .line 64
    invoke-virtual {v1, v0, p3}, Lod/l;->d(Ljava/lang/Object;Lod/w;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_6

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_4
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_6

    .line 76
    .line 77
    :cond_5
    :goto_2
    return-void

    .line 78
    :cond_6
    if-ne v0, p1, :cond_7

    .line 79
    .line 80
    invoke-virtual {p0, p3, v1}, Lxd/c;->e(Lod/w;Lod/l;)V

    .line 81
    .line 82
    .line 83
    :cond_7
    invoke-virtual {p2, v2}, Lcom/fasterxml/jackson/core/f;->o(Ljd/e;)V

    .line 84
    .line 85
    .line 86
    iget-object p0, p0, Lxd/c;->y:Lvd/d;

    .line 87
    .line 88
    if-nez p0, :cond_8

    .line 89
    .line 90
    invoke-virtual {v1, v0, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_8
    invoke-virtual {v1, v0, p2, p3, p0}, Lod/l;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public final k(Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lxd/c;->x:Lod/l;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0, p1, p2}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f;->p()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lxd/c;->h:Lud/g;

    .line 2
    .line 3
    instance-of v1, v0, Lud/e;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iput-object v2, p0, Lxd/c;->j:Ljava/lang/reflect/Method;

    .line 9
    .line 10
    invoke-virtual {v0}, Lud/g;->j1()Ljava/lang/reflect/Member;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/reflect/Field;

    .line 15
    .line 16
    iput-object v0, p0, Lxd/c;->k:Ljava/lang/reflect/Field;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    instance-of v1, v0, Lud/h;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lud/g;->j1()Ljava/lang/reflect/Member;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/reflect/Method;

    .line 28
    .line 29
    iput-object v0, p0, Lxd/c;->j:Ljava/lang/reflect/Method;

    .line 30
    .line 31
    iput-object v2, p0, Lxd/c;->k:Ljava/lang/reflect/Field;

    .line 32
    .line 33
    :cond_1
    :goto_0
    iget-object v0, p0, Lxd/c;->l:Lod/l;

    .line 34
    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    sget-object v0, Lyd/l$b;->a:Lyd/l$b;

    .line 38
    .line 39
    iput-object v0, p0, Lxd/c;->H:Lyd/l;

    .line 40
    .line 41
    :cond_2
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x28

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 6
    .line 7
    .line 8
    const-string v1, "property \'"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lxd/c;->c:Ljd/e;

    .line 14
    .line 15
    iget-object v1, v1, Ljd/e;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, "\' ("

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lxd/c;->j:Ljava/lang/reflect/Method;

    .line 26
    .line 27
    const-string v2, "#"

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const-string v1, "via method "

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lxd/c;->j:Ljava/lang/reflect/Method;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lxd/c;->j:Ljava/lang/reflect/Method;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    iget-object v1, p0, Lxd/c;->k:Ljava/lang/reflect/Field;

    .line 63
    .line 64
    if-eqz v1, :cond_1

    .line 65
    .line 66
    const-string v1, "field \""

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Lxd/c;->k:Ljava/lang/reflect/Field;

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/reflect/Field;->getDeclaringClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    iget-object v1, p0, Lxd/c;->k:Ljava/lang/reflect/Field;

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    const-string v1, "virtual"

    .line 98
    .line 99
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    :goto_0
    iget-object p0, p0, Lxd/c;->l:Lod/l;

    .line 103
    .line 104
    if-nez p0, :cond_2

    .line 105
    .line 106
    const-string p0, ", no static serializer"

    .line 107
    .line 108
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    const-string v1, ", static serializer of type "

    .line 121
    .line 122
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    :goto_1
    const/16 p0, 0x29

    .line 130
    .line 131
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    return-object p0
.end method
