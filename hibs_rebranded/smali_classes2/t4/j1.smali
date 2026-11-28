.class public Lt4/j1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Id"
    .end annotation
.end field

.field private b:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "UserId"
    .end annotation
.end field

.field private c:Ljava/lang/Long;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MaxStreamingBitrate"
    .end annotation
.end field

.field private d:Ljava/lang/Long;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "StartTimeTicks"
    .end annotation
.end field

.field private e:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "AudioStreamIndex"
    .end annotation
.end field

.field private f:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SubtitleStreamIndex"
    .end annotation
.end field

.field private g:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MaxAudioChannels"
    .end annotation
.end field

.field private h:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MediaSourceId"
    .end annotation
.end field

.field private i:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "LiveStreamId"
    .end annotation
.end field

.field private j:Lt4/G;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DeviceProfile"
    .end annotation
.end field

.field private k:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableDirectPlay"
    .end annotation
.end field

.field private l:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableDirectStream"
    .end annotation
.end field

.field private m:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableTranscoding"
    .end annotation
.end field

.field private n:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "AllowInterlacedVideoStreamCopy"
    .end annotation
.end field

.field private o:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "AllowVideoStreamCopy"
    .end annotation
.end field

.field private p:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "AllowAudioStreamCopy"
    .end annotation
.end field

.field private q:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsPlayback"
    .end annotation
.end field

.field private r:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "AutoOpenLiveStream"
    .end annotation
.end field

.field private s:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DirectPlayProtocols"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/eby/io/swagger/client/model/MediaInfoMediaProtocol;",
            ">;"
        }
    .end annotation
.end field

