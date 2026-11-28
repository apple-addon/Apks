.class public Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;,
        Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$ISmb;,
        Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$InstanceHolder;,
        Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;,
        Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;,
        Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;
    }
.end annotation


# static fields
.field public static final DEFAULT_SMB_PORT:Ljava/lang/String; = "445"

.field public static final SMB_START:Ljava/lang/String; = "smb://"

.field public static final TYPE_SMB_PLUGIN_JCIFS:Ljava/lang/String; = "type_smb_plugin_jcifs"

.field public static final TYPE_SMB_PLUGIN_JCIFS_NG:Ljava/lang/String; = "type_smb_plugin_jcifs_ng"


# instance fields
.field private smbImpls:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;",
            "Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$ISmb;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->smbImpls:Ljava/util/Map;

    .line 4
    sget-object v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;->V1:Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;

    new-instance v1, Lcom/hiby/music/sdk/net/smb/impl/JcifsNgImpl;

    invoke-direct {v1}, Lcom/hiby/music/sdk/net/smb/impl/JcifsNgImpl;-><init>()V

    invoke-virtual {p0, v0, v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->registerSmbImpl(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$ISmb;)V

    .line 5
    sget-object v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;->V2:Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;

    new-instance v1, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;

    invoke-direct {v1}, Lcom/hiby/music/sdk/net/smb/impl/DefaultSmbImpl;-><init>()V

    invoke-virtual {p0, v0, v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->registerSmbImpl(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$ISmb;)V

    .line 6
    sget-object v1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;->V3:Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;

    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->smbImpls:Ljava/util/Map;

    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$ISmb;

    invoke-virtual {p0, v1, v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->registerSmbImpl(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$ISmb;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;-><init>()V

    return-void
.end method

.method public static getInstance()Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$InstanceHolder;->access$100()Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private getProtocolVersion(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;
    .locals 1

    .line 1
    const-string v0, "type_smb_plugin_jcifs_ng"

    .line 2
    .line 3
    iget-object p1, p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->pluginType:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    sget-object p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;->V1:Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object p1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;->V3:Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;

    .line 15
    .line 16
    return-object p1
.end method

.method public static processUrl(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;
    .locals 12

    .line 1
    const-string v0, "Domain"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v6

    .line 7
    const-string v0, "UserName"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    const-string v0, "Password"

    .line 14
    .line 15
    invoke-static {p0, v0}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-string v0, "PluginType"

    .line 20
    .line 21
    invoke-static {p0, v0}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v9

    .line 25
    const-string v0, "Port"

    .line 26
    .line 27
    invoke-static {p0, v0}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lorg/apache/http/util/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    const-string v0, "445"

    .line 38
    .line 39
    :cond_0
    move-object v3, v0

    .line 40
    invoke-static {p0}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getRealSmbPath(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "smb://"

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    const/4 v1, 0x6

    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    :cond_1
    const-string v1, "/"

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    const/4 v7, 0x1

    .line 64
    if-eqz v2, :cond_2

    .line 65
    .line 66
    invoke-virtual {v0, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    :cond_2
    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    const/4 v8, -0x1

    .line 75
    const/4 v10, 0x0

    .line 76
    if-ne v2, v8, :cond_3

    .line 77
    .line 78
    move-object v2, v0

    .line 79
    const/4 v11, 0x0

    .line 80
    goto :goto_0

    .line 81
    :cond_3
    invoke-virtual {v0, v10, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v11

    .line 85
    add-int/2addr v2, v7

    .line 86
    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    move-object v2, v11

    .line 91
    const/4 v11, 0x1

    .line 92
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eq v1, v8, :cond_4

    .line 97
    .line 98
    invoke-virtual {v0, v10, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    add-int/2addr v1, v7

    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    move-object v7, v8

    .line 108
    move-object v8, v0

    .line 109
    goto :goto_1

    .line 110
    :cond_4
    const-string v1, ""

    .line 111
    .line 112
    if-eqz v11, :cond_5

    .line 113
    .line 114
    move-object v7, v0

    .line 115
    move-object v8, v1

    .line 116
    goto :goto_1

    .line 117
    :cond_5
    move-object v7, v1

    .line 118
    move-object v8, v7

    .line 119
    :goto_1
    new-instance v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;

    .line 120
    .line 121
    move-object v1, v0

    .line 122
    move-object v10, p0

    .line 123
    invoke-direct/range {v1 .. v10}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    return-object v0
.end method


# virtual methods
.method public open(Ljava/lang/String;Ljava/lang/String;I)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->open(Ljava/lang/String;Ljava/lang/String;IZ)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;

    move-result-object p1

    return-object p1
.end method

.method public open(Ljava/lang/String;Ljava/lang/String;IZ)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;
    .locals 3

    const/4 v0, 0x0

    if-gez p3, :cond_0

    return-object v0

    .line 2
    :cond_0
    invoke-static {p1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->processUrl(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;

    move-result-object v1

    .line 3
    iget-object v2, v1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->serverUserName:Ljava/lang/String;

    if-eqz v2, :cond_2

    iget-object v2, v1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;->serverPassword:Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_0

    .line 4
    :cond_1
    invoke-direct {p0, v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->getProtocolVersion(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;

    move-result-object v0

    .line 5
    :try_start_0
    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->smbImpls:Ljava/util/Map;

    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$ISmb;

    invoke-interface {v0, v1, p3}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$ISmb;->open(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;I)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception v0

    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "err:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 7
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->release()V

    add-int/lit8 p3, p3, -0x1

    .line 8
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->open(Ljava/lang/String;Ljava/lang/String;IZ)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;

    move-result-object p1

    return-object p1

    :cond_2
    :goto_0
    return-object v0
.end method

.method public registerSmbImpl(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbProtocolVersion;Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$ISmb;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->smbImpls:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public release()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->smbImpls:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$ISmb;

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-interface {v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$ISmb;->release()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method
