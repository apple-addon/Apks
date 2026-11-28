.class final Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->updateAutoPlayAccountFlags(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1"
    f = "PlaybackStoreConfigurationImpl.kt"
    l = {
        0xa5
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $updatedAccountFlags:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;


# direct methods
.method public constructor <init>(Ljava/util/HashMap;Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;->$updatedAccountFlags:Ljava/util/HashMap;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;->this$0:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;->$updatedAccountFlags:Ljava/util/HashMap;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;->this$0:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;-><init>(Ljava/util/HashMap;Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;->$updatedAccountFlags:Ljava/util/HashMap;

    .line 32
    .line 33
    iput v2, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;->label:I

    .line 34
    .line 35
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/playback/lease/UpdateAccountFlagRequestKt;->updateAccountFlags(Llb/b;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-ne p1, v0, :cond_2

    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;->this$0:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->access$getTAG$p(Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;)Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;->this$0:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;

    .line 49
    .line 50
    invoke-static {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->access$getTAG$p(Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0
.end method
