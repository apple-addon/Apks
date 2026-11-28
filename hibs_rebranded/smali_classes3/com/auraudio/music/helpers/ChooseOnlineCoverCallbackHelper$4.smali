.class Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$4;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$4;->this$0:Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 2
    .line 3
    .line 4
    iget p1, p1, Landroid/os/Message;->what:I

    .line 5
    .line 6
    const/16 v0, 0x67

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$4;->this$0:Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->access$100(Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
