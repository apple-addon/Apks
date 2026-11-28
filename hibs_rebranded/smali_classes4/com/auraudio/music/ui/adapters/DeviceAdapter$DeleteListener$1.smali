.class Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener$1;->this$1:Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public badToken()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener$1;->this$1:Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;

    .line 4
    .line 5
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 6
    .line 7
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DeviceAdapter;)Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-class v2, Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener$1;->this$1:Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;

    .line 17
    .line 18
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 19
    .line 20
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DeviceAdapter;)Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener$1;->this$1:Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;

    .line 28
    .line 29
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DeviceAdapter;)Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public ctrlerror(I)V
    .locals 0

    return-void
.end method

.method public ctrlsuccess()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener$1;->this$1:Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener$1;->this$1:Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;

    .line 14
    .line 15
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->access$000(Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-lt v0, v1, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener$1;->this$1:Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;

    .line 22
    .line 23
    iget-object v1, v0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 24
    .line 25
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->access$000(Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-interface {v1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener$1;->this$1:Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DeviceAdapter;)Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener$1;->this$1:Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;

    .line 45
    .line 46
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 47
    .line 48
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Activity/DeviceInfoActivity;->x3(Ljava/util/List;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener$1;->this$1:Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;

    .line 54
    .line 55
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 58
    .line 59
    .line 60
    return-void
.end method
