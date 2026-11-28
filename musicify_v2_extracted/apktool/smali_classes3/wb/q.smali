.class public final Lwb/q;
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
.field public final synthetic a:Lwb/r;

.field public final synthetic b:LNj/l;


# direct methods
.method public constructor <init>(Lwb/r;LNj/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwb/q;->a:Lwb/r;

    .line 5
    .line 6
    iput-object p2, p0, Lwb/q;->b:LNj/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lyb/d;

    .line 2
    .line 3
    const-string v0, "result"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lwb/q;->a:Lwb/r;

    .line 9
    .line 10
    iget-object v0, v0, Lwb/r;->b:Ljava/lang/String;

    .line 11
    .line 12
    iget-object p0, p0, Lwb/q;->b:LNj/l;

    .line 13
    .line 14
    invoke-virtual {p0}, LNj/l;->w()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    iget-boolean p1, p1, Lyb/d;->c:Z

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    new-instance p1, Lwb/t;

    .line 25
    .line 26
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    sget-object p1, Lxb/d$a;->ReExecute:Lxb/d$a;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
