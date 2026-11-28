.class public final Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->showDownloadLibraryPinDialog(Lcom/apple/android/music/common/activity/BaseActivity;)V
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
    c = "com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$showDownloadLibraryPinDialog$2"
    f = "ActionSheetDialogViewModel.kt"
    l = {
        0x93,
        0x98
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

.field public final synthetic c:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;",
            "Lcom/apple/android/music/common/activity/BaseActivity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;->b:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;->c:Lcom/apple/android/music/common/activity/BaseActivity;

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
    new-instance p1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;->b:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;->c:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;-><init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v2, :cond_1

    .line 10
    .line 11
    if-ne v1, v3, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_3

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    sget-object p1, Lja/Y;->a:Lja/Y;

    .line 33
    .line 34
    iput v2, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;->a:I

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 44
    .line 45
    sget-object v2, Lja/Y;->b:LO2/e$a;

    .line 46
    .line 47
    invoke-virtual {p1, v2, v1, p0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-ne p1, v0, :cond_3

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_4

    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_4
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_5

    .line 70
    .line 71
    const/4 v1, 0x0

    .line 72
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 73
    .line 74
    invoke-virtual {p1, v1}, Lcom/apple/android/medialibrary/library/a;->l0(Z)Lzh/m;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    goto :goto_1

    .line 79
    :cond_5
    const/4 p1, 0x0

    .line 80
    :goto_1
    iput v3, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;->a:I

    .line 81
    .line 82
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-ne p1, v0, :cond_6

    .line 87
    .line 88
    :goto_2
    return-object v0

    .line 89
    :cond_6
    :goto_3
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-ne p1, v3, :cond_7

    .line 96
    .line 97
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;->b:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 98
    .line 99
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$e;->c:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 100
    .line 101
    invoke-static {p1, p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->access$showAutomaticallyDownloadLibraryPinsConfirmDialog(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 102
    .line 103
    .line 104
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0
.end method
