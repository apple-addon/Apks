.class Lcom/hiby/uatlib/UATlib$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/uatlib/UATlib;->closeSession()V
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
    iput-object p1, p0, Lcom/hiby/uatlib/UATlib$3;->this$0:Lcom/hiby/uatlib/UATlib;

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
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->SessionOpened:Lcom/hiby/uatlib/UATlib$UATlibStatus;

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
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->StreamStarted:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 14
    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->StreamStop:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 22
    .line 23
    if-ne v0, v1, :cond_4

    .line 24
    .line 25
    :cond_0
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "CloseSession"

    .line 30
    .line 31
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "stopStream : Request stop stream"

    .line 39
    .line 40
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->StreamStarted:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    if-ne v0, v1, :cond_2

    .line 51
    .line 52
    const-wide/16 v0, 0x0

    .line 53
    .line 54
    invoke-static {v0, v1}, Lcom/hiby/uatlib/UATlib;->access$702(J)J

    .line 55
    .line 56
    .line 57
    invoke-static {v2}, Lcom/hiby/uatlib/UATlib;->access$802(Z)Z

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$400()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-virtual {v0, v1}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_get_independent_data(I)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_1

    .line 73
    .line 74
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 75
    .line 76
    .line 77
    invoke-static {v2}, Lcom/hiby/uatlib/UATlibJNI;->UATlibIOFlushData(Z)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 82
    .line 83
    .line 84
    const/4 v0, 0x1

    .line 85
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibJNI;->UATlibIOFlushData(Z)V

    .line 86
    .line 87
    .line 88
    :goto_0
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$400()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    invoke-virtual {v0, v1}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_stop_stream(I)I

    .line 97
    .line 98
    .line 99
    :cond_2
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$400()I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    invoke-virtual {v0, v1}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_close_session(I)I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    sget v1, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_NONE:I

    .line 112
    .line 113
    if-ne v0, v1, :cond_3

    .line 114
    .line 115
    sget-object v0, Lcom/hiby/uatlib/UATlib$UATlibStatus;->SessionClosed:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 116
    .line 117
    invoke-static {v0}, Lcom/hiby/uatlib/UATlib;->access$302(Lcom/hiby/uatlib/UATlib$UATlibStatus;)Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 118
    .line 119
    .line 120
    new-instance v0, Landroid/os/Bundle;

    .line 121
    .line 122
    const-class v1, Lcom/hiby/uatlib/UATlibDevice;

    .line 123
    .line 124
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(Ljava/lang/ClassLoader;)V

    .line 129
    .line 130
    .line 131
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->BTDevice:Lcom/hiby/uatlib/UATlib$Keys;

    .line 132
    .line 133
    iget-object v1, v1, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 134
    .line 135
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$500()Lcom/hiby/uatlib/UATlibDevice;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-virtual {v0, v1, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 140
    .line 141
    .line 142
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->StreamState:Lcom/hiby/uatlib/UATlib$Keys;

    .line 143
    .line 144
    iget-object v1, v1, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 145
    .line 146
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-virtual {v0, v1, v3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 151
    .line 152
    .line 153
    iget-object v1, p0, Lcom/hiby/uatlib/UATlib$3;->this$0:Lcom/hiby/uatlib/UATlib;

    .line 154
    .line 155
    sget-object v3, Lcom/hiby/uatlib/UATlib$Events;->StatusChanged:Lcom/hiby/uatlib/UATlib$Events;

    .line 156
    .line 157
    invoke-static {v1, v3, v0, v2}, Lcom/hiby/uatlib/UATlib;->access$600(Lcom/hiby/uatlib/UATlib;Lcom/hiby/uatlib/UATlib$Events;Landroid/os/Bundle;Z)V

    .line 158
    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_3
    sget v0, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_TIMEOUT:I

    .line 162
    .line 163
    :cond_4
    :goto_1
    return-void
.end method