.field private t:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "CurrentPlaySessionId"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lt4/j1;->a:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lt4/j1;->b:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, Lt4/j1;->c:Ljava/lang/Long;

    .line 10
    .line 11
    iput-object v0, p0, Lt4/j1;->d:Ljava/lang/Long;

    .line 12
    .line 13
    iput-object v0, p0, Lt4/j1;->e:Ljava/lang/Integer;

    .line 14
    .line 15
    iput-object v0, p0, Lt4/j1;->f:Ljava/lang/Integer;

    .line 16
    .line 17
    iput-object v0, p0, Lt4/j1;->g:Ljava/lang/Integer;

    .line 18
    .line 19
    iput-object v0, p0, Lt4/j1;->h:Ljava/lang/String;

    .line 20
    .line 21
    iput-object v0, p0, Lt4/j1;->i:Ljava/lang/String;

    .line 22
    .line 23
    iput-object v0, p0, Lt4/j1;->j:Lt4/G;

    .line 24
    .line 25
    iput-object v0, p0, Lt4/j1;->k:Ljava/lang/Boolean;

    .line 26
    .line 27
    iput-object v0, p0, Lt4/j1;->l:Ljava/lang/Boolean;

    .line 28
    .line 29
    iput-object v0, p0, Lt4/j1;->m:Ljava/lang/Boolean;

    .line 30
    .line 31
    iput-object v0, p0, Lt4/j1;->n:Ljava/lang/Boolean;

    .line 32
    .line 33
    iput-object v0, p0, Lt4/j1;->o:Ljava/lang/Boolean;

    .line 34
    .line 35
    iput-object v0, p0, Lt4/j1;->p:Ljava/lang/Boolean;

    .line 36
    .line 37
    iput-object v0, p0, Lt4/j1;->q:Ljava/lang/Boolean;

    .line 38
    .line 39
    iput-object v0, p0, Lt4/j1;->r:Ljava/lang/Boolean;

    .line 40
    .line 41
    iput-object v0, p0, Lt4/j1;->s:Ljava/util/List;

    .line 42
    .line 43
    iput-object v0, p0, Lt4/j1;->t:Ljava/lang/String;

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public A()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->n:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public B()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->o:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public C()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->r:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public D()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->k:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public E()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->l:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public F()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->m:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public G()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->q:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public H(Ljava/lang/Boolean;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->q:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public I(Ljava/lang/String;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public J(Ljava/lang/Integer;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->g:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public K(Ljava/lang/Long;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->c:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public L(Ljava/lang/String;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public M(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->p:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public N(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->n:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public O(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->o:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public P(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->e:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public Q(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->r:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public R(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->t:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public S(Lt4/G;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->j:Lt4/G;

    .line 2
    .line 3
    return-void
.end method

.method public T(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/eby/io/swagger/client/model/MediaInfoMediaProtocol;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j1;->s:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public U(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->k:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public V(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->l:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public W(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->m:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public X(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public Y(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->q:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public Z(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public a(Lcom/auraudio/eby/io/swagger/client/model/MediaInfoMediaProtocol;)Lt4/j1;
    .locals 1

    .line 1
    iget-object v0, p0, Lt4/j1;->s:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lt4/j1;->s:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lt4/j1;->s:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public a0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->g:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public b(Ljava/lang/Boolean;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->p:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public b0(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->c:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public c(Ljava/lang/Boolean;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->n:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public c0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public d(Ljava/lang/Boolean;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->o:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public d0(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->d:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public e(Ljava/lang/Integer;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->e:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public e0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->f:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eq v2, v3, :cond_1

    .line 17
    .line 18
    goto/16 :goto_1

    .line 19
    .line 20
    :cond_1
    check-cast p1, Lt4/j1;

    .line 21
    .line 22
    iget-object v2, p0, Lt4/j1;->a:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v3, p1, Lt4/j1;->a:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    iget-object v2, p0, Lt4/j1;->b:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v3, p1, Lt4/j1;->b:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    iget-object v2, p0, Lt4/j1;->c:Ljava/lang/Long;

    .line 43
    .line 44
    iget-object v3, p1, Lt4/j1;->c:Ljava/lang/Long;

    .line 45
    .line 46
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    iget-object v2, p0, Lt4/j1;->d:Ljava/lang/Long;

    .line 53
    .line 54
    iget-object v3, p1, Lt4/j1;->d:Ljava/lang/Long;

    .line 55
    .line 56
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_2

    .line 61
    .line 62
    iget-object v2, p0, Lt4/j1;->e:Ljava/lang/Integer;

    .line 63
    .line 64
    iget-object v3, p1, Lt4/j1;->e:Ljava/lang/Integer;

    .line 65
    .line 66
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_2

    .line 71
    .line 72
    iget-object v2, p0, Lt4/j1;->f:Ljava/lang/Integer;

    .line 73
    .line 74
    iget-object v3, p1, Lt4/j1;->f:Ljava/lang/Integer;

    .line 75
    .line 76
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_2

    .line 81
    .line 82
    iget-object v2, p0, Lt4/j1;->g:Ljava/lang/Integer;

    .line 83
    .line 84
    iget-object v3, p1, Lt4/j1;->g:Ljava/lang/Integer;

    .line 85
    .line 86
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_2

    .line 91
    .line 92
    iget-object v2, p0, Lt4/j1;->h:Ljava/lang/String;

    .line 93
    .line 94
    iget-object v3, p1, Lt4/j1;->h:Ljava/lang/String;

    .line 95
    .line 96
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_2

    .line 101
    .line 102
    iget-object v2, p0, Lt4/j1;->i:Ljava/lang/String;

    .line 103
    .line 104
    iget-object v3, p1, Lt4/j1;->i:Ljava/lang/String;

    .line 105
    .line 106
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_2

    .line 111
    .line 112
    iget-object v2, p0, Lt4/j1;->j:Lt4/G;

    .line 113
    .line 114
    iget-object v3, p1, Lt4/j1;->j:Lt4/G;

    .line 115
    .line 116
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-eqz v2, :cond_2

    .line 121
    .line 122
    iget-object v2, p0, Lt4/j1;->k:Ljava/lang/Boolean;

    .line 123
    .line 124
    iget-object v3, p1, Lt4/j1;->k:Ljava/lang/Boolean;

    .line 125
    .line 126
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-eqz v2, :cond_2

    .line 131
    .line 132
    iget-object v2, p0, Lt4/j1;->l:Ljava/lang/Boolean;

    .line 133
    .line 134
    iget-object v3, p1, Lt4/j1;->l:Ljava/lang/Boolean;

    .line 135
    .line 136
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_2

    .line 141
    .line 142
    iget-object v2, p0, Lt4/j1;->m:Ljava/lang/Boolean;

    .line 143
    .line 144
    iget-object v3, p1, Lt4/j1;->m:Ljava/lang/Boolean;

    .line 145
    .line 146
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    if-eqz v2, :cond_2

    .line 151
    .line 152
    iget-object v2, p0, Lt4/j1;->n:Ljava/lang/Boolean;

    .line 153
    .line 154
    iget-object v3, p1, Lt4/j1;->n:Ljava/lang/Boolean;

    .line 155
    .line 156
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    if-eqz v2, :cond_2

    .line 161
    .line 162
    iget-object v2, p0, Lt4/j1;->o:Ljava/lang/Boolean;

    .line 163
    .line 164
    iget-object v3, p1, Lt4/j1;->o:Ljava/lang/Boolean;

    .line 165
    .line 166
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-eqz v2, :cond_2

    .line 171
    .line 172
    iget-object v2, p0, Lt4/j1;->p:Ljava/lang/Boolean;

    .line 173
    .line 174
    iget-object v3, p1, Lt4/j1;->p:Ljava/lang/Boolean;

    .line 175
    .line 176
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    if-eqz v2, :cond_2

    .line 181
    .line 182
    iget-object v2, p0, Lt4/j1;->q:Ljava/lang/Boolean;

    .line 183
    .line 184
    iget-object v3, p1, Lt4/j1;->q:Ljava/lang/Boolean;

    .line 185
    .line 186
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-eqz v2, :cond_2

    .line 191
    .line 192
    iget-object v2, p0, Lt4/j1;->r:Ljava/lang/Boolean;

    .line 193
    .line 194
    iget-object v3, p1, Lt4/j1;->r:Ljava/lang/Boolean;

    .line 195
    .line 196
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    if-eqz v2, :cond_2

    .line 201
    .line 202
    iget-object v2, p0, Lt4/j1;->s:Ljava/util/List;

    .line 203
    .line 204
    iget-object v3, p1, Lt4/j1;->s:Ljava/util/List;

    .line 205
    .line 206
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    if-eqz v2, :cond_2

    .line 211
    .line 212
    iget-object v2, p0, Lt4/j1;->t:Ljava/lang/String;

    .line 213
    .line 214
    iget-object p1, p1, Lt4/j1;->t:Ljava/lang/String;

    .line 215
    .line 216
    invoke-static {v2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result p1

    .line 220
    if-eqz p1, :cond_2

    .line 221
    .line 222
    goto :goto_0

    .line 223
    :cond_2
    const/4 v0, 0x0

    .line 224
    :goto_0
    return v0

    .line 225
    :cond_3
    :goto_1
    return v1
.end method

.method public f(Ljava/lang/Boolean;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->r:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public f0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public g(Ljava/lang/String;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->t:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public g0(Ljava/lang/Long;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->d:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public h(Lt4/G;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->j:Lt4/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public h0(Ljava/lang/Integer;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->f:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lt4/j1;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, v0, Lt4/j1;->b:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, v0, Lt4/j1;->c:Ljava/lang/Long;

    .line 8
    .line 9
    iget-object v4, v0, Lt4/j1;->d:Ljava/lang/Long;

    .line 10
    .line 11
    iget-object v5, v0, Lt4/j1;->e:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object v6, v0, Lt4/j1;->f:Ljava/lang/Integer;

    .line 14
    .line 15
    iget-object v7, v0, Lt4/j1;->g:Ljava/lang/Integer;

    .line 16
    .line 17
    iget-object v8, v0, Lt4/j1;->h:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v0, Lt4/j1;->i:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v0, Lt4/j1;->j:Lt4/G;

    .line 22
    .line 23
    iget-object v11, v0, Lt4/j1;->k:Ljava/lang/Boolean;

    .line 24
    .line 25
    iget-object v12, v0, Lt4/j1;->l:Ljava/lang/Boolean;

    .line 26
    .line 27
    iget-object v13, v0, Lt4/j1;->m:Ljava/lang/Boolean;

    .line 28
    .line 29
    iget-object v14, v0, Lt4/j1;->n:Ljava/lang/Boolean;

    .line 30
    .line 31
    iget-object v15, v0, Lt4/j1;->o:Ljava/lang/Boolean;

    .line 32
    .line 33
    move-object/from16 v16, v15

    .line 34
    .line 35
    iget-object v15, v0, Lt4/j1;->p:Ljava/lang/Boolean;

    .line 36
    .line 37
    move-object/from16 v17, v15

    .line 38
    .line 39
    iget-object v15, v0, Lt4/j1;->q:Ljava/lang/Boolean;

    .line 40
    .line 41
    move-object/from16 v18, v15

    .line 42
    .line 43
    iget-object v15, v0, Lt4/j1;->r:Ljava/lang/Boolean;

    .line 44
    .line 45
    move-object/from16 v19, v15

    .line 46
    .line 47
    iget-object v15, v0, Lt4/j1;->s:Ljava/util/List;

    .line 48
    .line 49
    move-object/from16 v20, v15

    .line 50
    .line 51
    iget-object v15, v0, Lt4/j1;->t:Ljava/lang/String;

    .line 52
    .line 53
    const/16 v0, 0x14

    .line 54
    .line 55
    new-array v0, v0, [Ljava/lang/Object;

    .line 56
    .line 57
    const/16 v21, 0x0

    .line 58
    .line 59
    aput-object v1, v0, v21

    .line 60
    .line 61
    const/4 v1, 0x1

    .line 62
    aput-object v2, v0, v1

    .line 63
    .line 64
    const/4 v1, 0x2

    .line 65
    aput-object v3, v0, v1

    .line 66
    .line 67
    const/4 v1, 0x3

    .line 68
    aput-object v4, v0, v1

    .line 69
    .line 70
    const/4 v1, 0x4

    .line 71
    aput-object v5, v0, v1

    .line 72
    .line 73
    const/4 v1, 0x5

    .line 74
    aput-object v6, v0, v1

    .line 75
    .line 76
    const/4 v1, 0x6

    .line 77
    aput-object v7, v0, v1

    .line 78
    .line 79
    const/4 v1, 0x7

    .line 80
    aput-object v8, v0, v1

    .line 81
    .line 82
    const/16 v1, 0x8

    .line 83
    .line 84
    aput-object v9, v0, v1

    .line 85
    .line 86
    const/16 v1, 0x9

    .line 87
    .line 88
    aput-object v10, v0, v1

    .line 89
    .line 90
    const/16 v1, 0xa

    .line 91
    .line 92
    aput-object v11, v0, v1

    .line 93
    .line 94
    const/16 v1, 0xb

    .line 95
    .line 96
    aput-object v12, v0, v1

    .line 97
    .line 98
    const/16 v1, 0xc

    .line 99
    .line 100
    aput-object v13, v0, v1

    .line 101
    .line 102
    const/16 v1, 0xd

    .line 103
    .line 104
    aput-object v14, v0, v1

    .line 105
    .line 106
    const/16 v1, 0xe

    .line 107
    .line 108
    aput-object v16, v0, v1

    .line 109
    .line 110
    const/16 v1, 0xf

    .line 111
    .line 112
    aput-object v17, v0, v1

    .line 113
    .line 114
    const/16 v1, 0x10

    .line 115
    .line 116
    aput-object v18, v0, v1

    .line 117
    .line 118
    const/16 v1, 0x11

    .line 119
    .line 120
    aput-object v19, v0, v1

    .line 121
    .line 122
    const/16 v1, 0x12

    .line 123
    .line 124
    aput-object v20, v0, v1

    .line 125
    .line 126
    const/16 v1, 0x13

    .line 127
    .line 128
    aput-object v15, v0, v1

    .line 129
    .line 130
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    return v0
.end method

.method public i(Ljava/util/List;)Lt4/j1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/eby/io/swagger/client/model/MediaInfoMediaProtocol;",
            ">;)",
            "Lt4/j1;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j1;->s:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i0(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "null"

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "\n"

    .line 11
    .line 12
    const-string v1, "\n    "

    .line 13
    .line 14
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public j(Ljava/lang/Boolean;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->k:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public j0(Ljava/lang/String;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public k(Ljava/lang/Boolean;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->l:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public l(Ljava/lang/Boolean;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->m:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public m()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->e:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->t:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public o()Lt4/G;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->j:Lt4/G;

    .line 2
    .line 3
    return-object v0
.end method

.method public p()Ljava/util/List;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/eby/io/swagger/client/model/MediaInfoMediaProtocol;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->s:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public q()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public r()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public s()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->g:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()Ljava/lang/Long;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->c:Ljava/lang/Long;

    .line 2
    .line 3
    return-object v0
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
    const-string v1, "class MediaInfoPlaybackInfoRequest {\n"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, "    id: "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lt4/j1;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, "\n"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, "    userId: "

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, Lt4/j1;->b:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v2, "    maxStreamingBitrate: "

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object v2, p0, Lt4/j1;->c:Ljava/lang/Long;

    .line 53
    .line 54
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v2, "    startTimeTicks: "

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object v2, p0, Lt4/j1;->d:Ljava/lang/Long;

    .line 70
    .line 71
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string v2, "    audioStreamIndex: "

    .line 82
    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    iget-object v2, p0, Lt4/j1;->e:Ljava/lang/Integer;

    .line 87
    .line 88
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v2, "    subtitleStreamIndex: "

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    iget-object v2, p0, Lt4/j1;->f:Ljava/lang/Integer;

    .line 104
    .line 105
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v2, "    maxAudioChannels: "

    .line 116
    .line 117
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    iget-object v2, p0, Lt4/j1;->g:Ljava/lang/Integer;

    .line 121
    .line 122
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v2, "    mediaSourceId: "

    .line 133
    .line 134
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    iget-object v2, p0, Lt4/j1;->h:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v2, "    liveStreamId: "

    .line 150
    .line 151
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    iget-object v2, p0, Lt4/j1;->i:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string v2, "    deviceProfile: "

    .line 167
    .line 168
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    iget-object v2, p0, Lt4/j1;->j:Lt4/G;

    .line 172
    .line 173
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v2, "    enableDirectPlay: "

    .line 184
    .line 185
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    iget-object v2, p0, Lt4/j1;->k:Ljava/lang/Boolean;

    .line 189
    .line 190
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    const-string v2, "    enableDirectStream: "

    .line 201
    .line 202
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    iget-object v2, p0, Lt4/j1;->l:Ljava/lang/Boolean;

    .line 206
    .line 207
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    const-string v2, "    enableTranscoding: "

    .line 218
    .line 219
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    iget-object v2, p0, Lt4/j1;->m:Ljava/lang/Boolean;

    .line 223
    .line 224
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    const-string v2, "    allowInterlacedVideoStreamCopy: "

    .line 235
    .line 236
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    iget-object v2, p0, Lt4/j1;->n:Ljava/lang/Boolean;

    .line 240
    .line 241
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    const-string v2, "    allowVideoStreamCopy: "

    .line 252
    .line 253
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    iget-object v2, p0, Lt4/j1;->o:Ljava/lang/Boolean;

    .line 257
    .line 258
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    const-string v2, "    allowAudioStreamCopy: "

    .line 269
    .line 270
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    iget-object v2, p0, Lt4/j1;->p:Ljava/lang/Boolean;

    .line 274
    .line 275
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    const-string v2, "    isPlayback: "

    .line 286
    .line 287
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    iget-object v2, p0, Lt4/j1;->q:Ljava/lang/Boolean;

    .line 291
    .line 292
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    const-string v2, "    autoOpenLiveStream: "

    .line 303
    .line 304
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    iget-object v2, p0, Lt4/j1;->r:Ljava/lang/Boolean;

    .line 308
    .line 309
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    const-string v2, "    directPlayProtocols: "

    .line 320
    .line 321
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    iget-object v2, p0, Lt4/j1;->s:Ljava/util/List;

    .line 325
    .line 326
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    const-string v2, "    currentPlaySessionId: "

    .line 337
    .line 338
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 339
    .line 340
    .line 341
    iget-object v2, p0, Lt4/j1;->t:Ljava/lang/String;

    .line 342
    .line 343
    invoke-virtual {p0, v2}, Lt4/j1;->i0(Ljava/lang/Object;)Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v2

    .line 347
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    const-string v1, "}"

    .line 354
    .line 355
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    return-object v0
.end method

.method public u()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public v()Ljava/lang/Long;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->d:Ljava/lang/Long;

    .line 2
    .line 3
    return-object v0
.end method

.method public w()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->f:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public x()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public y(Ljava/lang/String;)Lt4/j1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j1;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public z()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j1;->p:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method
