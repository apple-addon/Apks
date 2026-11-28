.class public final Lcom/apple/android/music/sdk/SDKAuthViewModel$c;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/sdk/SDKAuthViewModel;->getMusicUserToken(LNj/G;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.sdk.SDKAuthViewModel"
    f = "SDKAuthViewModel.kt"
    l = {
        0x34
    }
    m = "getMusicUserToken"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/sdk/SDKAuthViewModel;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/sdk/SDKAuthViewModel;

.field public d:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/sdk/SDKAuthViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/sdk/SDKAuthViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/sdk/SDKAuthViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/sdk/SDKAuthViewModel$c;->c:Lcom/apple/android/music/sdk/SDKAuthViewModel;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/sdk/SDKAuthViewModel$c;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/sdk/SDKAuthViewModel$c;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/sdk/SDKAuthViewModel$c;->d:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/sdk/SDKAuthViewModel$c;->c:Lcom/apple/android/music/sdk/SDKAuthViewModel;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, v0, p0}, Lcom/apple/android/music/sdk/SDKAuthViewModel;->access$getMusicUserToken(Lcom/apple/android/music/sdk/SDKAuthViewModel;LNj/G;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
