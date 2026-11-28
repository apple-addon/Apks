.class public final Lwb/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lxb/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwb/A$a;
    }
.end annotation


# instance fields
.field public final a:Lyb/c;

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lyb/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwb/A;->a:Lyb/c;

    .line 5
    .line 6
    const-class p1, Lwb/A;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lwb/A;->b:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Lxb/a;Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lwb/A;->a:Lyb/c;

    .line 2
    .line 3
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Llb/a;->e()Lnb/a;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {p2}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    sget-object v3, LNj/r0$a;->a:LNj/r0$a;

    .line 16
    .line 17
    invoke-interface {v2, v3}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, LNj/r0;

    .line 22
    .line 23
    new-instance v3, LNj/l;

    .line 24
    .line 25
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const/4 v4, 0x1

    .line 30
    invoke-direct {v3, v4, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3}, LNj/l;->s()V

    .line 34
    .line 35
    .line 36
    iget-object p2, v0, Lyb/c;->a:Lyb/c$b;

    .line 37
    .line 38
    if-nez p2, :cond_0

    .line 39
    .line 40
    sget-object p2, Lyb/c$b;->Unknown:Lyb/c$b;

    .line 41
    .line 42
    :cond_0
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    new-instance p2, Lwb/C;

    .line 46
    .line 47
    invoke-direct {p2, p0, v2, p1, v3}, Lwb/C;-><init>(Lwb/A;LNj/r0;Lxb/a;LNj/l;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v0, p2}, Lnb/a;->d(Lyb/c;Loi/l;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3}, LNj/l;->r()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 58
    .line 59
    return-object p0
.end method

.method public final type()Lxb/d$c;
    .locals 0

    .line 1
    sget-object p0, Lxb/d$c;->ShowDialog:Lxb/d$c;

    .line 2
    .line 3
    return-object p0
.end method
