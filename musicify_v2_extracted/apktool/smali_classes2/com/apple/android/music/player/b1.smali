.class public final Lcom/apple/android/music/player/b1;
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
    iput-object p1, p0, Lcom/apple/android/music/player/b1;->b:Lcom/apple/android/music/player/e1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/b1;->a:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 10

    .line 1
    new-instance v9, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->getActionName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    const-string v0, "actionType"

    .line 13
    .line 14
    invoke-virtual {v9, v0, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    const-string p2, "targetId"

    .line 18
    .line 19
    const-string v0, "cancel"

    .line 20
    .line 21
    invoke-virtual {v9, p2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    iget-object p2, p0, Lcom/apple/android/music/player/b1;->b:Lcom/apple/android/music/player/e1;

    .line 25
    .line 26
    invoke-virtual {p2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const-string v1, "AudioQualitySettings"

    .line 31
    .line 32
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->getActionName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    iget-object v4, p0, Lcom/apple/android/music/player/b1;->a:Ljava/lang/String;

    .line 47
    .line 48
    const-string v6, "cancel"

    .line 49
    .line 50
    const-string v1, "QualityDisclosureModal"

    .line 51
    .line 52
    const-string v2, "Audio Quality Disclosure"

    .line 53
    .line 54
    const/4 v3, 0x0

    .line 55
    move-object v0, p2

    .line 56
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/metrics/b;->y(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method
