.class public final Lcom/apple/android/music/account/DialogConnectorViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/account/DialogConnectorViewModel;->continueStandardDialog(Lyb/b;)V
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
    c = "com.apple.android.music.account.DialogConnectorViewModel$continueStandardDialog$1"
    f = "DialogConnectorViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/account/DialogConnectorViewModel;

.field public final synthetic b:Lyb/b;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/account/DialogConnectorViewModel;Lyb/b;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/account/DialogConnectorViewModel;",
            "Lyb/b;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/account/DialogConnectorViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel$c;->a:Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/account/DialogConnectorViewModel$c;->b:Lyb/b;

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
    new-instance p1, Lcom/apple/android/music/account/DialogConnectorViewModel$c;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel$c;->a:Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel$c;->b:Lyb/b;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/account/DialogConnectorViewModel$c;-><init>(Lcom/apple/android/music/account/DialogConnectorViewModel;Lyb/b;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/account/DialogConnectorViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/account/DialogConnectorViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/account/DialogConnectorViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel$c;->a:Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/account/DialogConnectorViewModel;->getDialogState()Lg7/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel$c;->b:Lyb/b;

    .line 15
    .line 16
    new-instance v0, Lyb/d;

    .line 17
    .line 18
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    sget-object v2, Lyb/d$a;->None:Lyb/d$a;

    .line 24
    .line 25
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v2, v0, Lyb/d;->b:Ljava/util/LinkedHashMap;

    .line 31
    .line 32
    iput-object p0, v0, Lyb/d;->a:Lyb/b;

    .line 33
    .line 34
    invoke-static {v1}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    iput-object p0, v0, Lyb/d;->b:Ljava/util/LinkedHashMap;

    .line 39
    .line 40
    iget-object p0, p1, Lg7/a;->b:Loi/l;

    .line 41
    .line 42
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0
.end method
