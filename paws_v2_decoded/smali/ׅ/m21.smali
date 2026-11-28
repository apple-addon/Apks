.class public final Lׅ/m21;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:J

.field public final synthetic B:Lׅ/n21;


# direct methods
.method public constructor <init>(Lׅ/n21;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/m21;->B:Lׅ/n21;

    .line 5
    .line 6
    iput-wide p2, p0, Lׅ/m21;->A:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 7

    .line 1
    iget-object p2, p0, Lׅ/m21;->B:Lׅ/n21;

    .line 2
    .line 3
    iget-object p2, p2, Lׅ/n21;->B:Landroid/content/Context;

    .line 4
    .line 5
    const v0, 0x7f0d0037

    .line 6
    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-wide v2, p0, Lׅ/m21;->A:J

    .line 13
    .line 14
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    const v3, 0x7f0d0072

    .line 19
    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    move-object v2, p0

    .line 24
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    const-string p2, "null cannot be cast to non-null type com.maxmpz.widget.app.PseudoAlertDialog"

    .line 28
    .line 29
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast p1, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 33
    .line 34
    const p2, 0x7f08021e

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 38
    .line 39
    .line 40
    return-void
.end method
