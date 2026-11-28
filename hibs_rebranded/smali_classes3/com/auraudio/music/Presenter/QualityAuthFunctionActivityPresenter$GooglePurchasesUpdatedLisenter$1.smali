.class Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/billingclient/api/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;->onPurchasesUpdated(Lcom/android/billingclient/api/o;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;

.field final synthetic val$p:Lcom/android/billingclient/api/Purchase;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;Lcom/android/billingclient/api/Purchase;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter$1;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter$1;->val$p:Lcom/android/billingclient/api/Purchase;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onConsumeResponse(Lcom/android/billingclient/api/o;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/android/billingclient/api/o;->c()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter$1;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;->access$1500(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;)Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 18
    .line 19
    iget-object p2, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter$1;->val$p:Lcom/android/billingclient/api/Purchase;

    .line 20
    .line 21
    invoke-virtual {p2}, Lcom/android/billingclient/api/Purchase;->j()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-static {p1, p2}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$1600(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter$1;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;->access$1500(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;)Ljava/lang/ref/WeakReference;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter$1;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;->access$1500(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;)Ljava/lang/ref/WeakReference;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 52
    .line 53
    iget-object p2, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter$1;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;

    .line 54
    .line 55
    invoke-static {p2}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;->access$1500(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;)Ljava/lang/ref/WeakReference;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    check-cast p2, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 64
    .line 65
    invoke-static {p2}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Landroid/app/Activity;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    const v0, 0x7f1302e7

    .line 78
    .line 79
    .line 80
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-static {p1, p2}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$1400(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter$1;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;

    .line 88
    .line 89
    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;->access$1700(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 94
    .line 95
    .line 96
    :goto_0
    return-void
.end method
