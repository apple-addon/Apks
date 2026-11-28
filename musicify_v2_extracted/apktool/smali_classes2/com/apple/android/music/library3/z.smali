.class public final Lcom/apple/android/music/library3/z;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# instance fields
.field public final synthetic a:Landroidx/lifecycle/C;

.field public final synthetic b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library3/z;->a:Landroidx/lifecycle/C;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/apple/android/music/library3/z;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 6
    .line 7
    invoke-direct {p0, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/library3/z;->a:Landroidx/lifecycle/C;

    .line 2
    .line 3
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Lcom/apple/android/music/library3/x;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/library3/z;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, p0, p2, v1}, Lcom/apple/android/music/library3/x;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x3

    .line 16
    invoke-static {p1, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method
