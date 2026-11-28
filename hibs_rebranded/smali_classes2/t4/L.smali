.class public Lt4/L;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Container"
    .end annotation
.end field

.field private b:Lcom/auraudio/eby/io/swagger/client/model/DlnaDlnaProfileType;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Type"
    .end annotation
.end field

.field private c:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "VideoCodec"
    .end annotation
.end field

.field private d:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "AudioCodec"
    .end annotation
.end field

.field private e:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Protocol"
    .end annotation
.end field

.field private f:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EstimateContentLength"
    .end annotation
.end field

.field private g:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableMpegtsM2TsMode"
    .end annotation
.end field

.field private h:Lcom/auraudio/eby/io/swagger/client/model/DlnaTranscodeSeekInfo;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TranscodeSeekInfo"
    .end annotation
.end field

.field private i:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "CopyTimestamps"
    .end annotation
.end field

.field private j:Lcom/auraudio/eby/io/swagger/client/model/DlnaEncodingContext;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Context"
    .end annotation
.end field

.field private k:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MaxAudioChannels"
    .end annotation
.end field

.field private l:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MinSegments"
    .end annotation
.end field

.field private m:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SegmentLength"
    .end annotation
.end field

.field private n:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BreakOnNonKeyFrames"
    .end annotation
.end field

.field private o:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "AllowInterlacedVideoStreamCopy"
    .end annotation
.end field

.field private p:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ManifestSubtitles"
    .end annotation
.end field

