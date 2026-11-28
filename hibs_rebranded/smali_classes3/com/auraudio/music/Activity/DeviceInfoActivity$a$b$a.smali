.class public Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoEarphone;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;Ljava/util/List;Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoEarphone;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;->d:Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;->a:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;->b:Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoEarphone;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;->c:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public badToken()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;->d:Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;

    .line 4
    .line 5
    iget-object v1, v1, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 8
    .line 9
    const-class v2, Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 10
    .line 11
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;->d:Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;

    .line 15
    .line 16
    iget-object v1, v1, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 17
    .line 18
    iget-object v1, v1, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;->d:Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public ctrlerror(I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;->d:Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->a(Lcom/auraudio/music/Activity/DeviceInfoActivity$a;)LP6/A;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;->d:Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;

    .line 13
    .line 14
    iget-object p1, p1, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 15
    .line 16
    iget-object p1, p1, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getmHibyUserBaseInfo()Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getAudioDeviceList()Ljava/util/Set;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;->c:Ljava/lang/String;

    .line 31
    .line 32
    invoke-interface {p1, v0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public ctrlsuccess()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;->a:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;->b:Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoEarphone;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;->d:Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->c(Lcom/auraudio/music/Activity/DeviceInfoActivity$a;)Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;->d:Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->a(Lcom/auraudio/music/Activity/DeviceInfoActivity$a;)LP6/A;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 28
    .line 29
    .line 30
    return-void
.end method
