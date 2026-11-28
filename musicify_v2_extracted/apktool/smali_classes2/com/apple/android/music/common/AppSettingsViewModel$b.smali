.class public final Lcom/apple/android/music/common/AppSettingsViewModel$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/AppSettingsViewModel;->updateInvoiceSettings(Ljava/lang/Boolean;Ljava/lang/Boolean;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/music/model/InvoiceSettingsResponse;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/AppSettingsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/AppSettingsViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/AppSettingsViewModel$b;->a:Lcom/apple/android/music/common/AppSettingsViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/model/InvoiceSettingsResponse;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/model/InvoiceSettingsResponse;->getCurrentInvoiceSetting()Z

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/AppSettingsViewModel$b;->a:Lcom/apple/android/music/common/AppSettingsViewModel;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/model/InvoiceSettingsResponse;->isInvoiceDialogSeenByUser()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/common/AppSettingsViewModel;->b(Lcom/apple/android/music/common/AppSettingsViewModel;Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
