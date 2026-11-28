.class public final Lׅ/l21;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:Lׅ/n21;

.field public final synthetic B:Z

.field public final synthetic X:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;


# direct methods
.method public constructor <init>(ZLׅ/n21;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lׅ/l21;->B:Z

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/l21;->A:Lׅ/n21;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/l21;->X:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 11

    .line 1
    iget-object v6, p0, Lׅ/l21;->A:Lׅ/n21;

    .line 2
    .line 3
    iget-object v7, v6, Lׅ/n21;->A:Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 4
    .line 5
    iget-object v8, v6, Lׅ/n21;->B:Landroid/content/Context;

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    if-ne p2, v0, :cond_1

    .line 9
    .line 10
    iget-boolean v0, p0, Lׅ/l21;->B:Z

    .line 11
    .line 12
    iget-object v9, p0, Lׅ/l21;->X:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 13
    .line 14
    const-string v10, "null cannot be cast to non-null type com.maxmpz.widget.app.PseudoAlertDialog"

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    const v0, 0x7f0d0034

    .line 19
    .line 20
    .line 21
    invoke-static {v8, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    const v2, 0x7f0d00cf

    .line 28
    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    move-object v1, p0

    .line 32
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, v6, Lׅ/n21;->L:Lׅ/v8;

    .line 36
    .line 37
    new-instance v1, Lׅ/ka;

    .line 38
    .line 39
    const/16 v2, 0x16

    .line 40
    .line 41
    invoke-direct {v1, v6, v2, v9}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object v2, v7, Lׅ/vl0;->T:Lׅ/nk0;

    .line 45
    .line 46
    iget v2, v2, Lׅ/nk0;->j0:F

    .line 47
    .line 48
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 49
    .line 50
    mul-float v2, v2, v3

    .line 51
    .line 52
    float-to-int v2, v2

    .line 53
    int-to-long v2, v2

    .line 54
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 55
    .line 56
    .line 57
    invoke-static {p1, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    move-object v0, p1

    .line 61
    check-cast v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 62
    .line 63
    const v1, 0x7f08021e

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_0
    iget-object v0, v7, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 71
    .line 72
    invoke-virtual {v0}, Lׅ/wn1;->Х()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_1

    .line 77
    .line 78
    const v0, 0x7f0d0037

    .line 79
    .line 80
    .line 81
    invoke-static {v8, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    const/4 v3, 0x0

    .line 86
    const/4 v4, 0x0

    .line 87
    const v2, 0x7f0d0069

    .line 88
    .line 89
    .line 90
    move-object v1, p0

    .line 91
    move-object v5, v9

    .line 92
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    invoke-static {p1, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    move-object v0, p1

    .line 99
    check-cast v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 100
    .line 101
    const v1, 0x7f080207

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toProgress(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 105
    .line 106
    .line 107
    const v0, 0x7f0d015b

    .line 108
    .line 109
    .line 110
    invoke-static {v8, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    new-instance v1, Lׅ/k21;

    .line 115
    .line 116
    const/4 v2, 0x0

    .line 117
    invoke-direct {v1, p1, v2, v0}, Lׅ/k21;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 121
    .line 122
    .line 123
    :cond_1
    return-void
.end method
