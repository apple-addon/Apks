.class public abstract Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;
.super Lcom/apple/android/music/commerce/fragments/p;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;",
        "Lcom/apple/android/music/commerce/fragments/p;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final H:Ljava/lang/String;

.field public final L:Landroidx/lifecycle/d0;

.field public c:Lcom/apple/android/music/common/views/CustomTextView;

.field public d:Lcom/apple/android/music/common/views/CustomTextView;

.field public e:Lcom/apple/android/music/common/views/CustomTextView;

.field public f:Lcom/apple/android/music/common/views/CustomTextView;

.field public g:Lcom/apple/android/music/common/views/CustomTextButton;

.field public h:Lcom/apple/android/music/common/views/CustomTextView;

.field public j:Lcom/apple/android/music/common/views/CustomTextView;

.field public k:Lcom/apple/android/music/common/views/Loader;

.field public l:Lcom/google/android/material/imageview/ShapeableImageView;

.field public x:Lcom/apple/android/music/common/CustomImageView;

.field public y:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/p;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->H:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$b;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$b;-><init>(Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;)V

    .line 15
    .line 16
    .line 17
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 18
    .line 19
    new-instance v2, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$c;

    .line 20
    .line 21
    invoke-direct {v2, v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$c;-><init>(Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$b;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 29
    .line 30
    const-class v2, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    new-instance v2, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$d;

    .line 37
    .line 38
    invoke-direct {v2, v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$d;-><init>(Lai/k;)V

    .line 39
    .line 40
    .line 41
    new-instance v3, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$e;

    .line 42
    .line 43
    invoke-direct {v3, v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$e;-><init>(Lai/k;)V

    .line 44
    .line 45
    .line 46
    new-instance v4, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$f;

    .line 47
    .line 48
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$f;-><init>(Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;Lai/k;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->L:Landroidx/lifecycle/d0;

    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final e1()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "sdk_upsell"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/16 p0, 0x3f0

    .line 18
    .line 19
    return p0

    .line 20
    :cond_0
    const/16 p0, 0x3ef

    .line 21
    .line 22
    return p0
.end method

.method public final getLoader()Lcom/apple/android/music/common/views/Loader;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->k:Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "contextualUpsell"

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    const-string v2, ""

    .line 36
    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getItemId()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-nez p0, :cond_1

    .line 48
    .line 49
    return-object v2

    .line 50
    :cond_1
    return-object p0

    .line 51
    :cond_2
    const-string v1, "student"

    .line 52
    .line 53
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    const-string p0, "Student"

    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_3
    const-string v1, "studentsubscriptionoffers"

    .line 63
    .line 64
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_4

    .line 69
    .line 70
    const-string p0, "StudentAlmostThere"

    .line 71
    .line 72
    return-object p0

    .line 73
    :cond_4
    const-string v1, "subscribe"

    .line 74
    .line 75
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_5

    .line 80
    .line 81
    const-string p0, "InitialWelcome"

    .line 82
    .line 83
    return-object p0

    .line 84
    :cond_5
    const-string v1, "sdk_upsell"

    .line 85
    .line 86
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_8

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    if-eqz p0, :cond_7

    .line 101
    .line 102
    invoke-interface {p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getId()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    if-nez p0, :cond_6

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_6
    return-object p0

    .line 110
    :cond_7
    :goto_0
    const-string p0, "SDKWelcome"

    .line 111
    .line 112
    return-object p0

    .line 113
    :cond_8
    const-string v1, "sonosauth"

    .line 114
    .line 115
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_9

    .line 120
    .line 121
    const-string p0, "Sonos"

    .line 122
    .line 123
    return-object p0

    .line 124
    :cond_9
    const-string v1, "studentreverification"

    .line 125
    .line 126
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-eqz v1, :cond_a

    .line 131
    .line 132
    const-string p0, "StudentVerification"

    .line 133
    .line 134
    return-object p0

    .line 135
    :cond_a
    sget-object v1, Lcom/apple/android/music/utils/J0;->a:Ljava/lang/String;

    .line 136
    .line 137
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-eqz v0, :cond_b

    .line 142
    .line 143
    const-string p0, "StudentVerified"

    .line 144
    .line 145
    return-object p0

    .line 146
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    return-object v2
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v0, Lcom/apple/android/music/utils/J0;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    const-string v0, "studentsubscriptionoffers"

    .line 18
    .line 19
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    const-string v0, "studentreverification"

    .line 26
    .line 27
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-string p0, "Upsell"

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_1
    :goto_0
    const-string p0, "Prompt"

    .line 38
    .line 39
    return-object p0
.end method

.method public final n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->L:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public abstract o1()V
.end method

.method public final onActivityCreated(Landroid/os/Bundle;)V
    .locals 8

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/commerce/fragments/p;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getUIActionLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Lcom/apple/android/music/commerce/fragments/Y;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/commerce/fragments/Y;-><init>(Landroidx/fragment/app/o;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    const/4 v0, 0x1

    .line 27
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->o1()V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    const-string v1, "getViewLifecycleOwner(...)"

    .line 61
    .line 62
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    new-instance v2, LS/Q;

    .line 70
    .line 71
    const/4 p1, 0x1

    .line 72
    invoke-direct {v2, p0, p1}, LS/Q;-><init>(Ljava/lang/Object;I)V

    .line 73
    .line 74
    .line 75
    new-instance v3, Lcom/apple/android/music/commerce/fragments/Z;

    .line 76
    .line 77
    const/4 p1, 0x0

    .line 78
    invoke-direct {v3, p0, p1}, Lcom/apple/android/music/commerce/fragments/Z;-><init>(Landroidx/fragment/app/o;I)V

    .line 79
    .line 80
    .line 81
    const/4 v7, 0x0

    .line 82
    const-wide/16 v4, 0x0

    .line 83
    .line 84
    const/16 v6, 0x8

    .line 85
    .line 86
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->awaitBagConfigWithTimeout$default(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;LNj/G;Loi/l;Loi/p;JILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    const-string p1, "sdk_upsell"

    .line 98
    .line 99
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-eqz p0, :cond_1

    .line 104
    .line 105
    sget-object p0, LQb/a;->a:LQb/a;

    .line 106
    .line 107
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    invoke-static {}, LQb/a;->h()Z

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    if-eqz p0, :cond_1

    .line 115
    .line 116
    new-instance p0, Lcom/apple/android/music/utils/StoreListener$c;

    .line 117
    .line 118
    const/4 p1, 0x0

    .line 119
    invoke-direct {p0, p1}, Lcom/apple/android/music/utils/StoreListener$c;-><init>(Landroid/os/Bundle;)V

    .line 120
    .line 121
    .line 122
    invoke-static {p0}, Lcom/apple/android/music/utils/StoreListener;->c(Lcom/apple/android/music/utils/StoreListener$c;)V

    .line 123
    .line 124
    .line 125
    :cond_1
    return-void
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getTargetFragment()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getTargetRequestCode()I

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/o;->onActivityResult(IILandroid/content/Intent;)V

    .line 22
    .line 23
    .line 24
    const/16 p3, 0x25

    .line 25
    .line 26
    if-ne p1, p3, :cond_2

    .line 27
    .line 28
    const/4 p1, -0x1

    .line 29
    if-ne p2, p1, :cond_1

    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->j:Lcom/apple/android/music/common/views/CustomTextView;

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    const/16 p2, 0x8

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 38
    .line 39
    .line 40
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/p;->k1()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    const/4 p1, 0x0

    .line 45
    invoke-virtual {p0, p1, p1}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 46
    .line 47
    .line 48
    :cond_2
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "inflater"

    .line 8
    .line 9
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-super/range {p0 .. p3}, Landroidx/fragment/app/o;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-virtual {v3, v4}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->parseArguments(Landroid/os/Bundle;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v3}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const-string v4, "contextualUpsell"

    .line 35
    .line 36
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    const-string v5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout"

    .line 41
    .line 42
    const/4 v6, 0x0

    .line 43
    if-eqz v3, :cond_0

    .line 44
    .line 45
    const v3, 0x7f0d07b5

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v3, v2, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const v3, 0x7f0d07b6

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v3, v2, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 69
    .line 70
    :goto_0
    const v2, 0x7f0a0ad7

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 78
    .line 79
    iput-object v2, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->e:Lcom/apple/android/music/common/views/CustomTextView;

    .line 80
    .line 81
    const v2, 0x7f0a0776

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 89
    .line 90
    iput-object v2, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->c:Lcom/apple/android/music/common/views/CustomTextView;

    .line 91
    .line 92
    const v2, 0x7f0a01bc

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 100
    .line 101
    iput-object v2, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->f:Lcom/apple/android/music/common/views/CustomTextView;

    .line 102
    .line 103
    const v2, 0x7f0a085d

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 111
    .line 112
    iput-object v2, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->g:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 113
    .line 114
    const v2, 0x7f0a0999

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 122
    .line 123
    iput-object v2, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->h:Lcom/apple/android/music/common/views/CustomTextView;

    .line 124
    .line 125
    const v2, 0x7f0a00a3

    .line 126
    .line 127
    .line 128
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    check-cast v2, Lcom/apple/android/music/common/views/Loader;

    .line 133
    .line 134
    iput-object v2, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->k:Lcom/apple/android/music/common/views/Loader;

    .line 135
    .line 136
    const v2, 0x7f0a03f9

    .line 137
    .line 138
    .line 139
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 144
    .line 145
    iput-object v2, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->d:Lcom/apple/android/music/common/views/CustomTextView;

    .line 146
    .line 147
    const v2, 0x7f0a0264

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    check-cast v2, Landroid/widget/ImageView;

    .line 155
    .line 156
    iput-object v2, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->y:Landroid/widget/ImageView;

    .line 157
    .line 158
    const v2, 0x7f0a0115

    .line 159
    .line 160
    .line 161
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    check-cast v2, Lcom/google/android/material/imageview/ShapeableImageView;

    .line 166
    .line 167
    iput-object v2, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->l:Lcom/google/android/material/imageview/ShapeableImageView;

    .line 168
    .line 169
    const v2, 0x7f0a02b4

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    check-cast v2, Lcom/apple/android/music/common/CustomImageView;

    .line 177
    .line 178
    iput-object v2, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->x:Lcom/apple/android/music/common/CustomImageView;

    .line 179
    .line 180
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    if-eqz v2, :cond_1

    .line 193
    .line 194
    new-instance v7, Le9/a;

    .line 195
    .line 196
    invoke-direct {v7}, Lq8/W2;-><init>()V

    .line 197
    .line 198
    .line 199
    iget-object v8, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->x:Lcom/apple/android/music/common/CustomImageView;

    .line 200
    .line 201
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getArtworkUrl()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v9

    .line 209
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 210
    .line 211
    .line 212
    move-result-object v14

    .line 213
    const/4 v13, 0x0

    .line 214
    const/4 v15, 0x0

    .line 215
    const/4 v10, 0x0

    .line 216
    const/4 v11, 0x0

    .line 217
    const/4 v12, 0x0

    .line 218
    const/high16 v16, 0x41000000    # 8.0f

    .line 219
    .line 220
    const/16 v17, 0x0

    .line 221
    .line 222
    invoke-static/range {v7 .. v17}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 223
    .line 224
    .line 225
    :cond_1
    iget-object v2, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->y:Landroid/widget/ImageView;

    .line 226
    .line 227
    if-eqz v2, :cond_2

    .line 228
    .line 229
    new-instance v3, Lcom/apple/android/music/commerce/fragments/W;

    .line 230
    .line 231
    const/4 v5, 0x0

    .line 232
    invoke-direct {v3, v0, v5}, Lcom/apple/android/music/commerce/fragments/W;-><init>(Landroidx/fragment/app/DialogFragment;I)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 236
    .line 237
    .line 238
    :cond_2
    const v2, 0x7f0a09e6

    .line 239
    .line 240
    .line 241
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 246
    .line 247
    iput-object v2, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->j:Lcom/apple/android/music/common/views/CustomTextView;

    .line 248
    .line 249
    invoke-static {}, LA/b;->g()Z

    .line 250
    .line 251
    .line 252
    move-result v2

    .line 253
    if-nez v2, :cond_4

    .line 254
    .line 255
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    const-string v3, "student"

    .line 264
    .line 265
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v2

    .line 269
    if-nez v2, :cond_4

    .line 270
    .line 271
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 272
    .line 273
    .line 274
    move-result-object v2

    .line 275
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    const-string v3, "studentsubscriptionoffers"

    .line 280
    .line 281
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    if-eqz v2, :cond_3

    .line 286
    .line 287
    goto :goto_1

    .line 288
    :cond_3
    iget-object v2, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->j:Lcom/apple/android/music/common/views/CustomTextView;

    .line 289
    .line 290
    if-eqz v2, :cond_5

    .line 291
    .line 292
    new-instance v3, Lcom/apple/android/music/commerce/fragments/X;

    .line 293
    .line 294
    const/4 v5, 0x0

    .line 295
    invoke-direct {v3, v5}, Lcom/apple/android/music/commerce/fragments/X;-><init>(I)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 299
    .line 300
    .line 301
    goto :goto_2

    .line 302
    :cond_4
    :goto_1
    iget-object v2, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->j:Lcom/apple/android/music/common/views/CustomTextView;

    .line 303
    .line 304
    if-eqz v2, :cond_5

    .line 305
    .line 306
    const/16 v3, 0x8

    .line 307
    .line 308
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 309
    .line 310
    .line 311
    :cond_5
    :goto_2
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    const v3, 0x7f050015

    .line 316
    .line 317
    .line 318
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    const/4 v3, 0x0

    .line 323
    if-eqz v2, :cond_10

    .line 324
    .line 325
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    const v5, 0x7f0807f1

    .line 330
    .line 331
    .line 332
    invoke-virtual {v2, v5}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    invoke-virtual {v1, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 337
    .line 338
    .line 339
    const/high16 v2, 0x41800000    # 16.0f

    .line 340
    .line 341
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 342
    .line 343
    .line 344
    move-result-object v5

    .line 345
    invoke-static {v2, v5}, Lcom/apple/android/music/utils/f1;->b(FLandroid/content/Context;)F

    .line 346
    .line 347
    .line 348
    move-result v2

    .line 349
    float-to-int v2, v2

    .line 350
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 351
    .line 352
    .line 353
    move-result-object v5

    .line 354
    invoke-virtual {v5}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v5

    .line 358
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v4

    .line 362
    if-eqz v4, :cond_d

    .line 363
    .line 364
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 365
    .line 366
    .line 367
    move-result-object v4

    .line 368
    instance-of v5, v4, Landroid/widget/FrameLayout$LayoutParams;

    .line 369
    .line 370
    if-eqz v5, :cond_6

    .line 371
    .line 372
    check-cast v4, Landroid/widget/FrameLayout$LayoutParams;

    .line 373
    .line 374
    goto :goto_3

    .line 375
    :cond_6
    move-object v4, v3

    .line 376
    :goto_3
    if-eqz v4, :cond_10

    .line 377
    .line 378
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 379
    .line 380
    .line 381
    move-result-object v5

    .line 382
    instance-of v7, v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 383
    .line 384
    if-eqz v7, :cond_7

    .line 385
    .line 386
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 387
    .line 388
    goto :goto_4

    .line 389
    :cond_7
    move-object v5, v3

    .line 390
    :goto_4
    if-eqz v5, :cond_8

    .line 391
    .line 392
    iget v5, v5, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 393
    .line 394
    goto :goto_5

    .line 395
    :cond_8
    move v5, v6

    .line 396
    :goto_5
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 397
    .line 398
    .line 399
    move-result-object v7

    .line 400
    instance-of v8, v7, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 401
    .line 402
    if-eqz v8, :cond_9

    .line 403
    .line 404
    check-cast v7, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 405
    .line 406
    goto :goto_6

    .line 407
    :cond_9
    move-object v7, v3

    .line 408
    :goto_6
    if-eqz v7, :cond_a

    .line 409
    .line 410
    iget v7, v7, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 411
    .line 412
    goto :goto_7

    .line 413
    :cond_a
    move v7, v6

    .line 414
    :goto_7
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 415
    .line 416
    .line 417
    move-result-object v8

    .line 418
    instance-of v9, v8, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 419
    .line 420
    if-eqz v9, :cond_b

    .line 421
    .line 422
    check-cast v8, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 423
    .line 424
    goto :goto_8

    .line 425
    :cond_b
    move-object v8, v3

    .line 426
    :goto_8
    if-eqz v8, :cond_c

    .line 427
    .line 428
    iget v6, v8, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 429
    .line 430
    :cond_c
    invoke-virtual {v4, v5, v2, v7, v6}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 431
    .line 432
    .line 433
    goto :goto_a

    .line 434
    :cond_d
    const v2, 0x7f0a0619

    .line 435
    .line 436
    .line 437
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    check-cast v2, Landroidx/constraintlayout/widget/Guideline;

    .line 442
    .line 443
    if-eqz v2, :cond_10

    .line 444
    .line 445
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 446
    .line 447
    .line 448
    move-result-object v4

    .line 449
    instance-of v5, v4, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 450
    .line 451
    if-eqz v5, :cond_e

    .line 452
    .line 453
    check-cast v4, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 454
    .line 455
    goto :goto_9

    .line 456
    :cond_e
    move-object v4, v3

    .line 457
    :goto_9
    if-eqz v4, :cond_f

    .line 458
    .line 459
    const v5, 0x3f333333    # 0.7f

    .line 460
    .line 461
    .line 462
    iput v5, v4, Landroidx/constraintlayout/widget/ConstraintLayout$b;->c:F

    .line 463
    .line 464
    :cond_f
    invoke-virtual {v2, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 468
    .line 469
    .line 470
    move-result-object v2

    .line 471
    const v4, 0x7f0705e1

    .line 472
    .line 473
    .line 474
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 475
    .line 476
    .line 477
    move-result v2

    .line 478
    iget-object v4, v0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->l:Lcom/google/android/material/imageview/ShapeableImageView;

    .line 479
    .line 480
    if-eqz v4, :cond_10

    .line 481
    .line 482
    invoke-virtual {v4}, Lcom/google/android/material/imageview/ShapeableImageView;->getShapeAppearanceModel()LBf/j;

    .line 483
    .line 484
    .line 485
    move-result-object v5

    .line 486
    invoke-virtual {v5}, LBf/j;->g()LBf/j$a;

    .line 487
    .line 488
    .line 489
    move-result-object v5

    .line 490
    invoke-static {v6}, LN5/b0;->c(I)LBf/d;

    .line 491
    .line 492
    .line 493
    move-result-object v7

    .line 494
    iput-object v7, v5, LBf/j$a;->b:LBf/d;

    .line 495
    .line 496
    invoke-static {v7}, LBf/j$a;->b(LBf/d;)F

    .line 497
    .line 498
    .line 499
    invoke-virtual {v5, v2}, LBf/j$a;->g(F)V

    .line 500
    .line 501
    .line 502
    invoke-static {v6}, LN5/b0;->c(I)LBf/d;

    .line 503
    .line 504
    .line 505
    move-result-object v6

    .line 506
    iput-object v6, v5, LBf/j$a;->a:LBf/d;

    .line 507
    .line 508
    invoke-static {v6}, LBf/j$a;->b(LBf/d;)F

    .line 509
    .line 510
    .line 511
    invoke-virtual {v5, v2}, LBf/j$a;->f(F)V

    .line 512
    .line 513
    .line 514
    invoke-virtual {v5}, LBf/j$a;->a()LBf/j;

    .line 515
    .line 516
    .line 517
    move-result-object v2

    .line 518
    invoke-virtual {v4, v2}, Lcom/google/android/material/imageview/ShapeableImageView;->setShapeAppearanceModel(LBf/j;)V

    .line 519
    .line 520
    .line 521
    :cond_10
    :goto_a
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 522
    .line 523
    .line 524
    move-result-object v2

    .line 525
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getCipEligibleLiveResult()Landroidx/lifecycle/H;

    .line 526
    .line 527
    .line 528
    move-result-object v2

    .line 529
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 530
    .line 531
    .line 532
    move-result-object v4

    .line 533
    new-instance v5, LSb/p5;

    .line 534
    .line 535
    const/4 v6, 0x2

    .line 536
    invoke-direct {v5, v0, v6}, LSb/p5;-><init>(Ljava/lang/Object;I)V

    .line 537
    .line 538
    .line 539
    new-instance v6, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$sam$androidx_lifecycle_Observer$0;

    .line 540
    .line 541
    invoke-direct {v6, v5}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 542
    .line 543
    .line 544
    invoke-virtual {v2, v4, v6}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 548
    .line 549
    .line 550
    move-result-object v2

    .line 551
    invoke-static {v2}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 552
    .line 553
    .line 554
    move-result-object v2

    .line 555
    new-instance v4, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$a;

    .line 556
    .line 557
    invoke-direct {v4, v0, v3}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment$a;-><init>(Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;Lkotlin/coroutines/Continuation;)V

    .line 558
    .line 559
    .line 560
    const/4 v0, 0x3

    .line 561
    invoke-static {v2, v3, v3, v4, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 562
    .line 563
    .line 564
    return-object v1
.end method

.method public final onSignInSuccessful()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->j:Lcom/apple/android/music/common/views/CustomTextView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x8

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final p1(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V
    .locals 2

    .line 1
    const-string v0, "skuDetailsReponse"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->setData(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->e:Lcom/apple/android/music/common/views/CustomTextView;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getMainTitle()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->c:Lcom/apple/android/music/common/views/CustomTextView;

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getMainDescription()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getCaption()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->f:Lcom/apple/android/music/common/views/CustomTextView;

    .line 54
    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getCaption()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 66
    .line 67
    .line 68
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->f:Lcom/apple/android/music/common/views/CustomTextView;

    .line 69
    .line 70
    if-eqz p1, :cond_4

    .line 71
    .line 72
    new-instance v0, Lcom/apple/android/music/commerce/fragments/a0;

    .line 73
    .line 74
    move-object v1, p0

    .line 75
    check-cast v1, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

    .line 76
    .line 77
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/fragments/a0;-><init>(Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->f:Lcom/apple/android/music/common/views/CustomTextView;

    .line 85
    .line 86
    if-eqz p1, :cond_4

    .line 87
    .line 88
    const/16 v0, 0x8

    .line 89
    .line 90
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 91
    .line 92
    .line 93
    :cond_4
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSecondaryButtonText()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-eqz p1, :cond_6

    .line 102
    .line 103
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->h:Lcom/apple/android/music/common/views/CustomTextView;

    .line 104
    .line 105
    if-eqz p1, :cond_5

    .line 106
    .line 107
    const/4 v0, 0x0

    .line 108
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 109
    .line 110
    .line 111
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->h:Lcom/apple/android/music/common/views/CustomTextView;

    .line 112
    .line 113
    if-eqz p1, :cond_6

    .line 114
    .line 115
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSecondaryButtonText()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 124
    .line 125
    .line 126
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->g:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 127
    .line 128
    if-eqz p1, :cond_7

    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getButtonText()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 139
    .line 140
    .line 141
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->d:Lcom/apple/android/music/common/views/CustomTextView;

    .line 142
    .line 143
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getFootNotes()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/commerce/fragments/p;->l1(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    return-void
.end method
