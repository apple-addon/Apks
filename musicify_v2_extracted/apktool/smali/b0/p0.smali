.class public final synthetic Lb0/p0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lb0/U0;

.field public final synthetic b:LE1/N;

.field public final synthetic c:LE1/L;

.field public final synthetic d:LE1/q;


# direct methods
.method public synthetic constructor <init>(Lb0/U0;LE1/N;LE1/L;LE1/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/p0;->a:Lb0/U0;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/p0;->b:LE1/N;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/p0;->c:LE1/L;

    .line 9
    .line 10
    iput-object p4, p0, Lb0/p0;->d:LE1/q;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    iget-object p1, p0, Lb0/p0;->a:Lb0/U0;

    .line 4
    .line 5
    invoke-virtual {p1}, Lb0/U0;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 12
    .line 13
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lb0/r1;

    .line 17
    .line 18
    iget-object v2, p1, Lb0/U0;->d:LE1/l;

    .line 19
    .line 20
    iget-object v3, p1, Lb0/U0;->v:LU5/V;

    .line 21
    .line 22
    invoke-direct {v1, v2, v3, v0}, Lb0/r1;-><init>(LE1/l;LU5/V;Lkotlin/jvm/internal/F;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Lb0/p0;->b:LE1/N;

    .line 26
    .line 27
    iget-object v3, v2, LE1/N;->a:LE1/E;

    .line 28
    .line 29
    iget-object v4, p0, Lb0/p0;->c:LE1/L;

    .line 30
    .line 31
    iget-object p0, p0, Lb0/p0;->d:LE1/q;

    .line 32
    .line 33
    iget-object v5, p1, Lb0/U0;->w:LBa/a0;

    .line 34
    .line 35
    invoke-interface {v3, v4, p0, v1, v5}, LE1/E;->g(LE1/L;LE1/q;Lb0/r1;LBa/a0;)V

    .line 36
    .line 37
    .line 38
    new-instance p0, LE1/X;

    .line 39
    .line 40
    invoke-direct {p0, v2, v3}, LE1/X;-><init>(LE1/N;LE1/E;)V

    .line 41
    .line 42
    .line 43
    iget-object v1, v2, LE1/N;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 44
    .line 45
    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iput-object p0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 49
    .line 50
    iput-object p0, p1, Lb0/U0;->e:LE1/X;

    .line 51
    .line 52
    :cond_0
    new-instance p0, Lb0/z0;

    .line 53
    .line 54
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 55
    .line 56
    .line 57
    return-object p0
.end method
