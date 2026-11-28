.class public final LY5/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lj6/h;
.implements LVe/e;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY5/e;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LX5/k;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, LY5/e;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LY5/b;

    .line 4
    .line 5
    new-instance v0, LY5/d;

    .line 6
    .line 7
    iget-object p0, p0, LY5/b;->g:LQj/y0;

    .line 8
    .line 9
    invoke-direct {v0, p0}, LY5/d;-><init>(LQj/y0;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, p1}, Lcom/apple/android/music/library3/Q0;->v(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public synthetic b(LVe/k;)V
    .locals 1

    .line 1
    iget-object p0, p0, LY5/e;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lce/V;

    .line 4
    .line 5
    iget-object p0, p0, Lce/V;->f:Lce/e;

    .line 6
    .line 7
    const-string v0, "joinApplication"

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Lce/e;->o(Ljava/lang/String;LVe/k;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
