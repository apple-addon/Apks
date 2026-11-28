.class public final LWi/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lqj/i;


# instance fields
.field public final a:LJi/g;

.field public final b:LWi/m;


# direct methods
.method public constructor <init>(LJi/g;LWi/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWi/n;->a:LJi/g;

    .line 5
    .line 6
    iput-object p2, p0, LWi/n;->b:LWi/m;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ldj/b;)Lqj/h;
    .locals 2

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LWi/n;->b:LWi/m;

    .line 7
    .line 8
    invoke-virtual {v0}, LWi/m;->c()Lqj/l;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-object v1, v1, Lqj/l;->c:Lqj/m;

    .line 13
    .line 14
    invoke-static {v1}, LBf/d;->d(Lqj/m;)Lcj/e;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object p0, p0, LWi/n;->a:LJi/g;

    .line 19
    .line 20
    invoke-static {p0, p1, v1}, LWi/t;->a(LWi/s;Ldj/b;Lcj/e;)LWi/u;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-nez p0, :cond_0

    .line 25
    .line 26
    const/4 p0, 0x0

    .line 27
    return-object p0

    .line 28
    :cond_0
    move-object v1, p0

    .line 29
    check-cast v1, LJi/f;

    .line 30
    .line 31
    iget-object v1, v1, LJi/f;->a:Ljava/lang/Class;

    .line 32
    .line 33
    invoke-static {v1}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1, p1}, Ldj/b;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, p0}, LWi/m;->f(LWi/u;)Lqj/h;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method
