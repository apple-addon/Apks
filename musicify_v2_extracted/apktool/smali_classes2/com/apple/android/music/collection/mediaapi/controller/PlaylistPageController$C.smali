.class public final Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createArtworkRecipeCover(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/model/CoverArtworkRecipe;)V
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
    c = "com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$createArtworkRecipeCover$1"
    f = "PlaylistPageController.kt"
    l = {
        0xc63
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lfc/d;

.field public final synthetic c:Lq8/E2;

.field public final synthetic d:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;


# direct methods
.method public constructor <init>(Lfc/d;Lq8/E2;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lfc/d;",
            "Lq8/E2;",
            "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;->b:Lfc/d;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;->c:Lq8/E2;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;->d:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;->c:Lq8/E2;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;->d:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;->b:Lfc/d;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;-><init>(Lfc/d;Lq8/E2;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;->b:Lfc/d;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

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
    invoke-virtual {v2}, Lfc/d;->getOnBitmapGenerated()LQj/x0;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v1, LQj/a0;

    .line 32
    .line 33
    invoke-direct {v1, p1}, LQj/a0;-><init>(LQj/g;)V

    .line 34
    .line 35
    .line 36
    iput v3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;->a:I

    .line 37
    .line 38
    invoke-static {v1, p0}, Lcom/apple/android/music/library3/Q0;->v(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-ne p1, v0, :cond_2

    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_2
    :goto_0
    check-cast p1, Landroid/graphics/Bitmap;

    .line 46
    .line 47
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;->c:Lq8/E2;

    .line 54
    .line 55
    iget-object v1, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 56
    .line 57
    const/16 v3, 0x8

    .line 58
    .line 59
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;->d:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 63
    .line 64
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->access$getContext$p(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;)Le/i;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    const v3, 0x7f070069

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    const/4 v3, 0x0

    .line 80
    invoke-static {p1, v1, v1, v3}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    const-string v4, "createScaledBitmap(...)"

    .line 85
    .line 86
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const-string v4, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 90
    .line 91
    iget-object v0, v0, Lq8/E2;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 92
    .line 93
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v0, v1, v1, v3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getBitmapFromLayoutWithComposeView(Landroid/view/ViewGroup;IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iget-object v1, v2, Lfc/d;->k:LQj/y0;

    .line 101
    .line 102
    const/4 v2, 0x0

    .line 103
    invoke-virtual {v1, v2}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    if-eq v3, p1, :cond_3

    .line 107
    .line 108
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V

    .line 109
    .line 110
    .line 111
    :cond_3
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 112
    .line 113
    .line 114
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->access$getContext$p(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;)Le/i;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 119
    .line 120
    .line 121
    move-result-wide v1

    .line 122
    new-instance v3, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    const-string v4, "plCover-"

    .line 125
    .line 126
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v1, ".png"

    .line 133
    .line 134
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-static {v0, p1, v1}, Lw7/c0;->b(Landroid/graphics/Bitmap;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    if-eqz p1, :cond_4

    .line 146
    .line 147
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->access$getHeaderLiveImageUrls$p(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;)Landroidx/lifecycle/MutableLiveData;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    filled-new-array {p1}, [Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->access$getCallbacks$p(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;)Lo7/A;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-interface {p0, p1}, Lo7/A;->p(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    :cond_4
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 166
    .line 167
    .line 168
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 169
    .line 170
    return-object p0
.end method
