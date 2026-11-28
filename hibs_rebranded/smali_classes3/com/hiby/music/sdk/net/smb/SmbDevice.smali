.class public Lcom/hiby/music/sdk/net/smb/SmbDevice;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final DOMAIN:Ljava/lang/String; = "domain"

.field private static final ID:Ljava/lang/String; = "id"

.field private static final IP_ADDRESS:Ljava/lang/String; = "ip_address"

.field private static final IP_NAME:Ljava/lang/String; = "ip_name"

.field private static final IS_AUTO_LOGIN:Ljava/lang/String; = "is_auto_login"

.field private static final PATH:Ljava/lang/String; = "path"

.field private static final PORT:Ljava/lang/String; = "port"

.field private static final USR_ACCOUNT:Ljava/lang/String; = "usr_account"

.field private static final USR_PASSWORD:Ljava/lang/String; = "usr_password"


# instance fields
.field public id:J

.field public isSave:Z

.field public mAutoLogin:Z

.field public mDomain:Ljava/lang/String;

.field public mIpAddress:Ljava/lang/String;

.field public mIpName:Ljava/lang/String;

.field public mPath:Ljava/lang/String;

.field public mUsrAccount:Ljava/lang/String;

.field public mUsrPassword:Ljava/lang/String;

.field public port:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->isSave:Z

    .line 3
    const-string v1, ""

    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 4
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 5
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 6
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 7
    iput-boolean v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mAutoLogin:Z

    .line 8
    iput-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    const-wide/16 v0, 0x0

    .line 9
    iput-wide v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->id:J

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;J)V
    .locals 1

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->isSave:Z

    .line 12
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 13
    iput-object p2, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 14
    iput-object p3, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 15
    iput-object p4, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 16
    iput-boolean p5, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mAutoLogin:Z

    .line 17
    iput-object p6, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    const/4 p1, 0x0

    .line 18
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 19
    iput-object p7, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->port:Ljava/lang/String;

    .line 20
    iput-wide p8, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->id:J

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 1

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->isSave:Z

    .line 23
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 24
    iput-object p2, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 25
    iput-object p3, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 26
    iput-object p4, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 27
    iput-boolean p5, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mAutoLogin:Z

    .line 28
    iput-object p6, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 29
    iput-object p7, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 30
    iput-object p8, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->port:Ljava/lang/String;

    .line 31
    iput-wide p9, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->id:J

    return-void
.end method

.method public static toSmbDevice(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/SmbDevice;
    .locals 5

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    const-string v1, "port"

    .line 4
    .line 5
    const-string v2, "path"

    .line 6
    .line 7
    new-instance v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 8
    .line 9
    invoke-direct {v3}, Lcom/hiby/music/sdk/net/smb/SmbDevice;-><init>()V

    .line 10
    .line 11
    .line 12
    :try_start_0
    new-instance v4, Lorg/json/JSONObject;

    .line 13
    .line 14
    invoke-direct {v4, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string p0, "ip_name"

    .line 18
    .line 19
    invoke-virtual {v4, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iput-object p0, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 24
    .line 25
    const-string p0, "ip_address"

    .line 26
    .line 27
    invoke-virtual {v4, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    iput-object p0, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 32
    .line 33
    const-string p0, "usr_account"

    .line 34
    .line 35
    invoke-virtual {v4, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    iput-object p0, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 40
    .line 41
    const-string p0, "usr_password"

    .line 42
    .line 43
    invoke-virtual {v4, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    iput-object p0, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 48
    .line 49
    const-string p0, "is_auto_login"

    .line 50
    .line 51
    invoke-virtual {v4, p0}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    iput-boolean p0, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mAutoLogin:Z

    .line 56
    .line 57
    const-string p0, "domain"

    .line 58
    .line 59
    invoke-virtual {v4, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    iput-object p0, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v4, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-eqz p0, :cond_0

    .line 70
    .line 71
    invoke-virtual {v4, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    iput-object p0, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :catch_0
    move-exception p0

    .line 79
    goto :goto_1

    .line 80
    :cond_0
    :goto_0
    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    if-eqz p0, :cond_1

    .line 85
    .line 86
    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    iput-object p0, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->port:Ljava/lang/String;

    .line 91
    .line 92
    :cond_1
    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    if-eqz p0, :cond_2

    .line 97
    .line 98
    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 99
    .line 100
    .line 101
    move-result-wide v0

    .line 102
    iput-wide v0, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->id:J

    .line 103
    .line 104
    :cond_2
    const/4 p0, 0x1

    .line 105
    iput-boolean p0, v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;->isSave:Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 109
    .line 110
    .line 111
    :goto_2
    return-object v3
.end method


# virtual methods
.method public copy(Lcom/hiby/music/sdk/net/smb/SmbDevice;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mAutoLogin:Z

    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mAutoLogin:Z

    .line 20
    .line 21
    iget-object v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->port:Ljava/lang/String;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->port:Ljava/lang/String;

    .line 32
    .line 33
    iget-wide v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->id:J

    .line 34
    .line 35
    iput-wide v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->id:J

    .line 36
    .line 37
    return-void
.end method

.method public equals(Lcom/hiby/music/sdk/net/smb/SmbDevice;Z)Z
    .locals 3

    .line 1
    iget-object v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    if-eqz p2, :cond_0

    return v0

    .line 2
    :cond_0
    iget-object p2, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    iget-object p1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    iget-object p2, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    if-eqz p1, :cond_2

    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    if-eq v0, v1, :cond_1

    goto :goto_0

    .line 4
    :cond_1
    check-cast p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 5
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    iget-object p1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v0, v1, v2

    .line 8
    .line 9
    invoke-static {v1}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public isAnonymous()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    :goto_1
    return v0
.end method

.method public isShowDialog()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->isSave:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mAutoLogin:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string v1, ""

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v0, 0x0

    .line 34
    :goto_0
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    const-string v1, "ip_name"

    .line 7
    .line 8
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    const-string v1, "ip_address"

    .line 14
    .line 15
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 18
    .line 19
    .line 20
    const-string v1, "usr_account"

    .line 21
    .line 22
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 25
    .line 26
    .line 27
    const-string v1, "usr_password"

    .line 28
    .line 29
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 32
    .line 33
    .line 34
    const-string v1, "is_auto_login"

    .line 35
    .line 36
    iget-boolean v2, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mAutoLogin:Z

    .line 37
    .line 38
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 39
    .line 40
    .line 41
    const-string v1, "domain"

    .line 42
    .line 43
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 46
    .line 47
    .line 48
    const-string v1, "path"

    .line 49
    .line 50
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 53
    .line 54
    .line 55
    const-string v1, "port"

    .line 56
    .line 57
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->port:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 60
    .line 61
    .line 62
    const-string v1, "id"

    .line 63
    .line 64
    iget-wide v2, p0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->id:J

    .line 65
    .line 66
    invoke-virtual {v0, v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catch_0
    move-exception v1

    .line 71
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 72
    .line 73
    .line 74
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    return-object v0
.end method
