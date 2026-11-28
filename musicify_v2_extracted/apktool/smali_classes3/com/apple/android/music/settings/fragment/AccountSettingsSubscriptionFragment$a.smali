.class public final Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$a;
.super Landroidx/recyclerview/widget/RecyclerView$D;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final u:Lcom/apple/android/music/common/views/CustomTextView;

.field public final v:Lcom/apple/android/music/common/views/CustomTextView;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$D;-><init>(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a0ad7

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$a;->u:Lcom/apple/android/music/common/views/CustomTextView;

    .line 19
    .line 20
    const v0, 0x7f0a0a6d

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 31
    .line 32
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$a;->v:Lcom/apple/android/music/common/views/CustomTextView;

    .line 33
    .line 34
    return-void
.end method
