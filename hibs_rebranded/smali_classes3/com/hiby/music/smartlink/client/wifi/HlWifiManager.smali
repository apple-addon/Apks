.class public Lcom/hiby/music/smartlink/client/wifi/HlWifiManager;
.super Lcom/hiby/music/smartlink/client/HlClientManager;
.source "SourceFile"


# static fields
.field protected static final Port:I = 0xfa1

.field public static final TAG:Ljava/lang/String; = "HlWifiManager"

.field protected static final TimeOut:I = 0x9c4


# instance fields
.field private mTask:Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/hiby/music/smartlink/client/HlClientManager;-><init>(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;I)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/source/Address;->getAddress()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const-string v0, ":"

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, -0x1

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    add-int/lit8 v1, v0, 0x1

    .line 19
    .line 20
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-virtual {p2, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-virtual {p2, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/16 v1, 0xfa1

    .line 39
    .line 40
    :goto_0
    new-instance v0, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;

    .line 41
    .line 42
    const/16 v2, 0x9c4

    .line 43
    .line 44
    invoke-direct {v0, p1, p2, v1, v2}, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;-><init>(Landroid/content/Context;Ljava/lang/String;II)V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiManager;->mTask:Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public close(I)I
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiManager;->mTask:Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->close()Z

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return p1
.end method

.method public open(Ljava/lang/String;I)I
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/hiby/music/smartlink/client/HlClientManager;->open(Ljava/lang/String;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiManager;->mTask:Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->connect()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, -0x1

    .line 15
    return p1
.end method

.method public read(I[BI)I
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiManager;->mTask:Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3}, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->read([BI)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public write(I[BI)I
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HlWifiManager;->mTask:Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Ljava/lang/Exception;

    .line 6
    .line 7
    const-string p2, "mTask is null"

    .line 8
    .line 9
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 13
    .line 14
    .line 15
    const/4 p1, -0x1

    .line 16
    return p1

    .line 17
    :cond_0
    invoke-virtual {p1, p2, p3}, Lcom/hiby/music/smartlink/client/wifi/HlWifiTask;->write([BI)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method
