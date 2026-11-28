.class public final LQi/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:LQi/i;

.field public final b:LEi/g;


# direct methods
.method public constructor <init>(LQi/i;LEi/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQi/a;->a:LQi/i;

    .line 5
    .line 6
    iput-object p2, p0, LQi/a;->b:LEi/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LQi/a;->b:LEi/g;

    .line 2
    .line 3
    invoke-interface {v0}, LFi/a;->getAnnotations()LFi/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "<this>"

    .line 8
    .line 9
    iget-object p0, p0, LQi/a;->a:LQi/i;

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "additionalAnnotations"

    .line 15
    .line 16
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, LQi/i;->a:LQi/c;

    .line 20
    .line 21
    iget-object p0, p0, LQi/i;->c:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, LNi/x;

    .line 28
    .line 29
    iget-object v1, v1, LQi/c;->q:LNi/c;

    .line 30
    .line 31
    invoke-virtual {v1, p0, v0}, LNi/a;->b(LNi/x;LFi/g;)LNi/x;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method
