.class public final Lwb/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Lyb/d;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lwb/A;

.field public final synthetic b:LNj/r0;

.field public final synthetic c:Lxb/a;

.field public final synthetic d:LNj/l;


# direct methods
.method public constructor <init>(Lwb/A;LNj/r0;Lxb/a;LNj/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwb/C;->a:Lwb/A;

    .line 5
    .line 6
    iput-object p2, p0, Lwb/C;->b:LNj/r0;

    .line 7
    .line 8
    iput-object p3, p0, Lwb/C;->c:Lxb/a;

    .line 9
    .line 10
    iput-object p4, p0, Lwb/C;->d:LNj/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v1, p1

    .line 2
    check-cast v1, Lyb/d;

    .line 3
    .line 4
    const-string p1, "it"

    .line 5
    .line 6
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lwb/C;->a:Lwb/A;

    .line 10
    .line 11
    iget-object v0, p1, Lwb/A;->b:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p1, p1, Lwb/A;->a:Lyb/c;

    .line 14
    .line 15
    iget-object p1, p1, Lyb/c;->a:Lyb/c$b;

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    sget-object p1, Lyb/c$b;->Unknown:Lyb/c$b;

    .line 20
    .line 21
    :cond_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    new-instance v5, LNj/t0;

    .line 25
    .line 26
    iget-object p1, p0, Lwb/C;->b:LNj/r0;

    .line 27
    .line 28
    invoke-direct {v5, p1}, LNj/t0;-><init>(LNj/r0;)V

    .line 29
    .line 30
    .line 31
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 32
    .line 33
    sget-object p1, LXj/b;->b:LXj/b;

    .line 34
    .line 35
    invoke-virtual {p1, v5}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    new-instance v0, Lwb/B;

    .line 44
    .line 45
    iget-object v3, p0, Lwb/C;->d:LNj/l;

    .line 46
    .line 47
    iget-object v4, p0, Lwb/C;->a:Lwb/A;

    .line 48
    .line 49
    const/4 v6, 0x0

    .line 50
    iget-object v2, p0, Lwb/C;->c:Lxb/a;

    .line 51
    .line 52
    invoke-direct/range {v0 .. v6}, Lwb/B;-><init>(Lyb/d;Lxb/a;LNj/l;Lwb/A;LNj/t0;Lkotlin/coroutines/Continuation;)V

    .line 53
    .line 54
    .line 55
    const/4 p0, 0x3

    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-static {p1, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 58
    .line 59
    .line 60
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0
.end method
