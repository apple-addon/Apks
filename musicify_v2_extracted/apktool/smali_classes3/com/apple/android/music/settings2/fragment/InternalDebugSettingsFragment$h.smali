.class public final Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->w1(IILoi/l;Loi/p;)V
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
    c = "com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$reportCapture$2"
    f = "InternalDebugSettingsFragment.kt"
    l = {
        0x190
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lgi/i;

.field public final synthetic d:Landroidx/fragment/app/t;

.field public final synthetic e:Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public constructor <init>(Loi/l;Loi/p;Landroidx/fragment/app/t;Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;IILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Landroid/content/Context;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/fragment/app/t;",
            "Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;",
            "II",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->b:Loi/l;

    .line 2
    .line 3
    check-cast p2, Lgi/i;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->c:Lgi/i;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->d:Landroidx/fragment/app/t;

    .line 8
    .line 9
    iput-object p4, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->e:Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 10
    .line 11
    iput p5, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->f:I

    .line 12
    .line 13
    iput p6, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->g:I

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->b:Loi/l;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->c:Lgi/i;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->d:Landroidx/fragment/app/t;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->e:Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 10
    .line 11
    iget v5, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->f:I

    .line 12
    .line 13
    iget v6, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->g:I

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;-><init>(Loi/l;Loi/p;Landroidx/fragment/app/t;Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;IILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->d:Landroidx/fragment/app/t;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->b:Loi/l;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    if-ne v1, v5, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    goto :goto_4

    .line 21
    :catch_0
    move-exception p0

    .line 22
    goto :goto_3

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-interface {v3, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    :try_start_1
    iget-object p1, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->c:Lgi/i;

    .line 40
    .line 41
    iput v5, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->a:I

    .line 42
    .line 43
    invoke-interface {p1, v2, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-ne p1, v0, :cond_2

    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/String;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    .line 52
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 53
    .line 54
    invoke-interface {v3, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :catch_1
    :try_start_2
    sget p1, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 59
    .line 60
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 61
    .line 62
    invoke-interface {v3, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-object p1, v4

    .line 66
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->e:Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 67
    .line 68
    if-eqz p1, :cond_3

    .line 69
    .line 70
    sget v1, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 71
    .line 72
    iget p0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->f:I

    .line 73
    .line 74
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {v0, p0, p1}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    goto :goto_2

    .line 83
    :cond_3
    iget p0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;->g:I

    .line 84
    .line 85
    invoke-virtual {v0, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    :goto_2
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    new-instance p1, Landroid/app/AlertDialog$Builder;

    .line 93
    .line 94
    invoke-direct {p1, v2}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, p0}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    const p1, 0x7f1407a7

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, p1, v4}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-virtual {p0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 109
    .line 110
    .line 111
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0

    .line 114
    :goto_3
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 115
    :goto_4
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 116
    .line 117
    invoke-interface {v3, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    throw p0
.end method
