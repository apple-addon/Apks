.class public final Lׅ/ri;
.super Landroid/companion/CompanionDeviceManager$Callback;
.source "_"


# instance fields
.field public final synthetic B:Lׅ/kp1;

.field public final synthetic В:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lׅ/kp1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ri;->В:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/ri;->B:Lׅ/kp1;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/companion/CompanionDeviceManager$Callback;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAssociationCreated(Landroid/companion/AssociationInfo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ri;->B:Lׅ/kp1;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/companion/AssociationInfo;->getId()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, p1}, Lׅ/kp1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onAssociationPending(Landroid/content/IntentSender;)V
    .locals 7

    .line 1
    :try_start_0
    iget-object v0, p0, Lׅ/ri;->В:Landroid/app/Activity;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    const/4 v6, 0x0

    .line 5
    const/16 v2, 0x5209

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    move-object v1, p1

    .line 10
    invoke-virtual/range {v0 .. v6}, Landroid/app/Activity;->startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;III)V
    :try_end_0
    .catch Landroid/content/IntentSender$SendIntentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catch_0
    move-exception v0

    .line 15
    move-object p1, v0

    .line 16
    const-string v0, "CDMHelper"

    .line 17
    .line 18
    const-string v1, "Failed to launch CDM association"

    .line 19
    .line 20
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onFailure(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    return-void
.end method
