.class public final LOi/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:LQi/i;

.field public final b:LOi/c;


# direct methods
.method public constructor <init>(LQi/i;LOi/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LOi/b;->a:LQi/i;

    .line 5
    .line 6
    iput-object p2, p0, LOi/b;->b:LOi/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LOi/b;->a:LQi/i;

    .line 2
    .line 3
    iget-object v0, v0, LQi/i;->a:LQi/c;

    .line 4
    .line 5
    iget-object v0, v0, LQi/c;->o:LHi/N;

    .line 6
    .line 7
    iget-object v0, v0, LHi/N;->d:LBi/m;

    .line 8
    .line 9
    iget-object p0, p0, LOi/b;->b:LOi/c;

    .line 10
    .line 11
    iget-object p0, p0, LOi/c;->a:Ldj/c;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, LBi/m;->j(Ldj/c;)LEi/e;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, LEi/e;->m()Luj/H;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "getDefaultType(...)"

    .line 22
    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-object p0
.end method
