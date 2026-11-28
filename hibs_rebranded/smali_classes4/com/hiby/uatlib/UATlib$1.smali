.class Lcom/hiby/uatlib/UATlib$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/uatlib/UATlib;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/uatlib/UATlib;


# direct methods
.method public constructor <init>(Lcom/hiby/uatlib/UATlib;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/uatlib/UATlib$1;->this$0:Lcom/hiby/uatlib/UATlib;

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
    check-cast p2, Lcom/hiby/uatlib/UATlibService$LocalBinder;

    .line 2
    .line 3
    invoke-virtual {p2}, Lcom/hiby/uatlib/UATlibService$LocalBinder;->getService()Lcom/hiby/uatlib/UATlibService;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Lcom/hiby/uatlib/UATlib;->access$002(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlibService;

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    invoke-static {p1}, Lcom/hiby/uatlib/UATlib;->access$102(Z)Z

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string p2, "onServiceConnected"

    .line 19
    .line 20
    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-static {p1}, Lcom/hiby/uatlib/UATlib;->access$002(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlibService;

    .line 3
    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-static {p1}, Lcom/hiby/uatlib/UATlib;->access$102(Z)Z

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, "onServiceDisconnected"

    .line 14
    .line 15
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    return-void
.end method
