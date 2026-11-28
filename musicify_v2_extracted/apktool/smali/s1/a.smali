.class public final Ls1/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQ0/f;


# instance fields
.field public final a:Landroid/view/contentcapture/ContentCaptureSession;

.field public final b:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls1/a;->a:Landroid/view/contentcapture/ContentCaptureSession;

    .line 5
    .line 6
    iput-object p2, p0, Ls1/a;->b:Landroid/view/View;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/autofill/AutofillId;J)Ls1/b;
    .locals 0

    .line 1
    iget-object p0, p0, Ls1/a;->a:Landroid/view/contentcapture/ContentCaptureSession;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Landroid/view/contentcapture/ContentCaptureSession;->newVirtualViewStructure(Landroid/view/autofill/AutofillId;J)Landroid/view/ViewStructure;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance p1, Ls1/b;

    .line 8
    .line 9
    invoke-direct {p1, p0}, Ls1/b;-><init>(Landroid/view/ViewStructure;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final b(Landroid/view/autofill/AutofillId;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ls1/a;->a:Landroid/view/contentcapture/ContentCaptureSession;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/view/contentcapture/ContentCaptureSession;->notifyViewDisappeared(Landroid/view/autofill/AutofillId;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(Landroid/view/autofill/AutofillId;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ls1/a;->a:Landroid/view/contentcapture/ContentCaptureSession;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Landroid/view/contentcapture/ContentCaptureSession;->notifyViewTextChanged(Landroid/view/autofill/AutofillId;Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final d(Landroid/view/ViewStructure;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ls1/a;->a:Landroid/view/contentcapture/ContentCaptureSession;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/view/contentcapture/ContentCaptureSession;->notifyViewAppeared(Landroid/view/ViewStructure;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e(J)Landroid/view/autofill/AutofillId;
    .locals 1

    .line 1
    iget-object v0, p0, Ls1/a;->a:Landroid/view/contentcapture/ContentCaptureSession;

    .line 2
    .line 3
    iget-object p0, p0, Ls1/a;->b:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getAutofillId()Landroid/view/autofill/AutofillId;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {v0, p0, p1, p2}, Landroid/view/contentcapture/ContentCaptureSession;->newAutofillId(Landroid/view/autofill/AutofillId;J)Landroid/view/autofill/AutofillId;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final flush()V
    .locals 5

    .line 1
    iget-object v0, p0, Ls1/a;->a:Landroid/view/contentcapture/ContentCaptureSession;

    .line 2
    .line 3
    iget-object p0, p0, Ls1/a;->b:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getAutofillId()Landroid/view/autofill/AutofillId;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v1, 0x1

    .line 10
    new-array v1, v1, [J

    .line 11
    .line 12
    const-wide/high16 v2, -0x8000000000000000L

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    aput-wide v2, v1, v4

    .line 16
    .line 17
    invoke-virtual {v0, p0, v1}, Landroid/view/contentcapture/ContentCaptureSession;->notifyViewsDisappeared(Landroid/view/autofill/AutofillId;[J)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
