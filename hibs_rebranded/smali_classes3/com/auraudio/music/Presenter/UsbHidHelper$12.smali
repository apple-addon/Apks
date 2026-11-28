.class Lcom/auraudio/music/Presenter/UsbHidHelper$12;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/UsbHidHelper;->getSongInfoSupport()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$12;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/UsbHidHelper$12;Lo5/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper$12;->lambda$onSuccess$0(Lo5/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onSuccess$0(Lo5/a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$12;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$1300(Lcom/auraudio/music/Presenter/UsbHidHelper;Lo5/a;Z)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$12;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->sendCurrentCover()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$12;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "getSongInfoSupport failed"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onSuccess([B)V
    .locals 2

    .line 1
    new-instance v0, Lo5/a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lo5/a;-><init>([B)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$12;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0}, Lo5/a;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$12;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$200(Lcom/auraudio/music/Presenter/UsbHidHelper;)Landroid/os/Handler;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v1, Lcom/auraudio/music/Presenter/C5;

    .line 26
    .line 27
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Presenter/C5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper$12;Lo5/a;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 31
    .line 32
    .line 33
    return-void
.end method
