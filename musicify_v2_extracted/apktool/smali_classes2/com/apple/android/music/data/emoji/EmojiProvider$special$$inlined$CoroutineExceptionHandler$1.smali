.class public final Lcom/apple/android/music/data/emoji/EmojiProvider$special$$inlined$CoroutineExceptionHandler$1;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/data/emoji/EmojiProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "com/apple/android/music/data/emoji/EmojiProvider$special$$inlined$CoroutineExceptionHandler$1",
        "Lei/a;",
        "LNj/D;",
        "Lei/e;",
        "context",
        "",
        "exception",
        "",
        "handleException",
        "(Lei/e;Ljava/lang/Throwable;)V",
        "kotlinx-coroutines-core"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(LNj/D$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lei/a;-><init>(Lei/e$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    sget-object p0, Lcom/apple/android/music/data/emoji/EmojiProvider;->Companion:Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;->getProviderStatus()Landroidx/lifecycle/H;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getProviderLifecycleOwner$cp()Landroidx/lifecycle/C;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    sget-object p2, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$handler$1$1;->INSTANCE:Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$handler$1$1;

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    const-string p0, "providerLifecycleOwner"

    .line 26
    .line 27
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    throw p0
.end method
