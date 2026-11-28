.class Lcom/apple/android/music/common/activity/BaseActivity$21;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/BaseActivity;->L0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$21;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;)V
    .locals 2

    .line 2
    sget v0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity$21;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 4
    new-instance v0, Lcom/apple/android/music/utils/K0;

    .line 5
    iget-object v1, p1, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;->a:Ljava/lang/String;

    .line 6
    invoke-direct {v0, v1}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 7
    iget-object v1, p1, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;->b:Ljava/lang/String;

    iput-object v1, v0, Lcom/apple/android/music/utils/K0;->c:Ljava/lang/String;

    .line 8
    iget-object v1, p1, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;->c:Ljava/lang/String;

    iput-object v1, v0, Lcom/apple/android/music/utils/K0;->b:Ljava/lang/String;

    .line 9
    iget-object p1, p1, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iput-object p1, v0, Lcom/apple/android/music/utils/K0;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity$21;->onUpdate(Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;)V

    return-void
.end method
