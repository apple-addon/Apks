.class public final Lqj/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lqj/E;

.field public final b:Z

.field public final c:LYi/m;


# direct methods
.method public constructor <init>(Lqj/E;ZLYi/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqj/z;->a:Lqj/E;

    .line 5
    .line 6
    iput-boolean p2, p0, Lqj/z;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lqj/z;->c:LYi/m;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lqj/z;->a:Lqj/E;

    .line 2
    .line 3
    iget-object v1, v0, Lqj/E;->a:Lqj/n;

    .line 4
    .line 5
    iget-object v1, v1, Lqj/n;->c:LEi/k;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lqj/E;->a(LEi/k;)Lqj/H;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget-boolean v2, p0, Lqj/z;->b:Z

    .line 14
    .line 15
    iget-object p0, p0, Lqj/z;->c:LYi/m;

    .line 16
    .line 17
    iget-object v0, v0, Lqj/E;->a:Lqj/n;

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 22
    .line 23
    iget-object v0, v0, Lqj/l;->e:Lqj/d;

    .line 24
    .line 25
    invoke-interface {v0, v1, p0}, Lqj/g;->c(Lqj/H;LYi/m;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Ljava/lang/Iterable;

    .line 30
    .line 31
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 37
    .line 38
    iget-object v0, v0, Lqj/l;->e:Lqj/d;

    .line 39
    .line 40
    invoke-interface {v0, v1, p0}, Lqj/g;->b(Lqj/H;LYi/m;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Ljava/lang/Iterable;

    .line 45
    .line 46
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const/4 p0, 0x0

    .line 52
    :goto_0
    if-nez p0, :cond_2

    .line 53
    .line 54
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 55
    .line 56
    :cond_2
    return-object p0
.end method
