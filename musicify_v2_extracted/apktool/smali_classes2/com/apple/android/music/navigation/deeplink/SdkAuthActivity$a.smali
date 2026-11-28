.class public final Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity;->onCreate(Landroid/os/Bundle;)V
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
    c = "com.apple.android.music.navigation.deeplink.SdkAuthActivity$onCreate$1"
    f = "SdkAuthActivity.kt"
    l = {
        0x32
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity$a;->b:Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity$a;->b:Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity$a;-><init>(Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity$a;->a:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    sget-object p1, Lcom/apple/android/music/navigation/deeplink/A;->a:Lcom/apple/android/music/navigation/deeplink/A;

    .line 26
    .line 27
    iput v2, p0, Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity$a;->a:I

    .line 28
    .line 29
    invoke-virtual {p1, p0}, Lcom/apple/android/music/navigation/deeplink/A;->a(Lgi/c;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-ne p1, v0, :cond_2

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/navigation/deeplink/D;

    .line 37
    .line 38
    sget v0, Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity;->W:I

    .line 39
    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    new-instance v0, Ljava/lang/Integer;

    .line 43
    .line 44
    iget v1, p1, Lcom/apple/android/music/navigation/deeplink/D;->a:I

    .line 45
    .line 46
    invoke-direct {v0, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 47
    .line 48
    .line 49
    :cond_3
    if-eqz p1, :cond_4

    .line 50
    .line 51
    iget v0, p1, Lcom/apple/android/music/navigation/deeplink/D;->a:I

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_4
    const/4 v0, 0x0

    .line 55
    :goto_1
    if-eqz p1, :cond_5

    .line 56
    .line 57
    iget-object p1, p1, Lcom/apple/android/music/navigation/deeplink/D;->b:Landroid/content/Intent;

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_5
    const/4 p1, 0x0

    .line 61
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity$a;->b:Lcom/apple/android/music/navigation/deeplink/SdkAuthActivity;

    .line 62
    .line 63
    invoke-virtual {p0, v0, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 67
    .line 68
    .line 69
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0
.end method
