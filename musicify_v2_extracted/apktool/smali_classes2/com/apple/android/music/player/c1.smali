.class public final Lcom/apple/android/music/player/c1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/apple/android/music/player/e1;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/e1;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/c1;->b:Lcom/apple/android/music/player/e1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/c1;->a:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 11

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/player/c1;->b:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const v0, 0x7f0a09b5

    .line 14
    .line 15
    .line 16
    invoke-static {p2, v0}, LM9/p;->a(Landroid/content/Context;I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    new-instance v10, Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 22
    .line 23
    .line 24
    sget-object p2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 25
    .line 26
    invoke-virtual {p2}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->getActionName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, "actionType"

    .line 31
    .line 32
    invoke-virtual {v10, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    const-string v0, "targetId"

    .line 36
    .line 37
    const-string v1, "AudioQualitySettings"

    .line 38
    .line 39
    invoke-virtual {v10, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-string v0, "cancel"

    .line 47
    .line 48
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v8

    .line 58
    invoke-virtual {p2}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->getActionName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v9

    .line 62
    iget-object v5, p0, Lcom/apple/android/music/player/c1;->a:Ljava/lang/String;

    .line 63
    .line 64
    const-string v7, "AudioQualitySettings"

    .line 65
    .line 66
    const-string v2, "QualityDisclosureModal"

    .line 67
    .line 68
    const-string v3, "Audio Quality Disclosure"

    .line 69
    .line 70
    const/4 v4, 0x0

    .line 71
    move-object v1, p1

    .line 72
    invoke-static/range {v1 .. v10}, Lcom/apple/android/music/metrics/b;->y(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method
