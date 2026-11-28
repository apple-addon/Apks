.class public Lcom/auraudio/music/ui/fragment/H$n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/H;->I2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public final synthetic b:Lcom/auraudio/music/ui/fragment/H;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/H;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H$n;->b:Lcom/auraudio/music/ui/fragment/H;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H$n;->a:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/fragment/H$n;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H$n;->b()V

    return-void
.end method


# virtual methods
.method public final synthetic b()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->getInstance()Lcom/auraudio/music/media/api/protocol/core/BtServerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/ui/fragment/H$n$a;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H$n$a;-><init>(Lcom/auraudio/music/ui/fragment/H$n;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->start(Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onFailed()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$n;->a:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onSuccess()V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->getInstance()Lcom/auraudio/music/media/api/protocol/core/BtServerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->init()V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljava/lang/Thread;

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/ui/fragment/K;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/K;-><init>(Lcom/auraudio/music/ui/fragment/H$n;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 19
    .line 20
    .line 21
    return-void
.end method
