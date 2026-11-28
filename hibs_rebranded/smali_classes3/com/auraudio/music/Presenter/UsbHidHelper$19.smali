.class Lcom/auraudio/music/Presenter/UsbHidHelper$19;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/UsbHidHelper;->setSongInfoImage(ILjava/lang/String;Lo5/a;)V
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$19;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$19;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "setSongInfoImage startImageTransfer failed"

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$19;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "setSongInfoImage startImageTransfer success"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance v0, Lcom/auraudio/music/Presenter/UsbHidHelper$19$1;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$19$1;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper$19;)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Lcom/auraudio/music/Presenter/UsbHidHelper$19$2;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$19$2;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper$19;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0, v1}, LZ6/n;->p1(LZ6/q;LZ6/q;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
