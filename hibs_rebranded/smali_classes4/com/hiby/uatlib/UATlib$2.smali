.class Lcom/hiby/uatlib/UATlib$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/uatlib/UATlib;->openSession(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/uatlib/UATlib;

.field final synthetic val$ps:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/hiby/uatlib/UATlib;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/hiby/uatlib/UATlib$2;->this$0:Lcom/hiby/uatlib/UATlib;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/hiby/uatlib/UATlib$2;->val$ps:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->Connected:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->SessionClosed:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 14
    .line 15
    if-ne v0, v1, :cond_2

    .line 16
    .line 17
    :cond_0
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "openSession request, request the device info"

    .line 22
    .line 23
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/hiby/uatlib/UATlib$2;->val$ps:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_open_session(Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-static {v0}, Lcom/hiby/uatlib/UATlib;->access$402(I)I

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$400()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-lez v0, :cond_1

    .line 44
    .line 45
    sget-object v0, Lcom/hiby/uatlib/UATlib$UATlibStatus;->SessionOpened:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/hiby/uatlib/UATlib;->access$302(Lcom/hiby/uatlib/UATlib$UATlibStatus;)Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 48
    .line 49
    .line 50
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const-string v1, "currentStatus is UATlibStatus.SessionOpened"

    .line 55
    .line 56
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    new-instance v0, Landroid/os/Bundle;

    .line 60
    .line 61
    const-class v1, Lcom/hiby/uatlib/UATlibDevice;

    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(Ljava/lang/ClassLoader;)V

    .line 68
    .line 69
    .line 70
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->BTDevice:Lcom/hiby/uatlib/UATlib$Keys;

    .line 71
    .line 72
    iget-object v1, v1, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$500()Lcom/hiby/uatlib/UATlibDevice;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 79
    .line 80
    .line 81
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->StreamState:Lcom/hiby/uatlib/UATlib$Keys;

    .line 82
    .line 83
    iget-object v1, v1, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 90
    .line 91
    .line 92
    iget-object v1, p0, Lcom/hiby/uatlib/UATlib$2;->this$0:Lcom/hiby/uatlib/UATlib;

    .line 93
    .line 94
    sget-object v2, Lcom/hiby/uatlib/UATlib$Events;->StatusChanged:Lcom/hiby/uatlib/UATlib$Events;

    .line 95
    .line 96
    const/4 v3, 0x0

    .line 97
    invoke-static {v1, v2, v0, v3}, Lcom/hiby/uatlib/UATlib;->access$600(Lcom/hiby/uatlib/UATlib;Lcom/hiby/uatlib/UATlib$Events;Landroid/os/Bundle;Z)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_1
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$400()I

    .line 102
    .line 103
    .line 104
    sget v0, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_TIMEOUT:I

    .line 105
    .line 106
    :cond_2
    :goto_0
    return-void
.end method
