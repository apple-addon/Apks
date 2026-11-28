.class public Lcom/apple/android/music/model/InvoiceSettings;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field private invoiceReductionMasterSwitch:Z

.field private invoiceReductionSeenModal:Z


# direct methods
.method public constructor <init>(ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/model/InvoiceSettings;->invoiceReductionMasterSwitch:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/model/InvoiceSettings;->invoiceReductionSeenModal:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getCurrentInvoiceSetting()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/InvoiceSettings;->invoiceReductionMasterSwitch:Z

    .line 2
    .line 3
    return p0
.end method

.method public isInvoiceDialogSeenByUser()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/InvoiceSettings;->invoiceReductionSeenModal:Z

    .line 2
    .line 3
    return p0
.end method

.method public setCurrentInvoiceSetting(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/InvoiceSettings;->invoiceReductionMasterSwitch:Z

    .line 2
    .line 3
    return-void
.end method

.method public setInvoiceDialogSeenByUser(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/InvoiceSettings;->invoiceReductionSeenModal:Z

    .line 2
    .line 3
    return-void
.end method
