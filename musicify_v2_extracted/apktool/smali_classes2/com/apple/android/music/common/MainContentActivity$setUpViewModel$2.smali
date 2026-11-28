.class public final Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$2;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/MainContentActivity;->L0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002*\u0001\u0000\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016\u00a8\u0006\u0006"
    }
    d2 = {
        "com/apple/android/music/common/MainContentActivity$setUpViewModel$2",
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;",
        "",
        "onUpdate",
        "",
        "actionModeTitle",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/MainContentActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/MainContentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$2;->this$0:Lcom/apple/android/music/common/MainContentActivity;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$2;->onUpdate(Ljava/lang/String;)V

    return-void
.end method

.method public onUpdate(Ljava/lang/String;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$2;->this$0:Lcom/apple/android/music/common/MainContentActivity;

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/MainContentActivity;->u1:Lo/b;

    if-eqz p0, :cond_0

    .line 4
    invoke-virtual {p0, p1}, Lo/b;->o(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method
