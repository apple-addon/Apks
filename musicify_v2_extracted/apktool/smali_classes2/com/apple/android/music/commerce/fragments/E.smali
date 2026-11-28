.class public final synthetic Lcom/apple/android/music/commerce/fragments/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/commerce/fragments/E;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/E;->b:Landroidx/fragment/app/o;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/E;->b:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/commerce/fragments/E;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/model/InvoiceSettingsResponse;

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;

    .line 11
    .line 12
    iget-object p0, v0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->a:Lq8/V4;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    iget-object p0, p0, Lq8/V4;->i0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/model/InvoiceSettingsResponse;->getCurrentInvoiceSetting()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/CustomSwitch;->setChecked(Z)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void

    .line 32
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/Error;

    .line 33
    .line 34
    check-cast v0, Lcom/apple/android/music/commerce/fragments/F;

    .line 35
    .line 36
    invoke-virtual {v0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    sget-object p0, Lcom/apple/android/music/storeapi/model/Error;->Success:Lcom/apple/android/music/storeapi/model/Error;

    .line 43
    .line 44
    if-eq p1, p0, :cond_3

    .line 45
    .line 46
    if-nez p1, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/F;->onSignInCancelled()V

    .line 50
    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_3
    :goto_1
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/fragments/F;->g1(Lcom/apple/android/music/storeapi/model/Error;)V

    .line 54
    .line 55
    .line 56
    :goto_2
    return-void

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
