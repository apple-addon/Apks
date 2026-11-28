.class public final Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Ljava/lang/Throwable;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

.field public final synthetic b:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lcom/apple/android/music/common/actionsheet/v;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$q;

.field public final synthetic e:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lkotlin/jvm/internal/B;

.field public final synthetic h:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$q;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/B;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->b:Lkotlin/jvm/internal/F;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->c:Lkotlin/jvm/internal/F;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->d:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$q;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->e:Lkotlin/jvm/internal/F;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->f:Lkotlin/jvm/internal/F;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->g:Lkotlin/jvm/internal/B;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->h:Landroid/view/View;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->c:Lkotlin/jvm/internal/F;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz p1, :cond_2

    .line 14
    .line 15
    iget-object p1, v1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    iget-object p1, p1, Lq8/w5;->m0:Landroid/view/View;

    .line 20
    .line 21
    const/16 v3, 0x8

    .line 22
    .line 23
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->b:Lkotlin/jvm/internal/F;

    .line 27
    .line 28
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p1, Landroid/view/View;

    .line 31
    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    const/high16 v3, 0x3f800000    # 1.0f

    .line 35
    .line 36
    invoke-virtual {p1, v3}, Landroid/view/View;->setAlpha(F)V

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object p1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, Lcom/apple/android/music/common/actionsheet/v;

    .line 42
    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    iget-object p1, p1, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 46
    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    iget p1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 50
    .line 51
    const/4 v3, 0x4

    .line 52
    if-ne p1, v3, :cond_2

    .line 53
    .line 54
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->d:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$q;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$q;->invoke()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    const-string p0, "mBinding"

    .line 61
    .line 62
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v2

    .line 66
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->e:Lkotlin/jvm/internal/F;

    .line 67
    .line 68
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;

    .line 71
    .line 72
    if-eqz p1, :cond_3

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v0, Lcom/apple/android/music/common/actionsheet/v;

    .line 80
    .line 81
    if-eqz v0, :cond_3

    .line 82
    .line 83
    iget-object v0, v0, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 84
    .line 85
    if-eqz v0, :cond_3

    .line 86
    .line 87
    invoke-virtual {v0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->I(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;)V

    .line 88
    .line 89
    .line 90
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->f:Lkotlin/jvm/internal/F;

    .line 91
    .line 92
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast p1, Landroid/view/View;

    .line 95
    .line 96
    if-eqz p1, :cond_5

    .line 97
    .line 98
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->h:Landroid/view/View;

    .line 99
    .line 100
    instance-of v3, v0, Landroid/view/ViewGroup;

    .line 101
    .line 102
    if-eqz v3, :cond_4

    .line 103
    .line 104
    check-cast v0, Landroid/view/ViewGroup;

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_4
    move-object v0, v2

    .line 108
    :goto_1
    if-eqz v0, :cond_5

    .line 109
    .line 110
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    if-eqz v0, :cond_5

    .line 115
    .line 116
    invoke-virtual {v0, p1}, Landroid/view/ViewGroupOverlay;->remove(Landroid/view/View;)V

    .line 117
    .line 118
    .line 119
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$p;->g:Lkotlin/jvm/internal/B;

    .line 120
    .line 121
    iget-boolean p0, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 122
    .line 123
    if-nez p0, :cond_7

    .line 124
    .line 125
    iget-object p0, v1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Q:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 126
    .line 127
    if-eqz p0, :cond_6

    .line 128
    .line 129
    sget-object p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;->VISIBLE:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;

    .line 130
    .line 131
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->notifyShareLyricsLifetime(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;)V

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_6
    const-string p0, "mLyricsViewModel"

    .line 136
    .line 137
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    throw v2

    .line 141
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 142
    .line 143
    return-object p0
.end method
