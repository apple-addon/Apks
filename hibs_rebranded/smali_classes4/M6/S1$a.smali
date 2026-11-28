.class public LM6/S1$a;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/S1;->initUI(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/S1;


# direct methods
.method public constructor <init>(LM6/S1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/S1$a;->a:LM6/S1;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/OnMultiClickListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onMultiClick(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;

    .line 6
    .line 7
    const-string v1, "open_drawer"

    .line 8
    .line 9
    const/4 v2, -0x1

    .line 10
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;-><init>(Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
