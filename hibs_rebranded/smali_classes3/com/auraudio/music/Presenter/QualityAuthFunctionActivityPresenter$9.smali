.class Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/billingclient/api/B;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->startGooglePay()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onProductDetailsResponse(Lcom/android/billingclient/api/o;Lcom/android/billingclient/api/G;)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Lcom/android/billingclient/api/G;->b()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1}, Lcom/android/billingclient/api/o;->c()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-string v1, "QualityAuthPresenter"

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    if-eqz p2, :cond_1

    .line 14
    .line 15
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_2

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Lcom/android/billingclient/api/A;

    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/android/billingclient/api/A;->e()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v2, Lcom/auraudio/music/tools/HibyPayTool;->SKUID:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-static {}, Lcom/auraudio/music/tools/HibyPayTool;->getInstance()Lcom/auraudio/music/tools/HibyPayTool;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v2, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 48
    .line 49
    invoke-static {v2}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Landroid/app/Activity;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v0, p2, v2}, Lcom/auraudio/music/tools/HibyPayTool;->launchBillingFlow(Lcom/android/billingclient/api/A;Landroid/app/Activity;)Lcom/android/billingclient/api/o;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p2}, Lcom/android/billingclient/api/o;->c()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_0

    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 64
    .line 65
    invoke-static {v0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Landroid/app/Activity;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    const v3, 0x7f1302e7

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-static {v0, v2}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$1400(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2}, Lcom/android/billingclient/api/o;->a()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-static {v1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 96
    .line 97
    invoke-static {p2}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Landroid/app/Activity;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    const v2, 0x7f1302e8

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-static {p2, v0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$1400(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/android/billingclient/api/o;->a()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 124
    .line 125
    .line 126
    :cond_2
    return-void
.end method
