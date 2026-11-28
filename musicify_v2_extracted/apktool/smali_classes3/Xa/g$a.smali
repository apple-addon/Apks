.class public final LXa/g$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LXa/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "com.apple.android.music.social.SocialHelperExt$Companion$showActionSheetForSocialProfile$2$2"
    f = "SocialHelperExt.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/fragment/app/t;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/common/r;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic d:Lcom/apple/android/music/storeapi/model/UserProfile;


# direct methods
.method public constructor <init>(Ljava/lang/ref/WeakReference;Ljava/lang/ref/WeakReference;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/storeapi/model/UserProfile;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/fragment/app/t;",
            ">;",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/common/r;",
            ">;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Lcom/apple/android/music/storeapi/model/UserProfile;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LXa/g$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LXa/g$a;->a:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    iput-object p2, p0, LXa/g$a;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    iput-object p3, p0, LXa/g$a;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    iput-object p4, p0, LXa/g$a;->d:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, LXa/g$a;

    .line 2
    .line 3
    iget-object v3, p0, LXa/g$a;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    iget-object v4, p0, LXa/g$a;->d:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 6
    .line 7
    iget-object v1, p0, LXa/g$a;->a:Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    iget-object v2, p0, LXa/g$a;->b:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LXa/g$a;-><init>(Ljava/lang/ref/WeakReference;Ljava/lang/ref/WeakReference;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/storeapi/model/UserProfile;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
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
    invoke-virtual {p0, p1, p2}, LXa/g$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LXa/g$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LXa/g$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object p1, p0, LXa/g$a;->a:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroidx/fragment/app/t;

    .line 13
    .line 14
    iget-object v0, p0, LXa/g$a;->b:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/apple/android/music/common/r;

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    new-instance v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;

    .line 39
    .line 40
    iget-object v2, p0, LXa/g$a;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    invoke-direct {v1, v2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, LXa/g$a;->d:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 46
    .line 47
    if-eqz p0, :cond_0

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/UserProfile;->isPrivate()Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    const/4 p0, 0x0

    .line 55
    :goto_0
    iput-boolean p0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->d:Z

    .line 56
    .line 57
    invoke-static {v1}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->d1(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;)Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->c:Lcom/apple/android/music/common/r;

    .line 62
    .line 63
    invoke-virtual {p1}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const-string v0, "actionsheet"

    .line 68
    .line 69
    invoke-virtual {p0, p1, v0}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    return-object p0
.end method
