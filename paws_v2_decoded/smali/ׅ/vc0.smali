.class public final synthetic Lׅ/vc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/vc0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/vc0;->A:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/vc0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/vc0;->A:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 7
    .line 8
    sget-object v1, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->H()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lׅ/vc0;->A:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 15
    .line 16
    sget-object v1, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 17
    .line 18
    const-string v1, "CANCELLED"

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-static {v0, v1, v2}, Lׅ/th;->d(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_1
    iget-object v0, p0, Lׅ/vc0;->A:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 26
    .line 27
    iget v1, v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 28
    .line 29
    const/4 v2, 0x3

    .line 30
    if-ne v1, v2, :cond_1

    .line 31
    .line 32
    iget-boolean v1, v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->j:Z

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->H()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v1, 0x4

    .line 41
    iput v1, v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->О()Landroid/widget/TextView;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const v2, 0x7f080326

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    const v1, 0x7f0d0233

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lcom/maxmpz/widget/base/FastButton;

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 68
    .line 69
    .line 70
    :cond_1
    :goto_0
    return-void

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
