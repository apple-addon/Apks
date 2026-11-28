.class public final synthetic LX/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LX/d;

.field public final synthetic c:LNj/G;


# direct methods
.method public synthetic constructor <init>(ZLX/d;LNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LX/u;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, LX/u;->b:LX/d;

    .line 7
    .line 8
    iput-object p3, p0, LX/u;->c:LNj/G;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    check-cast p1, Lw1/L;

    .line 3
    .line 4
    iget-boolean v1, p0, LX/u;->a:Z

    .line 5
    .line 6
    iget-object v2, p0, LX/u;->b:LX/d;

    .line 7
    .line 8
    iget-object p0, p0, LX/u;->c:LNj/G;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    new-instance v1, LX/v;

    .line 14
    .line 15
    invoke-direct {v1, v2, v0, p0}, LX/v;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    sget-object v4, Lw1/H;->a:[Lvi/l;

    .line 19
    .line 20
    sget-object v4, Lw1/p;->y:Lw1/K;

    .line 21
    .line 22
    new-instance v5, Lw1/a;

    .line 23
    .line 24
    invoke-direct {v5, v3, v1}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p1, v4, v5}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, LX/w;

    .line 31
    .line 32
    invoke-direct {v1, v2, v0, p0}, LX/w;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lw1/p;->A:Lw1/K;

    .line 36
    .line 37
    new-instance v0, Lw1/a;

    .line 38
    .line 39
    invoke-direct {v0, v3, v1}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, p0, v0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance v0, LSb/K;

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    invoke-direct {v0, v2, v1, p0}, LSb/K;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    sget-object v1, Lw1/H;->a:[Lvi/l;

    .line 53
    .line 54
    sget-object v1, Lw1/p;->z:Lw1/K;

    .line 55
    .line 56
    new-instance v4, Lw1/a;

    .line 57
    .line 58
    invoke-direct {v4, v3, v0}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 59
    .line 60
    .line 61
    invoke-interface {p1, v1, v4}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    new-instance v0, LX/x;

    .line 65
    .line 66
    invoke-direct {v0, v2, p0}, LX/x;-><init>(LX/d;LNj/G;)V

    .line 67
    .line 68
    .line 69
    sget-object p0, Lw1/p;->B:Lw1/K;

    .line 70
    .line 71
    new-instance v1, Lw1/a;

    .line 72
    .line 73
    invoke-direct {v1, v3, v0}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1, p0, v1}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p0
.end method
