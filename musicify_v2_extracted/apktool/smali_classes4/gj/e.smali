.class public final Lgj/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lvj/d$a;


# instance fields
.field public final a:Z

.field public final b:LEi/a;

.field public final c:LEi/a;


# direct methods
.method public constructor <init>(LEi/a;LEi/a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lgj/e;->a:Z

    .line 5
    .line 6
    iput-object p1, p0, Lgj/e;->b:LEi/a;

    .line 7
    .line 8
    iput-object p2, p0, Lgj/e;->c:LEi/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Luj/Y;Luj/Y;)Z
    .locals 5

    .line 1
    const-string v0, "c1"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "c2"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    invoke-interface {p1}, Luj/Y;->d()LEi/h;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p2}, Luj/Y;->d()LEi/h;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    instance-of v0, p1, LEi/g0;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    instance-of v0, p2, LEi/g0;

    .line 32
    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    sget-object v0, Lgj/f;->a:Lgj/f;

    .line 37
    .line 38
    check-cast p1, LEi/g0;

    .line 39
    .line 40
    check-cast p2, LEi/g0;

    .line 41
    .line 42
    new-instance v1, Lcom/apple/android/music/library3/S0;

    .line 43
    .line 44
    iget-object v2, p0, Lgj/e;->b:LEi/a;

    .line 45
    .line 46
    iget-object v3, p0, Lgj/e;->c:LEi/a;

    .line 47
    .line 48
    const/4 v4, 0x1

    .line 49
    invoke-direct {v1, v2, v4, v3}, Lcom/apple/android/music/library3/S0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-boolean p0, p0, Lgj/e;->a:Z

    .line 53
    .line 54
    invoke-virtual {v0, p1, p2, p0, v1}, Lgj/f;->b(LEi/g0;LEi/g0;ZLoi/p;)Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    return p0

    .line 59
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 60
    return p0
.end method
