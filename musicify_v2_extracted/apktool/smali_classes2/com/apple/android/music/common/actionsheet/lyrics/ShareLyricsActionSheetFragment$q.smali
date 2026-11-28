.class public final Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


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
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lcom/apple/android/music/common/actionsheet/v;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/F<",
            "Lcom/apple/android/music/common/actionsheet/v;",
            ">;",
            "Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$q;->a:Lkotlin/jvm/internal/F;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$q;->b:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$q;->a:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iget-object v1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lcom/apple/android/music/common/actionsheet/v;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$q;->b:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const v2, 0x7f060032

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v2}, Landroid/content/Context;->getColor(I)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    invoke-virtual {v1, p0}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object p0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p0, Lcom/apple/android/music/common/actionsheet/v;

    .line 34
    .line 35
    if-eqz p0, :cond_1

    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 38
    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    const/4 v0, 0x3

    .line 42
    invoke-virtual {p0, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 43
    .line 44
    .line 45
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0
.end method
