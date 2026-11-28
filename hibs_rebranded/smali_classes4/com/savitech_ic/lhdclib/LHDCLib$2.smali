.class Lcom/savitech_ic/lhdclib/LHDCLib$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/savitech_ic/lhdclib/LHDCLib;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/savitech_ic/lhdclib/LHDCLib;


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCLib;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$2;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$2;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    check-cast p2, Lcom/savitech_ic/lhdclib/LHDCService$LocalBinder;

    .line 4
    .line 5
    invoke-virtual {p2}, Lcom/savitech_ic/lhdclib/LHDCService$LocalBinder;->getService()Lcom/savitech_ic/lhdclib/LHDCService;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p1, p2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2002(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCService;)Lcom/savitech_ic/lhdclib/LHDCService;

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2102(Z)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$2;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2002(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCService;)Lcom/savitech_ic/lhdclib/LHDCService;

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2102(Z)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
