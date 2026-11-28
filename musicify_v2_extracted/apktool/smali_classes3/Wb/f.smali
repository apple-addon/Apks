.class public final synthetic LWb/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LNj/G;

.field public final synthetic c:LWb/s;

.field public final synthetic d:LWb/A;


# direct methods
.method public synthetic constructor <init>(ILNj/G;LWb/s;LWb/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LWb/f;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LWb/f;->b:LNj/G;

    .line 7
    .line 8
    iput-object p3, p0, LWb/f;->c:LWb/s;

    .line 9
    .line 10
    iput-object p4, p0, LWb/f;->d:LWb/A;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LWb/f;->a:I

    .line 2
    .line 3
    iget-object v1, p0, LWb/f;->b:LNj/G;

    .line 4
    .line 5
    iget-object v2, p0, LWb/f;->c:LWb/s;

    .line 6
    .line 7
    iget-object p0, p0, LWb/f;->d:LWb/A;

    .line 8
    .line 9
    check-cast p1, LWb/a;

    .line 10
    .line 11
    const-string v3, "action"

    .line 12
    .line 13
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, LWb/a;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    :try_start_0
    iget-object p1, p1, LWb/a;->c:Lcom/apple/android/music/player/j;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/player/j;->invoke()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    new-instance p1, LWb/p;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {p1, p0, v3}, LWb/p;-><init>(LWb/A;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x3

    .line 31
    invoke-static {v1, v3, v3, p1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, v0}, LWb/s;->a(I)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0

    .line 40
    :catchall_0
    move-exception p0

    .line 41
    invoke-virtual {v2, v0}, LWb/s;->a(I)V

    .line 42
    .line 43
    .line 44
    throw p0
.end method
