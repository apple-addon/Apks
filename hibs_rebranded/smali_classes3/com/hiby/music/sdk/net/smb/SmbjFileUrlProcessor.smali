.class public Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final DEFAULT_SMB_PORT:I = 0x1bd

.field public static final SMB_START:Ljava/lang/String; = "smb://"


# instance fields
.field public mDiskShareName:Ljava/lang/String;

.field public mDomain:Ljava/lang/String;

.field public mFileName:Ljava/lang/String;

.field public mFileUrl:Ljava/lang/String;

.field public mIpAddress:Ljava/lang/String;

.field private mPassword:Ljava/lang/String;

.field private mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

.field private mUserName:Ljava/lang/String;

.field public pluginType:Ljava/lang/String;

.field public port:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mIpAddress:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDiskShareName:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileName:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDomain:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mUserName:Ljava/lang/String;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mPassword:Ljava/lang/String;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->pluginType:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileUrl:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p2, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 23
    .line 24
    if-eqz p2, :cond_1

    .line 25
    .line 26
    iget-object p1, p2, Lcom/hiby/music/sdk/net/smb/SmbDevice;->port:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {p1}, Lorg/apache/http/util/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    const-string p1, "445"

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p1, p2, Lcom/hiby/music/sdk/net/smb/SmbDevice;->port:Ljava/lang/String;

    .line 38
    .line 39
    :goto_0
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->port:Ljava/lang/String;

    .line 40
    .line 41
    :cond_1
    invoke-direct {p0}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->processUrl()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public static getIpFromHostname(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->isRightIP(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    :try_start_0
    invoke-static {}, Lfb/e;->p()Lfb/e;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lfb/b;->g()Ldb/r;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0, p0}, Ldb/r;->k(Ljava/lang/String;)Ldb/b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ldb/b;->e()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    return-object p0

    .line 25
    :catch_0
    move-exception v0

    .line 26
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public static getRootPath(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "smb://"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v1}, Lorg/apache/http/util/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    new-instance v1, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v0, "/"

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :cond_0
    return-object v0

    .line 53
    :cond_1
    const-string p0, ""

    .line 54
    .line 55
    return-object p0
.end method

.method public static isRightIP(Ljava/lang/String;)Z
    .locals 6

    .line 1
    const-string v0, "\\."

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    array-length v0, p0

    .line 8
    const/4 v1, 0x4

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    return v2

    .line 13
    :cond_0
    :try_start_0
    aget-object v0, p0, v2

    .line 14
    .line 15
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    aget-object v3, p0, v1

    .line 21
    .line 22
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    const/4 v4, 0x2

    .line 27
    aget-object v4, p0, v4

    .line 28
    .line 29
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    const/4 v5, 0x3

    .line 34
    aget-object p0, p0, v5

    .line 35
    .line 36
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    if-ltz v0, :cond_1

    .line 41
    .line 42
    const/16 v5, 0xff

    .line 43
    .line 44
    if-gt v0, v5, :cond_1

    .line 45
    .line 46
    if-ltz v3, :cond_1

    .line 47
    .line 48
    if-gt v3, v5, :cond_1

    .line 49
    .line 50
    if-ltz v4, :cond_1

    .line 51
    .line 52
    if-gt v4, v5, :cond_1

    .line 53
    .line 54
    if-ltz p0, :cond_1

    .line 55
    .line 56
    if-gt p0, v5, :cond_1

    .line 57
    .line 58
    const/4 v2, 0x1

    .line 59
    :catch_0
    :cond_1
    return v2
.end method

.method private processUrl()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileUrl:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "Domain"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDomain:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileUrl:Ljava/lang/String;

    .line 12
    .line 13
    const-string v2, "UserName"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mUserName:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileUrl:Ljava/lang/String;

    .line 22
    .line 23
    const-string v2, "Password"

    .line 24
    .line 25
    invoke-static {v1, v2}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mPassword:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileUrl:Ljava/lang/String;

    .line 32
    .line 33
    const-string v2, "PluginType"

    .line 34
    .line 35
    invoke-static {v1, v2}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->pluginType:Ljava/lang/String;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileUrl:Ljava/lang/String;

    .line 42
    .line 43
    const-string v2, "Port"

    .line 44
    .line 45
    invoke-static {v1, v2}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v1}, Lorg/apache/http/util/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_0

    .line 54
    .line 55
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->port:Ljava/lang/String;

    .line 56
    .line 57
    :cond_0
    invoke-static {v0}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getRealSmbPath(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v1, "smb://"

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_1

    .line 68
    .line 69
    const/4 v1, 0x6

    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    :cond_1
    const-string v1, "/"

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    const/4 v3, 0x1

    .line 81
    if-eqz v2, :cond_2

    .line 82
    .line 83
    invoke-virtual {v0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    :cond_2
    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    const/4 v4, -0x1

    .line 92
    const/4 v5, 0x0

    .line 93
    if-ne v2, v4, :cond_3

    .line 94
    .line 95
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mIpAddress:Ljava/lang/String;

    .line 96
    .line 97
    const/4 v2, 0x0

    .line 98
    goto :goto_0

    .line 99
    :cond_3
    invoke-virtual {v0, v5, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    iput-object v6, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mIpAddress:Ljava/lang/String;

    .line 104
    .line 105
    add-int/2addr v2, v3

    .line 106
    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const/4 v2, 0x1

    .line 111
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eq v1, v4, :cond_4

    .line 116
    .line 117
    invoke-virtual {v0, v5, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    iput-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDiskShareName:Ljava/lang/String;

    .line 122
    .line 123
    add-int/2addr v1, v3

    .line 124
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileName:Ljava/lang/String;

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_4
    if-eqz v2, :cond_5

    .line 132
    .line 133
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDiskShareName:Ljava/lang/String;

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_5
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDiskShareName:Ljava/lang/String;

    .line 137
    .line 138
    invoke-static {v0}, Lorg/apache/http/util/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_6

    .line 143
    .line 144
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 145
    .line 146
    if-eqz v0, :cond_6

    .line 147
    .line 148
    iget-object v0, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 149
    .line 150
    invoke-static {v0}, Lorg/apache/http/util/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-nez v0, :cond_6

    .line 155
    .line 156
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 157
    .line 158
    iget-object v0, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 159
    .line 160
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDiskShareName:Ljava/lang/String;

    .line 161
    .line 162
    :cond_6
    :goto_1
    return-void
.end method


# virtual methods
.method public getParentPath()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileUrl:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getRealSmbPath(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "[common]"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const/16 v1, 0x8

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v1, v0

    .line 23
    :goto_0
    const-string v2, "smb://"

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    const/4 v2, 0x6

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    :cond_1
    const-string v1, "/"

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/4 v2, -0x1

    .line 42
    if-eq v1, v2, :cond_2

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :cond_2
    return-object v0
.end method

.method public getPassword()Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mPassword:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "utf-8"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object v0

    .line 10
    :catch_0
    move-exception v0

    .line 11
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mPassword:Ljava/lang/String;

    .line 15
    .line 16
    return-object v0
.end method

.method public getPort()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->port:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/http/util/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1bd

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->port:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    return v0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 21
    .line 22
    .line 23
    return v1
.end method

.method public getUserName()Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mUserName:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "utf-8"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object v0

    .line 10
    :catch_0
    move-exception v0

    .line 11
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mUserName:Ljava/lang/String;

    .line 15
    .line 16
    return-object v0
.end method

.method public isRootPath()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileUrl:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getRealSmbPath(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getRootPath(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public printInfo()V
    .locals 4

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "#########################################"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v2, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v3, "# fileUrl  = "

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v3, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileUrl:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v2, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v3, "# ip       = "

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object v3, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mIpAddress:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    new-instance v2, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v3, "# disShare = "

    .line 58
    .line 59
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v3, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDiskShareName:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance v2, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v3, "# fileName = "

    .line 80
    .line 81
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    iget-object v3, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileName:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SmbjFileUrlProcesser{mFileUrl=\'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileUrl:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x27

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v2, ", mSmbDevice="

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v2, ", mIpAddress=\'"

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mIpAddress:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v2, ", mDiskShareName=\'"

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDiskShareName:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v2, ", mFileName=\'"

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mFileName:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v2, ", mDomain=\'"

    .line 71
    .line 72
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mDomain:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v2, ", mUserName=\'"

    .line 84
    .line 85
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mUserName:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v2, ", mPassword=\'"

    .line 97
    .line 98
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->mPassword:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string v2, ", port=\'"

    .line 110
    .line 111
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->port:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const/16 v1, 0x7d

    .line 123
    .line 124
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    return-object v0
.end method
