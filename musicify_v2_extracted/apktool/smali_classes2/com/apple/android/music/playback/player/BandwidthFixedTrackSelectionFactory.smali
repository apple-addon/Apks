.class public final Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/trackselection/TrackSelection$Factory;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\u0012\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J/\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00080\u00072\u0010\u0010\t\u001a\u000c\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\n0\u00072\u0006\u0010\u000b\u001a\u00020\u000cH\u0016\u00a2\u0006\u0002\u0010\rJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory;",
        "Lcom/google/android/exoplayer2/trackselection/TrackSelection$Factory;",
        "bandwidthFraction",
        "",
        "<init>",
        "(F)V",
        "createTrackSelections",
        "",
        "Lcom/google/android/exoplayer2/trackselection/TrackSelection;",
        "definitions",
        "Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;",
        "bandwidthMeter",
        "Lcom/google/android/exoplayer2/upstream/BandwidthMeter;",
        "([Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;Lcom/google/android/exoplayer2/upstream/BandwidthMeter;)[Lcom/google/android/exoplayer2/trackselection/TrackSelection;",
        "getTrackSelectionForDefinition",
        "Lcom/google/android/exoplayer2/trackselection/FixedTrackSelection;",
        "definition",
        "usableBandwidth",
        "",
        "Companion",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final bandwidthFraction:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory;->Companion:Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory$Companion;

    .line 8
    .line 9
    const-string v0, "BandwidthFixedTrackSelectionFactory"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v2, v0, v1}, Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory;-><init>(FILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(F)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory;->bandwidthFraction:F

    return-void
.end method

.method public synthetic constructor <init>(FILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const p1, 0x3f333333    # 0.7f

    .line 3
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory;-><init>(F)V

    return-void
.end method

.method private final getTrackSelectionForDefinition(Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;I)Lcom/google/android/exoplayer2/trackselection/FixedTrackSelection;
    .locals 6

    .line 1
    iget-object p0, p1, Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;->tracks:[I

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x1

    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    new-instance p2, Lcom/google/android/exoplayer2/trackselection/FixedTrackSelection;

    .line 9
    .line 10
    iget-object v0, p1, Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;->group:Lcom/google/android/exoplayer2/source/TrackGroup;

    .line 11
    .line 12
    aget p0, p0, v2

    .line 13
    .line 14
    iget v1, p1, Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;->reason:I

    .line 15
    .line 16
    iget-object p1, p1, Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;->data:Ljava/lang/Object;

    .line 17
    .line 18
    invoke-direct {p2, v0, p0, v1, p1}, Lcom/google/android/exoplayer2/trackselection/FixedTrackSelection;-><init>(Lcom/google/android/exoplayer2/source/TrackGroup;IILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-object p2

    .line 22
    :cond_0
    invoke-static {p0}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "toString(...)"

    .line 27
    .line 28
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    if-eqz p0, :cond_7

    .line 33
    .line 34
    array-length v1, p0

    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    goto/16 :goto_3

    .line 38
    .line 39
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    .line 40
    .line 41
    array-length v3, p0

    .line 42
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 43
    .line 44
    .line 45
    array-length v3, p0

    .line 46
    :goto_0
    if-ge v2, v3, :cond_2

    .line 47
    .line 48
    aget v4, p0, v2

    .line 49
    .line 50
    iget-object v5, p1, Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;->group:Lcom/google/android/exoplayer2/source/TrackGroup;

    .line 51
    .line 52
    invoke-virtual {v5, v4}, Lcom/google/android/exoplayer2/source/TrackGroup;->getFormat(I)Lcom/google/android/exoplayer2/Format;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    new-instance p0, Ljava/util/ArrayList;

    .line 63
    .line 64
    const/16 v2, 0xa

    .line 65
    .line 66
    invoke-static {v1, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    invoke-direct {p0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_3

    .line 82
    .line 83
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    check-cast v3, Lcom/google/android/exoplayer2/Format;

    .line 88
    .line 89
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v3}, Lcom/apple/android/music/playback/util/MediaPlayerUtil;->getAudioGroupIdFromFormat(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    invoke-static {v1}, Lbi/v;->T0(Ljava/lang/Iterable;)Lbi/B;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    new-instance v1, Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory$getTrackSelectionForDefinition$$inlined$sortedByDescending$1;

    .line 108
    .line 109
    invoke-direct {v1}, Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory$getTrackSelectionForDefinition$$inlined$sortedByDescending$1;-><init>()V

    .line 110
    .line 111
    .line 112
    invoke-static {p0, v1}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    move-object v1, p0

    .line 117
    check-cast v1, Ljava/lang/Iterable;

    .line 118
    .line 119
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eqz v2, :cond_5

    .line 128
    .line 129
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    move-object v3, v2

    .line 134
    check-cast v3, Lbi/A;

    .line 135
    .line 136
    iget-object v3, v3, Lbi/A;->b:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v3, Lcom/google/android/exoplayer2/Format;

    .line 139
    .line 140
    iget v3, v3, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 141
    .line 142
    if-gt v3, p2, :cond_4

    .line 143
    .line 144
    move-object v0, v2

    .line 145
    :cond_5
    check-cast v0, Lbi/A;

    .line 146
    .line 147
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    if-eqz v0, :cond_6

    .line 151
    .line 152
    iget p0, v0, Lbi/A;->a:I

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_6
    invoke-static {p0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    check-cast p0, Lbi/A;

    .line 160
    .line 161
    iget p0, p0, Lbi/A;->a:I

    .line 162
    .line 163
    :goto_2
    new-instance p2, Lcom/google/android/exoplayer2/trackselection/FixedTrackSelection;

    .line 164
    .line 165
    iget-object v0, p1, Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;->group:Lcom/google/android/exoplayer2/source/TrackGroup;

    .line 166
    .line 167
    iget-object v1, p1, Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;->tracks:[I

    .line 168
    .line 169
    aget p0, v1, p0

    .line 170
    .line 171
    iget v1, p1, Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;->reason:I

    .line 172
    .line 173
    iget-object p1, p1, Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;->data:Ljava/lang/Object;

    .line 174
    .line 175
    invoke-direct {p2, v0, p0, v1, p1}, Lcom/google/android/exoplayer2/trackselection/FixedTrackSelection;-><init>(Lcom/google/android/exoplayer2/source/TrackGroup;IILjava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    return-object p2

    .line 179
    :cond_7
    :goto_3
    return-object v0
.end method


# virtual methods
.method public createTrackSelections([Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;Lcom/google/android/exoplayer2/upstream/BandwidthMeter;)[Lcom/google/android/exoplayer2/trackselection/TrackSelection;
    .locals 6

    .line 1
    const-string v0, "definitions"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bandwidthMeter"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p2}, Lcom/google/android/exoplayer2/upstream/BandwidthMeter;->getBitrateEstimate()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    long-to-float v0, v0

    .line 16
    iget v1, p0, Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory;->bandwidthFraction:F

    .line 17
    .line 18
    mul-float/2addr v0, v1

    .line 19
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-interface {p2}, Lcom/google/android/exoplayer2/upstream/BandwidthMeter;->getBitrateEstimate()J

    .line 24
    .line 25
    .line 26
    move-result-wide v1

    .line 27
    const/16 p2, 0x3e8

    .line 28
    .line 29
    int-to-long v3, p2

    .line 30
    div-long/2addr v1, v3

    .line 31
    array-length p2, p1

    .line 32
    new-array p2, p2, [Lcom/google/android/exoplayer2/trackselection/TrackSelection;

    .line 33
    .line 34
    array-length v1, p1

    .line 35
    const/4 v2, 0x0

    .line 36
    :goto_0
    if-ge v2, v1, :cond_2

    .line 37
    .line 38
    aget-object v3, p1, v2

    .line 39
    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    iget-object v4, v3, Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;->tracks:[I

    .line 43
    .line 44
    const-string v5, "tracks"

    .line 45
    .line 46
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    array-length v4, v4

    .line 50
    if-nez v4, :cond_0

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_0
    invoke-direct {p0, v3, v0}, Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory;->getTrackSelectionForDefinition(Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;I)Lcom/google/android/exoplayer2/trackselection/FixedTrackSelection;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    aput-object v3, p2, v2

    .line 58
    .line 59
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    return-object p2
.end method
