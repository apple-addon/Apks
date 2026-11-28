.class public final Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        ">;",
        "Ljava/lang/Throwable;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.library3.LibraryComposeContentFragment$AppBarButtons$2$1$1"
    f = "LibraryComposeContentFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Throwable;

.field public final synthetic b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library3/LibraryComposeContentFragment;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;->c:Lz0/t0;

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Throwable;

    .line 4
    .line 5
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    new-instance p1, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;->c:Lz0/t0;

    .line 12
    .line 13
    invoke-direct {p1, v0, p0, p3}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    iput-object p2, p1, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;->a:Ljava/lang/Throwable;

    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    invoke-virtual {p1, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;->a:Ljava/lang/Throwable;

    .line 7
    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x0

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    const/4 v1, 0x1

    .line 24
    if-ne p1, v1, :cond_0

    .line 25
    .line 26
    move v0, v1

    .line 27
    :cond_0
    sget p1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 28
    .line 29
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;->c:Lz0/t0;

    .line 34
    .line 35
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->b0()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const-string v0, "AppBarButtons(): canceled before MediaLibrary was successfully initialized!"

    .line 46
    .line 47
    invoke-static {p0, v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    invoke-static {p0}, LNj/K;->c(I)V

    .line 52
    .line 53
    .line 54
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0
.end method
