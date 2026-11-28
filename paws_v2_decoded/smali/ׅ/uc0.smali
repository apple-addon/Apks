.class public final synthetic Lׅ/uc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/uc0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/uc0;->A:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Lׅ/uc0;->B:I

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/uc0;->A:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget-object v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 11
    .line 12
    new-instance v0, Landroid/content/Intent;

    .line 13
    .line 14
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const-string v4, "com.maxmpz.audioplayer.dialogs.MusicFoldersActivity"

    .line 22
    .line 23
    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v2, v0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 31
    .line 32
    .line 33
    return-object v1

    .line 34
    :pswitch_0
    sget-object v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 37
    .line 38
    .line 39
    return-object v1

    .line 40
    :pswitch_1
    sget-object v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Н()V

    .line 43
    .line 44
    .line 45
    return-object v1

    .line 46
    :pswitch_2
    sget-object v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Н()V

    .line 49
    .line 50
    .line 51
    return-object v1

    .line 52
    :pswitch_3
    sget-object v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 53
    .line 54
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->р()V

    .line 55
    .line 56
    .line 57
    return-object v1

    .line 58
    :pswitch_4
    sget-object v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 59
    .line 60
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Н()V

    .line 61
    .line 62
    .line 63
    return-object v1

    .line 64
    :pswitch_5
    invoke-static {v2}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->К(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;)V

    .line 65
    .line 66
    .line 67
    return-object v1

    .line 68
    :pswitch_6
    sget-object v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 69
    .line 70
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Н()V

    .line 71
    .line 72
    .line 73
    return-object v1

    .line 74
    nop

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
