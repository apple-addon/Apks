.class final Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$awaitConfigurationReady$2$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->awaitConfigurationReady(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Ljava/lang/Throwable;",
        "LNj/G;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $continuation:LNj/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/j<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LNj/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/j<",
            "-",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$awaitConfigurationReady$2$2;->$continuation:LNj/j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    check-cast p2, LNj/G;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$awaitConfigurationReady$2$2;->invoke(Ljava/lang/Throwable;LNj/G;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Ljava/lang/Throwable;LNj/G;)V
    .locals 1

    const-string v0, "ex"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "<unused var>"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p2, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$awaitConfigurationReady$2$2;->$continuation:LNj/j;

    invoke-interface {p2}, LNj/j;->isActive()Z

    move-result p2

    if-eqz p2, :cond_0

    iget-object p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$awaitConfigurationReady$2$2;->$continuation:LNj/j;

    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    move-result-object p1

    invoke-interface {p0, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
