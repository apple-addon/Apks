.class public final Ls6/A;
.super Landroid/os/ResultReceiver;
.source "MusicApp"


# instance fields
.field public final synthetic a:Ls6/h;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/b;Landroid/os/Handler;Ls6/h;)V
    .locals 0

    .line 1
    iput-object p3, p0, Ls6/A;->a:Ls6/h;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/os/ResultReceiver;-><init>(Landroid/os/Handler;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onReceiveResult(ILandroid/os/Bundle;)V
    .locals 2

    .line 1
    new-instance p1, Ls6/i;

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget v0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 10
    .line 11
    const-string v0, "IN_APP_MESSAGE_RESPONSE_CODE"

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p2, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 15
    .line 16
    .line 17
    const-string v0, "IN_APP_MESSAGE_PURCHASE_TOKEN"

    .line 18
    .line 19
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    const-string v0, "IN_APP_MESSAGE_PURCHASE_ID"

    .line 23
    .line 24
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object p0, p0, Ls6/A;->a:Ls6/h;

    .line 31
    .line 32
    invoke-interface {p0, p1}, Ls6/h;->onInAppMessageResponse(Ls6/i;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
