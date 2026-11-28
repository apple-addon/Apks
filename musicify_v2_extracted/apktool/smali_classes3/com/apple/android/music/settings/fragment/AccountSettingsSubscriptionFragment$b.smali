.class public final Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$b;
.super Landroidx/recyclerview/widget/RecyclerView$f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$f<",
        "Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$b;->e:Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$f;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$b;->d:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$b;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$b;->d:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getDisplayName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    :goto_0
    iget-object v2, p1, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$a;->u:Lcom/apple/android/music/common/views/CustomTextView;

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getServiceType()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p1, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$a;->v:Lcom/apple/android/music/common/views/CustomTextView;

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    new-instance v0, LX8/X;

    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$b;->e:Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 46
    .line 47
    const/4 v2, 0x1

    .line 48
    invoke-direct {v0, p2, v2, v1, p0}, LX8/X;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const p2, 0x7f0d040a

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p0, p2, p1, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance p1, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$a;

    .line 18
    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p1, p0}, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$a;-><init>(Landroid/view/View;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method
