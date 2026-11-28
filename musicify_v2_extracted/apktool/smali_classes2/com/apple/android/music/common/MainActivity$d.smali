.class public final Lcom/apple/android/music/common/MainActivity$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/MainActivity;->l1()V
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
    c = "com.apple.android.music.common.MainActivity$setupNavDrawerFooter$3"
    f = "MainActivity.kt"
    l = {
        0x35d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LNj/O;

.field public final synthetic c:Lcom/apple/android/music/common/MainActivity;

.field public final synthetic d:Lcom/apple/android/music/storeapi/model/Account;


# direct methods
.method public constructor <init>(LNj/O;Lcom/apple/android/music/common/MainActivity;Lcom/apple/android/music/storeapi/model/Account;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/MainActivity$d;->b:LNj/O;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/MainActivity$d;->c:Lcom/apple/android/music/common/MainActivity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/MainActivity$d;->d:Lcom/apple/android/music/storeapi/model/Account;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, Lcom/apple/android/music/common/MainActivity$d;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/MainActivity$d;->d:Lcom/apple/android/music/storeapi/model/Account;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/common/MainActivity$d;->b:LNj/O;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivity$d;->c:Lcom/apple/android/music/common/MainActivity;

    .line 8
    .line 9
    invoke-direct {p1, v1, p0, v0, p2}, Lcom/apple/android/music/common/MainActivity$d;-><init>(LNj/O;Lcom/apple/android/music/common/MainActivity;Lcom/apple/android/music/storeapi/model/Account;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/MainActivity$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/MainActivity$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/MainActivity$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/MainActivity$d;->a:I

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
    iput v2, p0, Lcom/apple/android/music/common/MainActivity$d;->a:I

    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/common/MainActivity$d;->b:LNj/O;

    .line 28
    .line 29
    invoke-virtual {p1, p0}, LNj/x0;->O(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    check-cast p1, Lai/q;

    .line 37
    .line 38
    iget-object p1, p1, Lai/q;->a:Ljava/lang/Object;

    .line 39
    .line 40
    instance-of v0, p1, Lai/q$a;

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    if-nez v0, :cond_4

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    move-object p1, v1

    .line 48
    :cond_3
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_4
    sget v0, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 52
    .line 53
    invoke-static {p1}, Lai/q;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 54
    .line 55
    .line 56
    move-object p1, v1

    .line 57
    :goto_1
    if-eqz p1, :cond_8

    .line 58
    .line 59
    iget-object v0, p0, Lcom/apple/android/music/common/MainActivity$d;->c:Lcom/apple/android/music/common/MainActivity;

    .line 60
    .line 61
    iget-object v3, v0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 62
    .line 63
    const-string v4, "binding"

    .line 64
    .line 65
    if-eqz v3, :cond_7

    .line 66
    .line 67
    iget-object v3, v3, Lq8/S;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 68
    .line 69
    if-eqz v3, :cond_5

    .line 70
    .line 71
    invoke-virtual {v3}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 72
    .line 73
    .line 74
    :cond_5
    invoke-virtual {v0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    iget-object v0, v0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 79
    .line 80
    if-eqz v0, :cond_6

    .line 81
    .line 82
    sget-object v1, Landroidx/databinding/g;->b:Lq8/W2;

    .line 83
    .line 84
    const v4, 0x7f0d0205

    .line 85
    .line 86
    .line 87
    iget-object v0, v0, Lq8/S;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 88
    .line 89
    invoke-static {v3, v4, v0, v2, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Lq8/g3;

    .line 94
    .line 95
    invoke-virtual {v0, p1}, Lq8/g3;->p0(Landroid/graphics/drawable/Drawable;)V

    .line 96
    .line 97
    .line 98
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivity$d;->d:Lcom/apple/android/music/storeapi/model/Account;

    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Account;->getFirstName()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Account;->getLastName()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    new-instance v1, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string p1, "\u00a0"

    .line 117
    .line 118
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-static {p0}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-virtual {v0, p0}, Lq8/g3;->o0(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_6
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw v1

    .line 144
    :cond_7
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    throw v1

    .line 148
    :cond_8
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 149
    .line 150
    return-object p0
.end method
