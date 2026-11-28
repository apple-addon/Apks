.class public final synthetic Lw0/G2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lw0/n4;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Loi/a;

.field public final synthetic g:LNj/G;


# direct methods
.method public synthetic constructor <init>(ZLw0/n4;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;LNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw0/G2;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lw0/G2;->b:Lw0/n4;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/G2;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/G2;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/G2;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/G2;->f:Loi/a;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/G2;->g:LNj/G;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lw1/L;

    .line 2
    .line 3
    iget-boolean v0, p0, Lw0/G2;->a:Z

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    new-instance v0, Lbb/b;

    .line 8
    .line 9
    iget-object v1, p0, Lw0/G2;->f:Loi/a;

    .line 10
    .line 11
    const/4 v2, 0x7

    .line 12
    invoke-direct {v0, v1, v2}, Lbb/b;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    sget-object v1, Lw1/H;->a:[Lvi/l;

    .line 16
    .line 17
    sget-object v1, Lw1/p;->v:Lw1/K;

    .line 18
    .line 19
    new-instance v2, Lw1/a;

    .line 20
    .line 21
    iget-object v3, p0, Lw0/G2;->c:Ljava/lang/String;

    .line 22
    .line 23
    invoke-direct {v2, v3, v0}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v1, v2}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lw0/G2;->b:Lw0/n4;

    .line 30
    .line 31
    iget-object v1, v0, Lw0/n4;->d:Lx0/v;

    .line 32
    .line 33
    iget-object v1, v1, Lx0/v;->g:Lz0/C0;

    .line 34
    .line 35
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Lw0/o4;

    .line 40
    .line 41
    sget-object v2, Lw0/o4;->PartiallyExpanded:Lw0/o4;

    .line 42
    .line 43
    iget-object v3, p0, Lw0/G2;->g:LNj/G;

    .line 44
    .line 45
    if-ne v1, v2, :cond_0

    .line 46
    .line 47
    new-instance v1, LX/f;

    .line 48
    .line 49
    const/4 v2, 0x2

    .line 50
    invoke-direct {v1, v0, v3, v0, v2}, LX/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 51
    .line 52
    .line 53
    sget-object v0, Lw1/p;->t:Lw1/K;

    .line 54
    .line 55
    new-instance v2, Lw1/a;

    .line 56
    .line 57
    iget-object p0, p0, Lw0/G2;->d:Ljava/lang/String;

    .line 58
    .line 59
    invoke-direct {v2, p0, v1}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {p1, v0, v2}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    iget-object v1, v0, Lw0/n4;->d:Lx0/v;

    .line 67
    .line 68
    invoke-virtual {v1}, Lx0/v;->e()Lx0/V;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-interface {v1, v2}, Lx0/V;->f(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_1

    .line 77
    .line 78
    new-instance v1, LX/g;

    .line 79
    .line 80
    const/4 v2, 0x4

    .line 81
    invoke-direct {v1, v0, v2, v3}, LX/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    sget-object v0, Lw1/p;->u:Lw1/K;

    .line 85
    .line 86
    new-instance v2, Lw1/a;

    .line 87
    .line 88
    iget-object p0, p0, Lw0/G2;->e:Ljava/lang/String;

    .line 89
    .line 90
    invoke-direct {v2, p0, v1}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {p1, v0, v2}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 97
    .line 98
    return-object p0
.end method
