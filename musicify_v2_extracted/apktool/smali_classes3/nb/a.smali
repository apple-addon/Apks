.class public abstract Lnb/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnb/a$a;
    }
.end annotation


# static fields
.field public static final synthetic a:I


# virtual methods
.method public abstract a(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public abstract b(Lnb/a$a;)V
.end method

.method public abstract c(Lyb/a;Landroid/os/Bundle;Lcom/apple/android/music/library3/T0;)V
.end method

.method public abstract d(Lyb/c;Loi/l;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyb/c;",
            "Loi/l<",
            "-",
            "Lyb/d;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract e(Lgi/c;)Ljava/lang/Object;
.end method

.method public final f(Lyb/a;Landroid/os/Bundle;Lgi/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p3}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p3}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    new-instance p3, LEi/L;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {p3, v0, v2}, LEi/L;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p3}, LNj/l;->u(Loi/l;)V

    .line 21
    .line 22
    .line 23
    new-instance p3, Lcom/apple/android/music/library3/T0;

    .line 24
    .line 25
    invoke-direct {p3, v0, v1}, Lcom/apple/android/music/library3/T0;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1, p2, p3}, Lnb/a;->c(Lyb/a;Landroid/os/Bundle;Lcom/apple/android/music/library3/T0;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    return-object p0
.end method

.method public final g(Lyb/c;Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    sget-object p2, Lnb/b;->a:Lnb/b;

    .line 15
    .line 16
    invoke-virtual {v0, p2}, LNj/l;->u(Loi/l;)V

    .line 17
    .line 18
    .line 19
    new-instance p2, LVi/E;

    .line 20
    .line 21
    invoke-direct {p2, v0, v1}, LVi/E;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1, p2}, Lnb/a;->d(Lyb/c;Loi/l;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    return-object p0
.end method
