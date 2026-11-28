.class public final Lcom/apple/android/music/account/DialogConnectorViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/account/DialogConnectorViewModel;-><init>(Landroid/app/Application;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/s<",
        "Ljava/lang/Boolean;",
        "Ljava/lang/Boolean;",
        "Ljava/lang/Boolean;",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/Boolean;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.account.DialogConnectorViewModel$anyDialogVisible$1"
    f = "DialogConnectorViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Z

.field public synthetic b:Z

.field public synthetic c:Z

.field public synthetic d:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

.field public final synthetic e:Lcom/apple/android/music/account/DialogConnectorViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/account/DialogConnectorViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/account/DialogConnectorViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/account/DialogConnectorViewModel$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel$b;->e:Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 2
    .line 3
    const/4 p1, 0x5

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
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
    iget-boolean p1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel$b;->a:Z

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel$b;->b:Z

    .line 9
    .line 10
    iget-boolean v1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel$b;->c:Z

    .line 11
    .line 12
    iget-object v2, p0, Lcom/apple/android/music/account/DialogConnectorViewModel$b;->d:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel$b;->e:Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 15
    .line 16
    invoke-static {p0, p1, v0, v1, v2}, Lcom/apple/android/music/account/DialogConnectorViewModel;->access$isAnyDialogVisible(Lcom/apple/android/music/account/DialogConnectorViewModel;ZZZLcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    check-cast p3, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    check-cast p4, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 20
    .line 21
    check-cast p5, Lkotlin/coroutines/Continuation;

    .line 22
    .line 23
    new-instance v0, Lcom/apple/android/music/account/DialogConnectorViewModel$b;

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel$b;->e:Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 26
    .line 27
    invoke-direct {v0, p0, p5}, Lcom/apple/android/music/account/DialogConnectorViewModel$b;-><init>(Lcom/apple/android/music/account/DialogConnectorViewModel;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    iput-boolean p1, v0, Lcom/apple/android/music/account/DialogConnectorViewModel$b;->a:Z

    .line 31
    .line 32
    iput-boolean p2, v0, Lcom/apple/android/music/account/DialogConnectorViewModel$b;->b:Z

    .line 33
    .line 34
    iput-boolean p3, v0, Lcom/apple/android/music/account/DialogConnectorViewModel$b;->c:Z

    .line 35
    .line 36
    iput-object p4, v0, Lcom/apple/android/music/account/DialogConnectorViewModel$b;->d:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    invoke-virtual {v0, p0}, Lcom/apple/android/music/account/DialogConnectorViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method
