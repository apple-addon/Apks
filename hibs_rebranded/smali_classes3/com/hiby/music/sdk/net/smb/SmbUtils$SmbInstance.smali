.class Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/net/smb/SmbUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SmbInstance"
.end annotation


# instance fields
.field ended:Z

.field handle:I

.field hasCredentialFileUrl:Ljava/lang/String;

.field stream:Lcom/hiby/music/sdk/net/smb/SmbUtils$ISmbStream;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "### SmbInstance - url="

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sget v0, Lcom/hiby/music/sdk/net/smb/SmbUtils;->H:I

    .line 25
    .line 26
    add-int/lit8 v1, v0, 0x1

    .line 27
    .line 28
    sput v1, Lcom/hiby/music/sdk/net/smb/SmbUtils;->H:I

    .line 29
    .line 30
    iput v0, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->handle:I

    .line 31
    .line 32
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->hasCredentialFileUrl:Ljava/lang/String;

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    iput-boolean p1, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->ended:Z

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public getHandle()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->handle:I

    .line 2
    .line 3
    return v0
.end method

.method public prepare()I
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "### prepare() - "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->hasCredentialFileUrl:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->hasCredentialFileUrl:Ljava/lang/String;

    .line 24
    .line 25
    const-string v1, "PluginType"

    .line 26
    .line 27
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "type_smb_plugin_jcifs_ng"

    .line 32
    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    move-object v0, v1

    .line 36
    :cond_0
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    new-instance v0, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->hasCredentialFileUrl:Ljava/lang/String;

    .line 45
    .line 46
    invoke-direct {v0, v1}, Lcom/hiby/music/sdk/net/smb/JcifsNgStream;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->stream:Lcom/hiby/music/sdk/net/smb/SmbUtils$ISmbStream;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const-string v1, "type_smb_plugin_jcifs"

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_2

    .line 59
    .line 60
    new-instance v0, Lcom/hiby/music/sdk/net/smb/JcifsStream;

    .line 61
    .line 62
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->hasCredentialFileUrl:Ljava/lang/String;

    .line 63
    .line 64
    invoke-direct {v0, v1}, Lcom/hiby/music/sdk/net/smb/JcifsStream;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->stream:Lcom/hiby/music/sdk/net/smb/SmbUtils$ISmbStream;

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    const-string v1, "type_smb_plugin_smbj_rpc"

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    new-instance v0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;

    .line 79
    .line 80
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->hasCredentialFileUrl:Ljava/lang/String;

    .line 81
    .line 82
    invoke-direct {v0, v1}, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->stream:Lcom/hiby/music/sdk/net/smb/SmbUtils$ISmbStream;

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    new-instance v0, Lcom/hiby/music/sdk/net/smb/JcifsStream;

    .line 89
    .line 90
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->hasCredentialFileUrl:Ljava/lang/String;

    .line 91
    .line 92
    invoke-direct {v0, v1}, Lcom/hiby/music/sdk/net/smb/JcifsStream;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->stream:Lcom/hiby/music/sdk/net/smb/SmbUtils$ISmbStream;

    .line 96
    .line 97
    :goto_0
    new-instance v0, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;

    .line 98
    .line 99
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->hasCredentialFileUrl:Ljava/lang/String;

    .line 100
    .line 101
    invoke-direct {v0, v1}, Lcom/hiby/music/sdk/net/smb/SmbjRpcStream;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbUtils$SmbInstance;->stream:Lcom/hiby/music/sdk/net/smb/SmbUtils$ISmbStream;

    .line 105
    .line 106
    :try_start_0
    invoke-interface {v0}, Lcom/hiby/music/sdk/net/smb/SmbUtils$ISmbStream;->prepare()I

    .line 107
    .line 108
    .line 109
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 110
    goto :goto_1

    .line 111
    :catch_0
    move-exception v0

    .line 112
    new-instance v1, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    const-string v2, "smb\u5f02\u5e38 msg->"

    .line 118
    .line 119
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-static {v1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 137
    .line 138
    .line 139
    instance-of v1, v0, Lcom/hierynomus/mssmb2/SMBApiException;

    .line 140
    .line 141
    if-eqz v1, :cond_4

    .line 142
    .line 143
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    const-string v1, "SMBApiException: STATUS_REQUEST_NOT_ACCEPTED"

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 150
    .line 151
    .line 152
    :cond_4
    const/4 v0, 0x0

    .line 153
    :goto_1
    return v0
.end method
