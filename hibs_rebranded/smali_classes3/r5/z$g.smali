.class public Lr5/z$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr5/z;->f0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/E<",
        "Ljava/util/List<",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:[B

.field public final synthetic b:Lr5/z;


# direct methods
.method public constructor <init>(Lr5/z;[B)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lr5/z$g;->b:Lr5/z;

    .line 2
    .line 3
    iput-object p2, p0, Lr5/z$g;->a:[B

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr5/z$g;->b:Lr5/z;

    .line 2
    .line 3
    iget-object v0, v0, Lr5/z;->y:Ljava/net/DatagramSocket;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->isClosed()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lr5/z$g;->b:Lr5/z;

    .line 15
    .line 16
    new-instance v2, Ljava/net/DatagramSocket;

    .line 17
    .line 18
    const/16 v3, 0x112f

    .line 19
    .line 20
    invoke-direct {v2, v3}, Ljava/net/DatagramSocket;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iput-object v2, v0, Lr5/z;->y:Ljava/net/DatagramSocket;

    .line 24
    .line 25
    iget-object v0, p0, Lr5/z$g;->b:Lr5/z;

    .line 26
    .line 27
    iget-object v0, v0, Lr5/z;->y:Ljava/net/DatagramSocket;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/net/DatagramSocket;->setSoTimeout(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lr5/z$g;->b:Lr5/z;

    .line 33
    .line 34
    iget-object v0, v0, Lr5/z;->y:Ljava/net/DatagramSocket;

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    invoke-virtual {v0, v2}, Ljava/net/DatagramSocket;->setReuseAddress(Z)V

    .line 38
    .line 39
    .line 40
    :cond_1
    new-instance v0, Ljava/net/DatagramPacket;

    .line 41
    .line 42
    iget-object v2, p0, Lr5/z$g;->a:[B

    .line 43
    .line 44
    array-length v3, v2

    .line 45
    invoke-direct {v0, v2, v3}, Ljava/net/DatagramPacket;-><init>([BI)V

    .line 46
    .line 47
    .line 48
    :cond_2
    iget-object v2, p0, Lr5/z$g;->b:Lr5/z;

    .line 49
    .line 50
    iget-object v2, v2, Lr5/z;->y:Ljava/net/DatagramSocket;

    .line 51
    .line 52
    invoke-virtual {v2, v0}, Ljava/net/DatagramSocket;->receive(Ljava/net/DatagramPacket;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/net/DatagramPacket;->getLength()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    invoke-virtual {v0}, Ljava/net/DatagramPacket;->getAddress()Ljava/net/InetAddress;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v3}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    new-instance v4, Ljava/lang/String;

    .line 68
    .line 69
    iget-object v5, p0, Lr5/z$g;->a:[B

    .line 70
    .line 71
    const-string v6, "UTF-8"

    .line 72
    .line 73
    invoke-static {v6}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-direct {v4, v5, v1, v2, v6}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 78
    .line 79
    .line 80
    new-instance v2, Lorg/json/JSONObject;

    .line 81
    .line 82
    invoke-direct {v2, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const-string v4, "deviceName"

    .line 86
    .line 87
    invoke-static {v2, v4}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    const-string v5, "version"

    .line 92
    .line 93
    invoke-static {v2, v5}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    new-instance v2, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string v4, ":"

    .line 105
    .line 106
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    iget-object v3, p0, Lr5/z$g;->b:Lr5/z;

    .line 117
    .line 118
    invoke-static {v3}, Lr5/z;->l(Lr5/z;)Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-interface {v3, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-nez v3, :cond_3

    .line 127
    .line 128
    iget-object v3, p0, Lr5/z$g;->b:Lr5/z;

    .line 129
    .line 130
    invoke-static {v3}, Lr5/z;->l(Lr5/z;)Ljava/util/List;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    iget-object v2, p0, Lr5/z$g;->b:Lr5/z;

    .line 138
    .line 139
    invoke-static {v2}, Lr5/z;->l(Lr5/z;)Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-interface {p1, v2}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    :cond_3
    iget-object v2, p0, Lr5/z$g;->b:Lr5/z;

    .line 147
    .line 148
    invoke-static {v2}, Lr5/z;->p(Lr5/z;)Loa/c;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    if-eqz v2, :cond_4

    .line 153
    .line 154
    iget-object v2, p0, Lr5/z$g;->b:Lr5/z;

    .line 155
    .line 156
    invoke-static {v2}, Lr5/z;->p(Lr5/z;)Loa/c;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-interface {v2}, Loa/c;->isDisposed()Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-eqz v2, :cond_2

    .line 165
    .line 166
    :cond_4
    return-void
.end method
