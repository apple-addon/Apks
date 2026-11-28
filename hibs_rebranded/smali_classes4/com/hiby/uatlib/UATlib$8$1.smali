.class Lcom/hiby/uatlib/UATlib$8$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/uatlib/UATlib$8;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/uatlib/UATlib$8;


# direct methods
.method public constructor <init>(Lcom/hiby/uatlib/UATlib$8;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/uatlib/UATlib$8$1;->this$0:Lcom/hiby/uatlib/UATlib$8;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Timeout stop self"

    .line 6
    .line 7
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$1200()Lcom/hiby/uatlib/UATlib;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/hiby/uatlib/UATlib;->stopStream()V

    .line 15
    .line 16
    .line 17
    new-instance v0, Landroid/os/Bundle;

    .line 18
    .line 19
    const-class v1, Lcom/hiby/uatlib/UATlibDevice;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(Ljava/lang/ClassLoader;)V

    .line 26
    .line 27
    .line 28
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->BTDevice:Lcom/hiby/uatlib/UATlib$Keys;

    .line 29
    .line 30
    iget-object v1, v1, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$500()Lcom/hiby/uatlib/UATlibDevice;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->getInstance()Lcom/hiby/uatlib/UATlib;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    sget-object v2, Lcom/hiby/uatlib/UATlib$Events;->RequestDataTimeout:Lcom/hiby/uatlib/UATlib$Events;

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-static {v1, v2, v0, v3}, Lcom/hiby/uatlib/UATlib;->access$600(Lcom/hiby/uatlib/UATlib;Lcom/hiby/uatlib/UATlib$Events;Landroid/os/Bundle;Z)V

    .line 47
    .line 48
    .line 49
    return-void
.end method