.field private q:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MaxManifestSubtitles"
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
    iput-object v0, p0, Lt4/L;->a:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lt4/L;->b:Lcom/auraudio/eby/io/swagger/client/model/DlnaDlnaProfileType;

    .line 8
    .line 9
    iput-object v0, p0, Lt4/L;->c:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lt4/L;->d:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Lt4/L;->e:Ljava/lang/String;

    .line 14
    .line 15
    iput-object v0, p0, Lt4/L;->f:Ljava/lang/Boolean;

    .line 16
    .line 17
    iput-object v0, p0, Lt4/L;->g:Ljava/lang/Boolean;

    .line 18
    .line 19
    iput-object v0, p0, Lt4/L;->h:Lcom/auraudio/eby/io/swagger/client/model/DlnaTranscodeSeekInfo;

    .line 20
    .line 21
    iput-object v0, p0, Lt4/L;->i:Ljava/lang/Boolean;

    .line 22
    .line 23
    iput-object v0, p0, Lt4/L;->j:Lcom/auraudio/eby/io/swagger/client/model/DlnaEncodingContext;

    .line 24
    .line 25
    iput-object v0, p0, Lt4/L;->k:Ljava/lang/String;

    .line 26
    .line 27
    iput-object v0, p0, Lt4/L;->l:Ljava/lang/Integer;

    .line 28
    .line 29
    iput-object v0, p0, Lt4/L;->m:Ljava/lang/Integer;

    .line 30
    .line 31
    iput-object v0, p0, Lt4/L;->n:Ljava/lang/Boolean;

    .line 32
    .line 33
    iput-object v0, p0, Lt4/L;->o:Ljava/lang/Boolean;

    .line 34
    .line 35
    iput-object v0, p0, Lt4/L;->p:Ljava/lang/String;

    .line 36
    .line 37
    iput-object v0, p0, Lt4/L;->q:Ljava/lang/Integer;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public B(Ljava/lang/Integer;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->q:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public C(Ljava/lang/Integer;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->l:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public D(Ljava/lang/String;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public E(Ljava/lang/Integer;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->m:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public F(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->o:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public G(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public H(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->n:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public I(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public J(Lcom/auraudio/eby/io/swagger/client/model/DlnaEncodingContext;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->j:Lcom/auraudio/eby/io/swagger/client/model/DlnaEncodingContext;

    .line 2
    .line 3
    return-void
.end method

.method public K(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->i:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public L(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->g:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public M(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->f:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public N(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public O(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public P(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->q:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public Q(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->l:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public R(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public S(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->m:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public T(Lcom/auraudio/eby/io/swagger/client/model/DlnaTranscodeSeekInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->h:Lcom/auraudio/eby/io/swagger/client/model/DlnaTranscodeSeekInfo;

    .line 2
    .line 3
    return-void
.end method

.method public U(Lcom/auraudio/eby/io/swagger/client/model/DlnaDlnaProfileType;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->b:Lcom/auraudio/eby/io/swagger/client/model/DlnaDlnaProfileType;

    .line 2
    .line 3
    return-void
.end method

.method public V(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final W(Ljava/lang/Object;)Ljava/lang/String;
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

.method public X(Lcom/auraudio/eby/io/swagger/client/model/DlnaTranscodeSeekInfo;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->h:Lcom/auraudio/eby/io/swagger/client/model/DlnaTranscodeSeekInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public Y(Lcom/auraudio/eby/io/swagger/client/model/DlnaDlnaProfileType;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->b:Lcom/auraudio/eby/io/swagger/client/model/DlnaDlnaProfileType;

    .line 2
    .line 3
    return-object p0
.end method

.method public Z(Ljava/lang/String;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public a(Ljava/lang/Boolean;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->o:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(Ljava/lang/String;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public c(Ljava/lang/Boolean;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->n:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public d(Ljava/lang/String;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public e(Lcom/auraudio/eby/io/swagger/client/model/DlnaEncodingContext;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->j:Lcom/auraudio/eby/io/swagger/client/model/DlnaEncodingContext;

    .line 2
    .line 3
    return-object p0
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
    check-cast p1, Lt4/L;

    .line 21
    .line 22
    iget-object v2, p0, Lt4/L;->a:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v3, p1, Lt4/L;->a:Ljava/lang/String;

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
    iget-object v2, p0, Lt4/L;->b:Lcom/auraudio/eby/io/swagger/client/model/DlnaDlnaProfileType;

    .line 33
    .line 34
    iget-object v3, p1, Lt4/L;->b:Lcom/auraudio/eby/io/swagger/client/model/DlnaDlnaProfileType;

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
    iget-object v2, p0, Lt4/L;->c:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v3, p1, Lt4/L;->c:Ljava/lang/String;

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
    iget-object v2, p0, Lt4/L;->d:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v3, p1, Lt4/L;->d:Ljava/lang/String;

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
    iget-object v2, p0, Lt4/L;->e:Ljava/lang/String;

    .line 63
    .line 64
    iget-object v3, p1, Lt4/L;->e:Ljava/lang/String;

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
    iget-object v2, p0, Lt4/L;->f:Ljava/lang/Boolean;

    .line 73
    .line 74
    iget-object v3, p1, Lt4/L;->f:Ljava/lang/Boolean;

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
    iget-object v2, p0, Lt4/L;->g:Ljava/lang/Boolean;

    .line 83
    .line 84
    iget-object v3, p1, Lt4/L;->g:Ljava/lang/Boolean;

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
    iget-object v2, p0, Lt4/L;->h:Lcom/auraudio/eby/io/swagger/client/model/DlnaTranscodeSeekInfo;

    .line 93
    .line 94
    iget-object v3, p1, Lt4/L;->h:Lcom/auraudio/eby/io/swagger/client/model/DlnaTranscodeSeekInfo;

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
    iget-object v2, p0, Lt4/L;->i:Ljava/lang/Boolean;

    .line 103
    .line 104
    iget-object v3, p1, Lt4/L;->i:Ljava/lang/Boolean;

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
    iget-object v2, p0, Lt4/L;->j:Lcom/auraudio/eby/io/swagger/client/model/DlnaEncodingContext;

    .line 113
    .line 114
    iget-object v3, p1, Lt4/L;->j:Lcom/auraudio/eby/io/swagger/client/model/DlnaEncodingContext;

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
    iget-object v2, p0, Lt4/L;->k:Ljava/lang/String;

    .line 123
    .line 124
    iget-object v3, p1, Lt4/L;->k:Ljava/lang/String;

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
    iget-object v2, p0, Lt4/L;->l:Ljava/lang/Integer;

    .line 133
    .line 134
    iget-object v3, p1, Lt4/L;->l:Ljava/lang/Integer;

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
    iget-object v2, p0, Lt4/L;->m:Ljava/lang/Integer;

    .line 143
    .line 144
    iget-object v3, p1, Lt4/L;->m:Ljava/lang/Integer;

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
    iget-object v2, p0, Lt4/L;->n:Ljava/lang/Boolean;

    .line 153
    .line 154
    iget-object v3, p1, Lt4/L;->n:Ljava/lang/Boolean;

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
    iget-object v2, p0, Lt4/L;->o:Ljava/lang/Boolean;

    .line 163
    .line 164
    iget-object v3, p1, Lt4/L;->o:Ljava/lang/Boolean;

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
    iget-object v2, p0, Lt4/L;->p:Ljava/lang/String;

    .line 173
    .line 174
    iget-object v3, p1, Lt4/L;->p:Ljava/lang/String;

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
    iget-object v2, p0, Lt4/L;->q:Ljava/lang/Integer;

    .line 183
    .line 184
    iget-object p1, p1, Lt4/L;->q:Ljava/lang/Integer;

    .line 185
    .line 186
    invoke-static {v2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    if-eqz p1, :cond_2

    .line 191
    .line 192
    goto :goto_0

    .line 193
    :cond_2
    const/4 v0, 0x0

    .line 194
    :goto_0
    return v0

    .line 195
    :cond_3
    :goto_1
    return v1
.end method

.method public f(Ljava/lang/Boolean;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->i:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public g(Ljava/lang/Boolean;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->g:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public h(Ljava/lang/Boolean;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->f:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lt4/L;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, v0, Lt4/L;->b:Lcom/auraudio/eby/io/swagger/client/model/DlnaDlnaProfileType;

    .line 6
    .line 7
    iget-object v3, v0, Lt4/L;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, v0, Lt4/L;->d:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, v0, Lt4/L;->e:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v0, Lt4/L;->f:Ljava/lang/Boolean;

    .line 14
    .line 15
    iget-object v7, v0, Lt4/L;->g:Ljava/lang/Boolean;

    .line 16
    .line 17
    iget-object v8, v0, Lt4/L;->h:Lcom/auraudio/eby/io/swagger/client/model/DlnaTranscodeSeekInfo;

    .line 18
    .line 19
    iget-object v9, v0, Lt4/L;->i:Ljava/lang/Boolean;

    .line 20
    .line 21
    iget-object v10, v0, Lt4/L;->j:Lcom/auraudio/eby/io/swagger/client/model/DlnaEncodingContext;

    .line 22
    .line 23
    iget-object v11, v0, Lt4/L;->k:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v0, Lt4/L;->l:Ljava/lang/Integer;

    .line 26
    .line 27
    iget-object v13, v0, Lt4/L;->m:Ljava/lang/Integer;

    .line 28
    .line 29
    iget-object v14, v0, Lt4/L;->n:Ljava/lang/Boolean;

    .line 30
    .line 31
    iget-object v15, v0, Lt4/L;->o:Ljava/lang/Boolean;

    .line 32
    .line 33
    move-object/from16 v16, v15

    .line 34
    .line 35
    iget-object v15, v0, Lt4/L;->p:Ljava/lang/String;

    .line 36
    .line 37
    move-object/from16 v17, v15

    .line 38
    .line 39
    iget-object v15, v0, Lt4/L;->q:Ljava/lang/Integer;

    .line 40
    .line 41
    const/16 v0, 0x11

    .line 42
    .line 43
    new-array v0, v0, [Ljava/lang/Object;

    .line 44
    .line 45
    const/16 v18, 0x0

    .line 46
    .line 47
    aput-object v1, v0, v18

    .line 48
    .line 49
    const/4 v1, 0x1

    .line 50
    aput-object v2, v0, v1

    .line 51
    .line 52
    const/4 v1, 0x2

    .line 53
    aput-object v3, v0, v1

    .line 54
    .line 55
    const/4 v1, 0x3

    .line 56
    aput-object v4, v0, v1

    .line 57
    .line 58
    const/4 v1, 0x4

    .line 59
    aput-object v5, v0, v1

    .line 60
    .line 61
    const/4 v1, 0x5

    .line 62
    aput-object v6, v0, v1

    .line 63
    .line 64
    const/4 v1, 0x6

    .line 65
    aput-object v7, v0, v1

    .line 66
    .line 67
    const/4 v1, 0x7

    .line 68
    aput-object v8, v0, v1

    .line 69
    .line 70
    const/16 v1, 0x8

    .line 71
    .line 72
    aput-object v9, v0, v1

    .line 73
    .line 74
    const/16 v1, 0x9

    .line 75
    .line 76
    aput-object v10, v0, v1

    .line 77
    .line 78
    const/16 v1, 0xa

    .line 79
    .line 80
    aput-object v11, v0, v1

    .line 81
    .line 82
    const/16 v1, 0xb

    .line 83
    .line 84
    aput-object v12, v0, v1

    .line 85
    .line 86
    const/16 v1, 0xc

    .line 87
    .line 88
    aput-object v13, v0, v1

    .line 89
    .line 90
    const/16 v1, 0xd

    .line 91
    .line 92
    aput-object v14, v0, v1

    .line 93
    .line 94
    const/16 v1, 0xe

    .line 95
    .line 96
    aput-object v16, v0, v1

    .line 97
    .line 98
    const/16 v1, 0xf

    .line 99
    .line 100
    aput-object v17, v0, v1

    .line 101
    .line 102
    const/16 v1, 0x10

    .line 103
    .line 104
    aput-object v15, v0, v1

    .line 105
    .line 106
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    return v0
.end method

.method public i()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()Lcom/auraudio/eby/io/swagger/client/model/DlnaEncodingContext;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->j:Lcom/auraudio/eby/io/swagger/client/model/DlnaEncodingContext;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->q:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public o()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->l:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public p()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public q()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->m:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public r()Lcom/auraudio/eby/io/swagger/client/model/DlnaTranscodeSeekInfo;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->h:Lcom/auraudio/eby/io/swagger/client/model/DlnaTranscodeSeekInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public s()Lcom/auraudio/eby/io/swagger/client/model/DlnaDlnaProfileType;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->b:Lcom/auraudio/eby/io/swagger/client/model/DlnaDlnaProfileType;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->c:Ljava/lang/String;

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
    const-string v1, "class DlnaTranscodingProfile {\n"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, "    container: "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lt4/L;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    type: "

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, Lt4/L;->b:Lcom/auraudio/eby/io/swagger/client/model/DlnaDlnaProfileType;

    .line 36
    .line 37
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    videoCodec: "

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object v2, p0, Lt4/L;->c:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    audioCodec: "

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object v2, p0, Lt4/L;->d:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    protocol: "

    .line 82
    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    iget-object v2, p0, Lt4/L;->e:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    estimateContentLength: "

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    iget-object v2, p0, Lt4/L;->f:Ljava/lang/Boolean;

    .line 104
    .line 105
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    enableMpegtsM2TsMode: "

    .line 116
    .line 117
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    iget-object v2, p0, Lt4/L;->g:Ljava/lang/Boolean;

    .line 121
    .line 122
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    transcodeSeekInfo: "

    .line 133
    .line 134
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    iget-object v2, p0, Lt4/L;->h:Lcom/auraudio/eby/io/swagger/client/model/DlnaTranscodeSeekInfo;

    .line 138
    .line 139
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    copyTimestamps: "

    .line 150
    .line 151
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    iget-object v2, p0, Lt4/L;->i:Ljava/lang/Boolean;

    .line 155
    .line 156
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    context: "

    .line 167
    .line 168
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    iget-object v2, p0, Lt4/L;->j:Lcom/auraudio/eby/io/swagger/client/model/DlnaEncodingContext;

    .line 172
    .line 173
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    maxAudioChannels: "

    .line 184
    .line 185
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    iget-object v2, p0, Lt4/L;->k:Ljava/lang/String;

    .line 189
    .line 190
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    minSegments: "

    .line 201
    .line 202
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    iget-object v2, p0, Lt4/L;->l:Ljava/lang/Integer;

    .line 206
    .line 207
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    segmentLength: "

    .line 218
    .line 219
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    iget-object v2, p0, Lt4/L;->m:Ljava/lang/Integer;

    .line 223
    .line 224
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    breakOnNonKeyFrames: "

    .line 235
    .line 236
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    iget-object v2, p0, Lt4/L;->n:Ljava/lang/Boolean;

    .line 240
    .line 241
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    allowInterlacedVideoStreamCopy: "

    .line 252
    .line 253
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    iget-object v2, p0, Lt4/L;->o:Ljava/lang/Boolean;

    .line 257
    .line 258
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    manifestSubtitles: "

    .line 269
    .line 270
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    iget-object v2, p0, Lt4/L;->p:Ljava/lang/String;

    .line 274
    .line 275
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    maxManifestSubtitles: "

    .line 286
    .line 287
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    iget-object v2, p0, Lt4/L;->q:Ljava/lang/Integer;

    .line 291
    .line 292
    invoke-virtual {p0, v2}, Lt4/L;->W(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v1, "}"

    .line 303
    .line 304
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    return-object v0
.end method

.method public u()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->o:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public v()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->n:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public w()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->i:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public x()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->g:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public y()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/L;->f:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public z(Ljava/lang/String;)Lt4/L;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/L;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
