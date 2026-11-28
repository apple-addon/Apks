.class public final synthetic Lcom/apple/android/music/commerce/fragments/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/commerce/fragments/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/commerce/fragments/g;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/g;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/commerce/fragments/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/commerce/fragments/g;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->W:I

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->banner:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 17
    .line 18
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 19
    .line 20
    check-cast v1, LQ7/e;

    .line 21
    .line 22
    iget-object v10, v1, LQ7/e;->j:Ljava/lang/String;

    .line 23
    .line 24
    const/4 v8, 0x0

    .line 25
    const-string v9, "mli_start"

    .line 26
    .line 27
    const-string v5, "GetStarted"

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v7, 0x0

    .line 31
    invoke-static/range {v2 .. v10}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, v1, LQ7/e;->g:Loi/a;

    .line 35
    .line 36
    if-eqz p0, :cond_0

    .line 37
    .line 38
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    :cond_0
    check-cast v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 42
    .line 43
    iget-object p0, v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->k:Landroidx/lifecycle/d0;

    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->dismissBanner()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :pswitch_0
    check-cast v1, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

    .line 56
    .line 57
    iget-object p0, v1, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->M:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    const-string v2, "studentreverification"

    .line 75
    .line 76
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    if-eqz p0, :cond_1

    .line 81
    .line 82
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    const/4 v2, 0x1

    .line 87
    invoke-virtual {p0, v2}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->setNoLongerStudentFlow(Z)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 95
    .line 96
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 97
    .line 98
    const/4 v8, 0x0

    .line 99
    const/4 v9, 0x0

    .line 100
    const-string v6, "NoLongerStudent"

    .line 101
    .line 102
    const/4 v7, 0x0

    .line 103
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 104
    .line 105
    .line 106
    check-cast v0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 107
    .line 108
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, v0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->s1(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V

    .line 112
    .line 113
    .line 114
    :cond_1
    return-void

    .line 115
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
