.class public final Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;
.super Lcom/airbnb/epoxy/Typed2EpoxyController;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/songcredits/SongCreditsEpoxyController$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/Typed2EpoxyController<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "[",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 H2\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00030\u0001:\u0001IB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0019\u0010\r\u001a\u00020\u000c2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00022\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u000cH\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u000fH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00112\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\'\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008%\u0010&J\'\u0010(\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u000e\u0010\'\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0003H\u0014\u00a2\u0006\u0004\u0008(\u0010)J\u001f\u0010,\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001d2\u0008\u0010+\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008,\u0010-J/\u00105\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.2\u0008\u00100\u001a\u0004\u0018\u00010\u000f2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203\u00a2\u0006\u0004\u00085\u00106J\u001f\u0010:\u001a\u0002092\u0006\u00107\u001a\u00020\u00042\u0008\u00108\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008:\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010=R\u001b\u0010B\u001a\u0002098BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008>\u0010?\u001a\u0004\u0008@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008D\u0010?\u001a\u0004\u0008E\u0010F\u00a8\u0006J"
    }
    d2 = {
        "Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;",
        "Lcom/airbnb/epoxy/Typed2EpoxyController;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "",
        "Landroid/content/Context;",
        "context",
        "LN8/q;",
        "metricProvider",
        "<init>",
        "(Landroid/content/Context;LN8/q;)V",
        "Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
        "attributes",
        "",
        "createSubtitle",
        "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)Ljava/lang/String;",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "songCredits",
        "",
        "buildLyricsButton",
        "(Lcom/apple/android/music/model/CollectionItemView;)V",
        "creditSection",
        "songId",
        "buildCreditArtistSection",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V",
        "Landroid/view/View;",
        "view",
        "sourceItem",
        "goToStaticLyrics",
        "(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V",
        "",
        "audioTraits",
        "buildAudioTraitsSection",
        "(Ljava/lang/Integer;)V",
        "titleRes",
        "captionRes",
        "drawableRes",
        "Lq8/K2;",
        "createAudioTraitBinding",
        "(III)Lq8/K2;",
        "creditsSections",
        "buildModels",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "id",
        "data",
        "onOptionSelectedToolbar",
        "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "Landroidx/fragment/app/t;",
        "activity",
        "item",
        "LF9/a;",
        "filter",
        "",
        "libraryMode",
        "showActionSheet",
        "(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Z)V",
        "ctx",
        "parent",
        "Lcom/apple/android/music/common/S0;",
        "getViewController",
        "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;",
        "Landroid/content/Context;",
        "LN8/q;",
        "mediaEntityController$delegate",
        "Lai/k;",
        "getMediaEntityController",
        "()Lcom/apple/android/music/common/S0;",
        "mediaEntityController",
        "Lfb/f;",
        "metric$delegate",
        "getMetric",
        "()Lfb/f;",
        "metric",
        "Companion",
        "a",
        "app_fuseRelease"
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
.field public static final $stable:I = 0x8

.field private static final Companion:Lcom/apple/android/music/songcredits/SongCreditsEpoxyController$a;

.field private static final TAG:Ljava/lang/String; = "SongCreditsEpoxyController"


# instance fields
.field private final context:Landroid/content/Context;

.field private final mediaEntityController$delegate:Lai/k;

.field private final metric$delegate:Lai/k;

.field private final metricProvider:LN8/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->Companion:Lcom/apple/android/music/songcredits/SongCreditsEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LN8/q;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "metricProvider"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/airbnb/epoxy/Typed2EpoxyController;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->metricProvider:LN8/q;

    .line 17
    .line 18
    new-instance p1, LAa/f;

    .line 19
    .line 20
    const/16 p2, 0xc

    .line 21
    .line 22
    invoke-direct {p1, p0, p2}, LAa/f;-><init>(Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->mediaEntityController$delegate:Lai/k;

    .line 30
    .line 31
    new-instance p1, LBa/A;

    .line 32
    .line 33
    const/16 p2, 0x9

    .line 34
    .line 35
    invoke-direct {p1, p0, p2}, LBa/A;-><init>(Ljava/lang/Object;I)V

    .line 36
    .line 37
    .line 38
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->metric$delegate:Lai/k;

    .line 43
    .line 44
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;)Lfb/f;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->metric_delegate$lambda$1(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;)Lfb/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic b(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->buildLyricsButton$lambda$11$lambda$10(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final buildAudioTraitsSection(Ljava/lang/Integer;)V
    .locals 8

    .line 1
    new-instance v0, Lcom/apple/android/music/T;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/T;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "credit section: audio quality"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 12
    .line 13
    const v2, 0x7f14021a

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 21
    .line 22
    .line 23
    iput-object v1, v0, Lcom/apple/android/music/T;->k:Ljava/lang/String;

    .line 24
    .line 25
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-static {v1}, Lbi/o;->s(Ljava/util/List;)I

    .line 31
    .line 32
    .line 33
    sget-object v2, Lcom/apple/android/music/model/AudioCapability;->DolbyAtmos:Lcom/apple/android/music/model/AudioCapability;

    .line 34
    .line 35
    invoke-static {p1, v2}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    const/4 v5, 0x1

    .line 45
    const v6, 0x7f08083e

    .line 46
    .line 47
    .line 48
    const-string v7, "getRoot(...)"

    .line 49
    .line 50
    if-eqz v2, :cond_0

    .line 51
    .line 52
    const v2, 0x7f14082a

    .line 53
    .line 54
    .line 55
    const v3, 0x7f140829

    .line 56
    .line 57
    .line 58
    invoke-direct {p0, v2, v3, v6}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->createAudioTraitBinding(III)Lq8/K2;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2, v4}, Lq8/K2;->r0(Ljava/lang/Integer;)V

    .line 63
    .line 64
    .line 65
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 66
    .line 67
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    :goto_0
    move v3, v5

    .line 74
    goto :goto_1

    .line 75
    :cond_0
    sget-object v2, Lcom/apple/android/music/model/AudioCapability;->Surround:Lcom/apple/android/music/model/AudioCapability;

    .line 76
    .line 77
    invoke-static {p1, v2}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_1

    .line 82
    .line 83
    const v2, 0x7f14082c

    .line 84
    .line 85
    .line 86
    const v3, 0x7f14082b

    .line 87
    .line 88
    .line 89
    invoke-direct {p0, v2, v3, v6}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->createAudioTraitBinding(III)Lq8/K2;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v2, v4}, Lq8/K2;->r0(Ljava/lang/Integer;)V

    .line 94
    .line 95
    .line 96
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 97
    .line 98
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_1
    :goto_1
    sget-object v2, Lcom/apple/android/music/model/AudioCapability;->HiResLossless:Lcom/apple/android/music/model/AudioCapability;

    .line 106
    .line 107
    invoke-static {p1, v2}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    const v4, 0x7f08083f

    .line 112
    .line 113
    .line 114
    if-eqz v2, :cond_2

    .line 115
    .line 116
    const p1, 0x7f1407e8

    .line 117
    .line 118
    .line 119
    const v2, 0x7f14082e

    .line 120
    .line 121
    .line 122
    invoke-direct {p0, p1, v2, v4}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->createAudioTraitBinding(III)Lq8/K2;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {p1, v2}, Lq8/K2;->r0(Ljava/lang/Integer;)V

    .line 131
    .line 132
    .line 133
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 134
    .line 135
    invoke-static {p1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_2
    sget-object v2, Lcom/apple/android/music/model/AudioCapability;->Lossless:Lcom/apple/android/music/model/AudioCapability;

    .line 143
    .line 144
    invoke-static {p1, v2}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    if-eqz p1, :cond_3

    .line 149
    .line 150
    const p1, 0x7f1407e9

    .line 151
    .line 152
    .line 153
    const v2, 0x7f140830

    .line 154
    .line 155
    .line 156
    invoke-direct {p0, p1, v2, v4}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->createAudioTraitBinding(III)Lq8/K2;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-virtual {p1, v2}, Lq8/K2;->r0(Ljava/lang/Integer;)V

    .line 165
    .line 166
    .line 167
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 168
    .line 169
    invoke-static {p1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    :cond_3
    :goto_2
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 176
    .line 177
    .line 178
    iput-object v1, v0, Lcom/apple/android/music/T;->l:Ljava/util/ArrayList;

    .line 179
    .line 180
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 181
    .line 182
    .line 183
    return-void
.end method

.method private final buildCreditArtistSection(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    const-string v4, "credit-artists"

    .line 13
    .line 14
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v2, v3

    .line 28
    :goto_0
    if-eqz v2, :cond_c

    .line 29
    .line 30
    array-length v4, v2

    .line 31
    if-nez v4, :cond_1

    .line 32
    .line 33
    goto/16 :goto_8

    .line 34
    .line 35
    :cond_1
    new-instance v4, Lcom/apple/android/music/T;

    .line 36
    .line 37
    invoke-direct {v4}, Lcom/apple/android/music/T;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    new-instance v6, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string v7, "credit-section:"

    .line 47
    .line 48
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-virtual {v4, v5}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    if-nez v5, :cond_3

    .line 66
    .line 67
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    if-eqz v5, :cond_2

    .line 72
    .line 73
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    if-eqz v5, :cond_2

    .line 78
    .line 79
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    move-object v5, v3

    .line 85
    :cond_3
    :goto_1
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 86
    .line 87
    .line 88
    iput-object v5, v4, Lcom/apple/android/music/T;->k:Ljava/lang/String;

    .line 89
    .line 90
    new-instance v5, Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 93
    .line 94
    .line 95
    array-length v6, v2

    .line 96
    const/4 v7, 0x0

    .line 97
    move v8, v7

    .line 98
    move v9, v8

    .line 99
    :goto_2
    if-ge v8, v6, :cond_b

    .line 100
    .line 101
    aget-object v10, v2, v8

    .line 102
    .line 103
    add-int/lit8 v11, v9, 0x1

    .line 104
    .line 105
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 106
    .line 107
    .line 108
    move-result-object v12

    .line 109
    if-eqz v12, :cond_4

    .line 110
    .line 111
    const-string v13, "artists"

    .line 112
    .line 113
    invoke-interface {v12, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v12

    .line 117
    check-cast v12, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 118
    .line 119
    if-eqz v12, :cond_4

    .line 120
    .line 121
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 122
    .line 123
    .line 124
    move-result-object v12

    .line 125
    if-eqz v12, :cond_4

    .line 126
    .line 127
    invoke-static {v12}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v12

    .line 131
    check-cast v12, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_4
    move-object v12, v3

    .line 135
    :goto_3
    if-eqz v12, :cond_5

    .line 136
    .line 137
    const/4 v14, 0x1

    .line 138
    goto :goto_4

    .line 139
    :cond_5
    move v14, v7

    .line 140
    :goto_4
    if-eqz v12, :cond_6

    .line 141
    .line 142
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 143
    .line 144
    .line 145
    move-result-object v15

    .line 146
    invoke-virtual {v12, v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setAttributes(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V

    .line 147
    .line 148
    .line 149
    :cond_6
    iget-object v15, v0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 150
    .line 151
    invoke-static {v15}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 152
    .line 153
    .line 154
    move-result-object v15

    .line 155
    sget-object v13, Landroidx/databinding/g;->b:Lq8/W2;

    .line 156
    .line 157
    move-object/from16 v16, v2

    .line 158
    .line 159
    const v2, 0x7f0d01ea

    .line 160
    .line 161
    .line 162
    invoke-static {v15, v2, v3, v7, v13}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    check-cast v2, Lq8/K2;

    .line 167
    .line 168
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v13

    .line 172
    invoke-virtual {v2, v13}, Lq8/K2;->setTitle(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    instance-of v13, v10, Lcom/apple/android/music/mediaapi/models/CreditArtist;

    .line 176
    .line 177
    if-eqz v13, :cond_7

    .line 178
    .line 179
    move-object v13, v10

    .line 180
    check-cast v13, Lcom/apple/android/music/mediaapi/models/CreditArtist;

    .line 181
    .line 182
    goto :goto_5

    .line 183
    :cond_7
    move-object v13, v3

    .line 184
    :goto_5
    if-eqz v13, :cond_8

    .line 185
    .line 186
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/CreditArtist;->getRoleNames()[Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v17

    .line 190
    if-eqz v17, :cond_8

    .line 191
    .line 192
    const/16 v20, 0x0

    .line 193
    .line 194
    const/16 v21, 0x0

    .line 195
    .line 196
    const-string v18, ", "

    .line 197
    .line 198
    const/16 v19, 0x0

    .line 199
    .line 200
    const/16 v22, 0x3e

    .line 201
    .line 202
    invoke-static/range {v17 .. v22}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v13

    .line 206
    goto :goto_6

    .line 207
    :cond_8
    move-object v13, v3

    .line 208
    :goto_6
    invoke-virtual {v2, v13}, Lq8/K2;->setCaption(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v13

    .line 215
    invoke-virtual {v2, v13}, Lq8/K2;->setImageUrl(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 219
    .line 220
    .line 221
    move-result-object v13

    .line 222
    invoke-virtual {v2, v13}, Lq8/K2;->r0(Ljava/lang/Integer;)V

    .line 223
    .line 224
    .line 225
    sget-object v13, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 226
    .line 227
    invoke-virtual {v2, v13}, Lq8/K2;->o0(Lcom/apple/android/music/i0;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v2, v14}, Lq8/K2;->p0(Z)V

    .line 231
    .line 232
    .line 233
    const v13, 0x7f080841

    .line 234
    .line 235
    .line 236
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 237
    .line 238
    .line 239
    move-result-object v13

    .line 240
    invoke-virtual {v2, v13}, Lq8/K2;->q0(Ljava/lang/Integer;)V

    .line 241
    .line 242
    .line 243
    const-string v13, "getRoot(...)"

    .line 244
    .line 245
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 246
    .line 247
    invoke-static {v2, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    if-eqz v14, :cond_9

    .line 251
    .line 252
    new-instance v10, Lfb/b;

    .line 253
    .line 254
    const/4 v13, 0x0

    .line 255
    invoke-direct {v10, v0, v12, v9, v13}, Lfb/b;-><init>(Lcom/airbnb/epoxy/r;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v2, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 259
    .line 260
    .line 261
    new-instance v9, Lfb/c;

    .line 262
    .line 263
    invoke-direct {v9, v0, v12, v1}, Lfb/c;-><init>(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v2, v9}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 267
    .line 268
    .line 269
    goto :goto_7

    .line 270
    :cond_9
    new-instance v9, Lfb/d;

    .line 271
    .line 272
    invoke-direct {v9, v0, v10, v1}, Lfb/d;-><init>(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v2, v9}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 276
    .line 277
    .line 278
    :goto_7
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    iget-object v2, v0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->metricProvider:LN8/q;

    .line 282
    .line 283
    invoke-interface {v2}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    if-eqz v2, :cond_a

    .line 288
    .line 289
    invoke-direct {v0}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->getMetric()Lfb/f;

    .line 290
    .line 291
    .line 292
    move-result-object v9

    .line 293
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v10

    .line 297
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 298
    .line 299
    .line 300
    new-instance v9, Ljava/util/ArrayList;

    .line 301
    .line 302
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 303
    .line 304
    .line 305
    new-instance v12, Ljava/util/ArrayList;

    .line 306
    .line 307
    const/4 v13, 0x1

    .line 308
    invoke-direct {v12, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 309
    .line 310
    .line 311
    sget-object v13, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelf:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 312
    .line 313
    invoke-virtual {v13}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v13

    .line 317
    new-instance v14, LN8/c;

    .line 318
    .line 319
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 320
    .line 321
    .line 322
    new-instance v15, Ljava/util/ArrayList;

    .line 323
    .line 324
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 325
    .line 326
    .line 327
    iput-object v10, v14, LN8/c;->a:Ljava/lang/String;

    .line 328
    .line 329
    iput v7, v14, LN8/c;->b:I

    .line 330
    .line 331
    iput-object v13, v14, LN8/c;->c:Ljava/lang/String;

    .line 332
    .line 333
    iput-object v3, v14, LN8/c;->d:Ljava/lang/String;

    .line 334
    .line 335
    iput v7, v14, LN8/c;->e:I

    .line 336
    .line 337
    iput-object v9, v14, LN8/c;->f:Ljava/util/List;

    .line 338
    .line 339
    iput-object v3, v14, LN8/c;->g:Ljava/lang/Integer;

    .line 340
    .line 341
    iput-object v3, v14, LN8/c;->i:Ljava/util/Map;

    .line 342
    .line 343
    iput-object v3, v14, LN8/c;->j:Ljava/util/Map;

    .line 344
    .line 345
    iput-object v10, v14, LN8/c;->n:Ljava/lang/String;

    .line 346
    .line 347
    iput-object v3, v14, LN8/c;->o:Ljava/lang/String;

    .line 348
    .line 349
    iput-object v12, v14, LN8/c;->k:Ljava/util/List;

    .line 350
    .line 351
    iput-object v3, v14, LN8/c;->p:Ljava/lang/String;

    .line 352
    .line 353
    iput-object v3, v14, LN8/c;->q:Ljava/lang/String;

    .line 354
    .line 355
    iput-boolean v7, v14, LN8/c;->r:Z

    .line 356
    .line 357
    iput-boolean v7, v14, LN8/c;->s:Z

    .line 358
    .line 359
    iput-object v3, v14, LN8/c;->l:LN8/c$d;

    .line 360
    .line 361
    iput-object v3, v14, LN8/c;->m:Ljava/lang/String;

    .line 362
    .line 363
    iput-object v3, v14, LN8/c;->h:Ljava/lang/String;

    .line 364
    .line 365
    iput-object v3, v14, LN8/c;->t:Ljava/lang/String;

    .line 366
    .line 367
    const-string v9, "0"

    .line 368
    .line 369
    invoke-virtual {v2, v14, v9}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    :cond_a
    add-int/lit8 v8, v8, 0x1

    .line 373
    .line 374
    move v9, v11

    .line 375
    move-object/from16 v2, v16

    .line 376
    .line 377
    goto/16 :goto_2

    .line 378
    .line 379
    :cond_b
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 380
    .line 381
    .line 382
    iput-object v5, v4, Lcom/apple/android/music/T;->l:Ljava/util/ArrayList;

    .line 383
    .line 384
    invoke-interface {v0, v4}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 385
    .line 386
    .line 387
    :cond_c
    :goto_8
    return-void
.end method

.method private static final buildCreditArtistSection$lambda$19$lambda$18$lambda$13(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a0788

    .line 2
    .line 3
    .line 4
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 5
    .line 6
    invoke-virtual {p3, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->getMediaEntityController()Lcom/apple/android/music/common/S0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 v0, 0x0

    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-static {p1, v0, v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p0, p2, p3, p1}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private static final buildCreditArtistSection$lambda$19$lambda$18$lambda$15(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Landroid/view/View;)Z
    .locals 1

    .line 1
    iget-object p3, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"

    .line 4
    .line 5
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p3, Landroidx/fragment/app/t;

    .line 9
    .line 10
    const-string v0, "CREDITS_SONG_ID_KEY"

    .line 11
    .line 12
    invoke-static {v0, p2}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance p2, LF9/a$b;

    .line 23
    .line 24
    invoke-direct {p2}, LF9/a$b;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v0, LF9/a;

    .line 28
    .line 29
    invoke-direct {v0, p2}, LF9/a;-><init>(LF9/a$b;)V

    .line 30
    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    invoke-virtual {p0, p3, p1, v0, p2}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->showActionSheet(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Z)V

    .line 34
    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    return p0
.end method

.method private static final buildCreditArtistSection$lambda$19$lambda$18$lambda$17(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Landroid/view/View;)Z
    .locals 1

    .line 1
    iget-object p3, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"

    .line 4
    .line 5
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p3, Landroidx/fragment/app/t;

    .line 9
    .line 10
    const-string v0, "CREDITS_SONG_ID_KEY"

    .line 11
    .line 12
    invoke-static {v0, p2}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance p2, LF9/a$b;

    .line 23
    .line 24
    invoke-direct {p2}, LF9/a$b;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v0, LF9/a;

    .line 28
    .line 29
    invoke-direct {v0, p2}, LF9/a;-><init>(LF9/a$b;)V

    .line 30
    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    invoke-virtual {p0, p3, p1, v0, p2}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->showActionSheet(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Z)V

    .line 34
    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    return p0
.end method

.method private final buildLyricsButton(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/T;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/T;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "song-credits-page-lyric"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 17
    .line 18
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    sget-object v3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    const v6, 0x7f0d01e8

    .line 27
    .line 28
    .line 29
    invoke-static {v2, v6, v4, v5, v3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lq8/G2;

    .line 34
    .line 35
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 36
    .line 37
    const-string v3, "getRoot(...)"

    .line 38
    .line 39
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    new-instance v3, Lfb/a;

    .line 43
    .line 44
    const/4 v4, 0x0

    .line 45
    invoke-direct {v3, p0, p1, v4}, Lfb/a;-><init>(Lcom/airbnb/epoxy/Typed2EpoxyController;Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 55
    .line 56
    .line 57
    iput-object v1, v0, Lcom/apple/android/music/T;->l:Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method private static final buildLyricsButton$lambda$11$lambda$10(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->goToStaticLyrics(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private static final buildModels$lambda$5$lambda$4(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/l1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    .line 2
    if-eqz p3, :cond_0

    .line 3
    .line 4
    iget-object p3, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p3, p2

    .line 8
    :goto_0
    instance-of p4, p3, Lq8/Xd;

    .line 9
    .line 10
    if-eqz p4, :cond_1

    .line 11
    .line 12
    move-object p2, p3

    .line 13
    check-cast p2, Lq8/Xd;

    .line 14
    .line 15
    :cond_1
    if-eqz p2, :cond_2

    .line 16
    .line 17
    iget-object p2, p2, Lq8/Xd;->b0:Lq8/f1;

    .line 18
    .line 19
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 20
    .line 21
    new-instance p3, Lfb/e;

    .line 22
    .line 23
    invoke-direct {p3, p0, p1}, Lfb/e;-><init>(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    return-void
.end method

.method private static final buildModels$lambda$5$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->getMediaEntityController()Lcom/apple/android/music/common/S0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {p1, v0, v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p0, p2, p1}, Lcom/apple/android/music/common/R0;->b(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->buildModels$lambda$5$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final createAudioTraitBinding(III)Lq8/K2;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/databinding/g;->b:Lq8/W2;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const v4, 0x7f0d01ea

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v4, v2, v3, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lq8/K2;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0, p1}, Lq8/K2;->setTitle(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 30
    .line 31
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {v0, p0}, Lq8/K2;->setCaption(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {v0, p0}, Lq8/K2;->q0(Ljava/lang/Integer;)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Lq8/K2;->o0(Lcom/apple/android/music/i0;)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method

.method private final createSubtitle(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)Ljava/lang/String;
    .locals 6

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAlbumName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    :cond_1
    if-eqz p1, :cond_2

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    sget-object v1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-static {v1, v2}, Ljava/text/DateFormat;->getDateInstance(ILjava/util/Locale;)Ljava/text/DateFormat;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v1, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const-string v1, "format(...)"

    .line 52
    .line 53
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const v1, 0x7f050016

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    invoke-static {p1}, Landroid/text/BidiFormatter;->getInstance(Z)Landroid/text/BidiFormatter;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iget-object p0, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 77
    .line 78
    const v1, 0x7f1402ea

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const-string p0, "getString(...)"

    .line 86
    .line 87
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    const/4 v3, 0x0

    .line 91
    const/4 v4, 0x0

    .line 92
    const/4 v2, 0x0

    .line 93
    const/16 v5, 0x3e

    .line 94
    .line 95
    invoke-static/range {v0 .. v5}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-virtual {p1, p0}, Landroid/text/BidiFormatter;->unicodeWrap(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    const-string p1, "unicodeWrap(...)"

    .line 104
    .line 105
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    return-object p0
.end method

.method public static synthetic d(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->buildCreditArtistSection$lambda$19$lambda$18$lambda$17(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Landroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic e(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->buildCreditArtistSection$lambda$19$lambda$18$lambda$15(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Landroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic f(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;)Lcom/apple/android/music/common/t0;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->mediaEntityController_delegate$lambda$0(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;)Lcom/apple/android/music/common/t0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/l1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->buildModels$lambda$5$lambda$4(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/l1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getMediaEntityController()Lcom/apple/android/music/common/S0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->mediaEntityController$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/S0;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMetric()Lfb/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->metric$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lfb/f;

    .line 8
    .line 9
    return-object p0
.end method

.method private final goToStaticLyrics(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 6

    .line 1
    new-instance v2, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "lyrics_contentitem"

    .line 7
    .line 8
    invoke-virtual {v2, v0, p2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->H:Ljava/lang/String;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object p2, v1

    .line 22
    :goto_0
    invoke-virtual {v2, v0, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget-object p2, Lcom/apple/android/music/lyrics/StaticLyricsFragment;->M:Ljava/lang/String;

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    invoke-virtual {v2, p2, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 32
    .line 33
    instance-of p2, p0, Lcom/apple/android/music/common/MainContentActivity;

    .line 34
    .line 35
    if-eqz p2, :cond_2

    .line 36
    .line 37
    check-cast p0, Lcom/apple/android/music/common/MainContentActivity;

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainContentActivity;->b()Landroidx/navigation/fragment/NavHostFragment;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-eqz p0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    :cond_1
    const-string p0, "pageContext"

    .line 50
    .line 51
    invoke-virtual {v2, p0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    invoke-static {p1}, LHj/d;->b(Landroid/view/View;)LO4/w;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const/4 v3, 0x0

    .line 59
    const/4 v4, 0x0

    .line 60
    const v1, 0x7f0a0a4e

    .line 61
    .line 62
    .line 63
    const/16 v5, 0xc

    .line 64
    .line 65
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public static synthetic h(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->buildCreditArtistSection$lambda$19$lambda$18$lambda$13(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final mediaEntityController_delegate$lambda$0(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;)Lcom/apple/android/music/common/t0;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/common/t0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/common/t0;-><init>(Landroid/content/Context;Lp7/a;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method private static final metric_delegate$lambda$1(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;)Lfb/f;
    .locals 2

    .line 1
    new-instance v0, Lfb/f;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 4
    .line 5
    const-string v1, "context"

    .line 6
    .line 7
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method


# virtual methods
.method public buildModels(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 5

    const-string v0, "songCredits"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/apple/android/music/l1;

    invoke-direct {v0}, Lcom/apple/android/music/l1;-><init>()V

    .line 3
    const-string v1, "song-credits-page-header"

    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    move-result-object v1

    .line 5
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 6
    iput-object v1, v0, Lcom/apple/android/music/l1;->l:Ljava/lang/String;

    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    move-result-object v1

    .line 8
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 9
    iput-object v1, v0, Lcom/apple/android/music/l1;->x:Ljava/lang/String;

    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v1

    .line 11
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 12
    iput-object v1, v0, Lcom/apple/android/music/l1;->H:Ljava/lang/String;

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->createSubtitle(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)Ljava/lang/String;

    move-result-object v1

    .line 14
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 15
    iput-object v1, v0, Lcom/apple/android/music/l1;->L:Ljava/lang/String;

    const v1, 0x7f08078a

    .line 16
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 17
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 18
    iput-object v1, v0, Lcom/apple/android/music/l1;->y:Ljava/lang/Integer;

    .line 19
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/x;

    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/x;-><init>(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 20
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 21
    iput-object v1, v0, Lcom/apple/android/music/l1;->k:Lcom/apple/android/music/collection/mediaapi/fragment/x;

    .line 22
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHasLyrics()Ljava/lang/Boolean;

    move-result-object v0

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    const/4 v2, 0x0

    if-eqz v0, :cond_2

    .line 24
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 25
    invoke-direct {p0, v0}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->buildLyricsButton(Lcom/apple/android/music/model/CollectionItemView;)V

    goto :goto_1

    .line 26
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    :cond_2
    :goto_1
    if-eqz p2, :cond_3

    .line 27
    array-length v0, p2

    :goto_2
    if-ge v1, v0, :cond_3

    aget-object v3, p2, v1

    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-direct {p0, v3, v4}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->buildCreditArtistSection(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 29
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAudioTraits()Ljava/lang/Integer;

    move-result-object v2

    :cond_4
    invoke-direct {p0, v2}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->buildAudioTraitsSection(Ljava/lang/Integer;)V

    return-void
.end method

.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    check-cast p2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->buildModels(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    return-void
.end method

.method public final getViewController(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;
    .locals 1

    .line 1
    const-string p0, "ctx"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/common/t0;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/t0;-><init>(Landroid/content/Context;Lp7/a;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lcom/apple/android/music/common/t0;->W:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    return-object p0
.end method

.method public final onOptionSelectedToolbar(ILcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const v0, 0x7f0a007d

    .line 4
    .line 5
    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    new-instance p1, Landroid/os/Bundle;

    .line 9
    .line 10
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v0, "hide_song_credits"

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->getViewController(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Landroid/view/View;

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->context:Landroid/content/Context;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
    const/4 p0, 0x0

    .line 34
    invoke-interface {v0, p2, v1, p0, p1}, Lcom/apple/android/music/common/S0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public final showActionSheet(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Z)V
    .locals 2

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "filter"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;

    .line 12
    .line 13
    invoke-direct {v0, p2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-boolean v1, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->b:Z

    .line 18
    .line 19
    iput-object p3, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->c:LF9/a;

    .line 20
    .line 21
    iput-boolean p4, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->g:Z

    .line 22
    .line 23
    iput-object p2, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->e:Lcom/apple/android/music/model/CollectionItemView;

    .line 24
    .line 25
    const/4 p2, 0x1

    .line 26
    iput-boolean p2, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->i:Z

    .line 27
    .line 28
    iput-boolean p2, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->j:Z

    .line 29
    .line 30
    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->d1(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;)Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-direct {p0}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->getMediaEntityController()Lcom/apple/android/music/common/S0;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const-string p3, "null cannot be cast to non-null type com.apple.android.music.common.BaseViewController"

    .line 39
    .line 40
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    check-cast p0, Lcom/apple/android/music/common/r;

    .line 44
    .line 45
    iput-object p0, p2, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->c:Lcom/apple/android/music/common/r;

    .line 46
    .line 47
    invoke-virtual {p1}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    const-string p1, "actionsheet"

    .line 52
    .line 53
    invoke-virtual {p2, p0, p1}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method
