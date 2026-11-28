.class Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/DeviceAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DeleteListener"
.end annotation


# instance fields
.field private position:I

.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DeviceAdapter;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->position:I

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->position:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-lez p1, :cond_2

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 12
    .line 13
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    add-int/lit8 p1, p1, -0x1

    .line 20
    .line 21
    iget v0, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->position:I

    .line 22
    .line 23
    if-ge p1, v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 27
    .line 28
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;

    .line 35
    .line 36
    new-instance v0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener$1;

    .line 37
    .line 38
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener$1;-><init>(Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;)V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 42
    .line 43
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->access$200(Lcom/auraudio/music/ui/adapters/DeviceAdapter;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const/4 v2, 0x0

    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 51
    .line 52
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DeviceAdapter;)Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {v1, p1, v2, v0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->sendUsbInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;ZLcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;->this$0:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 61
    .line 62
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DeviceAdapter;)Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-static {v1, p1, v2, v0}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->sendUsbInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;ZLcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    :goto_0
    return-void
.end method
