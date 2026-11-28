.class public final synthetic Lcom/apple/android/music/player2/x0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:LNj/G;

.field public final synthetic b:LI/c;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(LNj/G;LI/c;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/x0;->a:LNj/G;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player2/x0;->b:LI/c;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/player2/x0;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/player2/C0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/player2/x0;->b:LI/c;

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/apple/android/music/player2/x0;->c:Z

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/player2/C0;-><init>(LI/c;Lkotlin/coroutines/Continuation;Z)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player2/x0;->a:LNj/G;

    .line 13
    .line 14
    invoke-static {p0, v3, v3, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
