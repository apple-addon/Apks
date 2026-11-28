.class public final Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;,
        Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$c;,
        Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;,
        Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u0000 52\u00020\u0001:\u0003678B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001e\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00082\u0006\u0010\u0013\u001a\u00020\u000cH\u0082@\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0082@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001a\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001a\u00a2\u0006\u0004\u0008 \u0010\u001fR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&R\u001a\u0010(\u001a\u00020\'8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008*\u0010+R\u001a\u0010.\u001a\u0008\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u001d\u00101\u001a\u0008\u0012\u0004\u0012\u00020-008\u0006\u00a2\u0006\u000c\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104\u00a8\u00069"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "Landroidx/lifecycle/SavedStateHandle;",
        "savedStateHandle",
        "<init>",
        "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V",
        "",
        "LSa/Q;",
        "buildOptions",
        "()Ljava/util/List;",
        "Lcom/apple/android/music/playback/model/AudioQuality;",
        "initialSelection",
        "()Lcom/apple/android/music/playback/model/AudioQuality;",
        "",
        "name",
        "parseQuality",
        "(Ljava/lang/String;)Lcom/apple/android/music/playback/model/AudioQuality;",
        "quality",
        "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;",
        "confirmationsFor",
        "(Lcom/apple/android/music/playback/model/AudioQuality;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "isDownloadingOnCellular",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "applyQuality",
        "(Lcom/apple/android/music/playback/model/AudioQuality;)V",
        "onQualitySelected",
        "onConfirmationAccepted",
        "()V",
        "onConfirmationDismissed",
        "Lja/E0;",
        "settingsManager",
        "Lja/E0;",
        "Lcom/apple/android/music/settings2/model/a;",
        "audioType",
        "Lcom/apple/android/music/settings2/model/a;",
        "",
        "screenTitleRes",
        "I",
        "getScreenTitleRes",
        "()I",
        "LQj/j0;",
        "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;",
        "_state",
        "LQj/j0;",
        "LQj/x0;",
        "state",
        "LQj/x0;",
        "getState",
        "()LQj/x0;",
        "Companion",
        "d",
        "b",
        "c",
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

.field public static final Companion:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$c;

.field private static final HIGH_RES_DOWNLOAD_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

.field private static final HIGH_RES_HARDWARE_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

.field private static final HIGH_RES_STREAMING_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

.field private static final LOSSLESS_DOWNLOAD_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

.field private static final LOSSLESS_STREAMING_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

.field private static final optionLabels:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/apple/android/music/playback/model/AudioQuality;",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field


# instance fields
.field private final _state:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;",
            ">;"
        }
    .end annotation
.end field

.field private final audioType:Lcom/apple/android/music/settings2/model/a;

.field private final screenTitleRes:I

.field private final settingsManager:Lja/E0;

.field private final state:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->Companion:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$c;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_EFFICIENCY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 9
    .line 10
    const v1, 0x7f140991

    .line 11
    .line 12
    .line 13
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const v2, 0x7f140990

    .line 18
    .line 19
    .line 20
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    new-instance v3, Lkotlin/Pair;

    .line 25
    .line 26
    invoke-direct {v3, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    new-instance v1, Lkotlin/Pair;

    .line 30
    .line 31
    invoke-direct {v1, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 35
    .line 36
    const v2, 0x7f140993

    .line 37
    .line 38
    .line 39
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const v3, 0x7f140992

    .line 44
    .line 45
    .line 46
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    new-instance v4, Lkotlin/Pair;

    .line 51
    .line 52
    invoke-direct {v4, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    new-instance v2, Lkotlin/Pair;

    .line 56
    .line 57
    invoke-direct {v2, v0, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 61
    .line 62
    const v3, 0x7f14099f

    .line 63
    .line 64
    .line 65
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    const v4, 0x7f14099e

    .line 70
    .line 71
    .line 72
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    new-instance v5, Lkotlin/Pair;

    .line 77
    .line 78
    invoke-direct {v5, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    new-instance v3, Lkotlin/Pair;

    .line 82
    .line 83
    invoke-direct {v3, v0, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_RES_LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 87
    .line 88
    const v4, 0x7f14099a

    .line 89
    .line 90
    .line 91
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    const v5, 0x7f140997

    .line 96
    .line 97
    .line 98
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    new-instance v6, Lkotlin/Pair;

    .line 103
    .line 104
    invoke-direct {v6, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    new-instance v4, Lkotlin/Pair;

    .line 108
    .line 109
    invoke-direct {v4, v0, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    filled-new-array {v1, v2, v3, v4}, [Lkotlin/Pair;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    sput-object v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->optionLabels:Ljava/util/Map;

    .line 121
    .line 122
    new-instance v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 123
    .line 124
    const v1, 0x7f14099b

    .line 125
    .line 126
    .line 127
    const v2, 0x7f14099c

    .line 128
    .line 129
    .line 130
    const v3, 0x7f14099d

    .line 131
    .line 132
    .line 133
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;-><init>(III)V

    .line 134
    .line 135
    .line 136
    sput-object v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->LOSSLESS_STREAMING_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 137
    .line 138
    new-instance v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 139
    .line 140
    const v1, 0x7f140963

    .line 141
    .line 142
    .line 143
    const v2, 0x7f140964

    .line 144
    .line 145
    .line 146
    const v3, 0x7f140965

    .line 147
    .line 148
    .line 149
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;-><init>(III)V

    .line 150
    .line 151
    .line 152
    sput-object v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->LOSSLESS_DOWNLOAD_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 153
    .line 154
    new-instance v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 155
    .line 156
    const v1, 0x7f140994

    .line 157
    .line 158
    .line 159
    const v2, 0x7f140995

    .line 160
    .line 161
    .line 162
    const v3, 0x7f140996

    .line 163
    .line 164
    .line 165
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;-><init>(III)V

    .line 166
    .line 167
    .line 168
    sput-object v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->HIGH_RES_STREAMING_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 169
    .line 170
    new-instance v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 171
    .line 172
    const v1, 0x7f140998

    .line 173
    .line 174
    .line 175
    const v2, 0x7f1407a7

    .line 176
    .line 177
    .line 178
    const v3, 0x7f140999

    .line 179
    .line 180
    .line 181
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;-><init>(III)V

    .line 182
    .line 183
    .line 184
    sput-object v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->HIGH_RES_HARDWARE_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 185
    .line 186
    new-instance v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 187
    .line 188
    const v1, 0x7f140960

    .line 189
    .line 190
    .line 191
    const v2, 0x7f140961

    .line 192
    .line 193
    .line 194
    const v3, 0x7f140962

    .line 195
    .line 196
    .line 197
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;-><init>(III)V

    .line 198
    .line 199
    .line 200
    sput-object v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->HIGH_RES_DOWNLOAD_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 201
    .line 202
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V
    .locals 12

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "savedStateHandle"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 12
    .line 13
    .line 14
    check-cast p1, Lcom/apple/android/music/AppleMusicApplication;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->settingsManager:Lja/E0;

    .line 21
    .line 22
    sget-object p1, Lcom/apple/android/music/settings2/model/a;->Companion:Lcom/apple/android/music/settings2/model/a$a;

    .line 23
    .line 24
    const-string v0, "audio_type"

    .line 25
    .line 26
    invoke-virtual {p2, v0}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    check-cast p2, Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lcom/apple/android/music/settings2/model/a;->a()Lhi/a;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    const/4 v1, 0x0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    move-object v2, v0

    .line 55
    check-cast v2, Lcom/apple/android/music/settings2/model/a;

    .line 56
    .line 57
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-static {v2, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_0

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    move-object v0, v1

    .line 69
    :goto_0
    check-cast v0, Lcom/apple/android/music/settings2/model/a;

    .line 70
    .line 71
    if-nez v0, :cond_2

    .line 72
    .line 73
    sget-object v0, Lcom/apple/android/music/settings2/model/a;->CELLULAR:Lcom/apple/android/music/settings2/model/a;

    .line 74
    .line 75
    :cond_2
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->audioType:Lcom/apple/android/music/settings2/model/a;

    .line 76
    .line 77
    sget-object p1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$e;->a:[I

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    aget p2, p1, p2

    .line 84
    .line 85
    const/4 v2, 0x3

    .line 86
    const/4 v3, 0x2

    .line 87
    const/4 v4, 0x1

    .line 88
    if-eq p2, v4, :cond_5

    .line 89
    .line 90
    if-eq p2, v3, :cond_4

    .line 91
    .line 92
    if-ne p2, v2, :cond_3

    .line 93
    .line 94
    const p2, 0x7f140967

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_3
    new-instance p0, Lai/n;

    .line 99
    .line 100
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 101
    .line 102
    .line 103
    throw p0

    .line 104
    :cond_4
    const p2, 0x7f1409a3

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_5
    const p2, 0x7f14094a

    .line 109
    .line 110
    .line 111
    :goto_1
    iput p2, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->screenTitleRes:I

    .line 112
    .line 113
    new-instance v5, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 114
    .line 115
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->buildOptions()Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->initialSelection()Lcom/apple/android/music/playback/model/AudioQuality;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    aget p1, p1, p2

    .line 128
    .line 129
    if-eq p1, v4, :cond_8

    .line 130
    .line 131
    if-eq p1, v3, :cond_7

    .line 132
    .line 133
    if-ne p1, v2, :cond_6

    .line 134
    .line 135
    const p1, 0x7f14093d

    .line 136
    .line 137
    .line 138
    :goto_2
    move v8, p1

    .line 139
    goto :goto_3

    .line 140
    :cond_6
    new-instance p0, Lai/n;

    .line 141
    .line 142
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 143
    .line 144
    .line 145
    throw p0

    .line 146
    :cond_7
    const p1, 0x7f14093e

    .line 147
    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_8
    const p1, 0x7f14093b

    .line 151
    .line 152
    .line 153
    goto :goto_2

    .line 154
    :goto_3
    sget-object p1, Lcom/apple/android/music/settings2/model/a;->CELLULAR:Lcom/apple/android/music/settings2/model/a;

    .line 155
    .line 156
    if-ne v0, p1, :cond_a

    .line 157
    .line 158
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-virtual {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isLosslessEnabled()Z

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    if-eqz p1, :cond_9

    .line 167
    .line 168
    goto :goto_4

    .line 169
    :cond_9
    const/4 v4, 0x0

    .line 170
    :cond_a
    :goto_4
    move v9, v4

    .line 171
    sget-object v11, Lbi/x;->a:Lbi/x;

    .line 172
    .line 173
    const/4 v10, 0x0

    .line 174
    invoke-direct/range {v5 .. v11}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;-><init>(Ljava/util/List;Lcom/apple/android/music/playback/model/AudioQuality;IZLcom/apple/android/music/playback/model/AudioQuality;Ljava/util/List;)V

    .line 175
    .line 176
    .line 177
    invoke-static {v5}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->_state:LQj/j0;

    .line 182
    .line 183
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->state:LQj/x0;

    .line 188
    .line 189
    sget-object p1, Lcom/apple/android/music/settings2/model/a;->DOWNLOAD:Lcom/apple/android/music/settings2/model/a;

    .line 190
    .line 191
    if-ne v0, p1, :cond_b

    .line 192
    .line 193
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    new-instance p2, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$a;

    .line 198
    .line 199
    invoke-direct {p2, p0, v1}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$a;-><init>(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 200
    .line 201
    .line 202
    invoke-static {p1, v1, v1, p2, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 203
    .line 204
    .line 205
    :cond_b
    return-void
.end method

.method public static final synthetic access$applyQuality(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;Lcom/apple/android/music/playback/model/AudioQuality;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->applyQuality(Lcom/apple/android/music/playback/model/AudioQuality;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$confirmationsFor(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;Lcom/apple/android/music/playback/model/AudioQuality;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->confirmationsFor(Lcom/apple/android/music/playback/model/AudioQuality;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getSettingsManager$p(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;)Lja/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->settingsManager:Lja/E0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_state$p(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isDownloadingOnCellular(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->isDownloadingOnCellular(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$parseQuality(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;Ljava/lang/String;)Lcom/apple/android/music/playback/model/AudioQuality;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->parseQuality(Ljava/lang/String;)Lcom/apple/android/music/playback/model/AudioQuality;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final applyQuality(Lcom/apple/android/music/playback/model/AudioQuality;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->audioType:Lcom/apple/android/music/settings2/model/a;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$e;->a:[I

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    aget v0, v1, v0

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, Lja/u0;->a:Lja/u0;

    .line 25
    .line 26
    const-string v1, "value"

    .line 27
    .line 28
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sget-object v1, Lja/u0;->a:Lja/u0;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lja/u0;->j()Lja/E0;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    sget-object v2, Lja/u0;->c:LO2/e$a;

    .line 41
    .line 42
    invoke-virtual {v1, v2, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance p0, Lai/n;

    .line 47
    .line 48
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setWifiAudioQuality(Lcom/apple/android/music/playback/model/AudioQuality;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setCellularAudioQuality(Lcom/apple/android/music/playback/model/AudioQuality;)V

    .line 65
    .line 66
    .line 67
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->_state:LQj/j0;

    .line 68
    .line 69
    :cond_3
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    move-object v1, v0

    .line 74
    check-cast v1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 75
    .line 76
    const/16 v2, 0x3d

    .line 77
    .line 78
    const/4 v3, 0x0

    .line 79
    invoke-static {v1, p1, v3, v3, v2}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;->a(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;Lcom/apple/android/music/playback/model/AudioQuality;Lcom/apple/android/music/playback/model/AudioQuality;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_3

    .line 88
    .line 89
    return-void
.end method

.method private final buildOptions()Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LSa/Q;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->audioType:Lcom/apple/android/music/settings2/model/a;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$e;->a:[I

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    aget v0, v1, v0

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 21
    .line 22
    sget-object v1, Lcom/apple/android/music/playback/model/AudioQuality;->LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 23
    .line 24
    sget-object v2, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_RES_LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 25
    .line 26
    filled-new-array {v0, v1, v2}, [Lcom/apple/android/music/playback/model/AudioQuality;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    new-instance p0, Lai/n;

    .line 36
    .line 37
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 38
    .line 39
    .line 40
    throw p0

    .line 41
    :cond_1
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 42
    .line 43
    sget-object v1, Lcom/apple/android/music/playback/model/AudioQuality;->LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 44
    .line 45
    sget-object v2, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_RES_LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 46
    .line 47
    filled-new-array {v0, v1, v2}, [Lcom/apple/android/music/playback/model/AudioQuality;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isLosslessEnabled()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_EFFICIENCY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 67
    .line 68
    sget-object v1, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 69
    .line 70
    sget-object v2, Lcom/apple/android/music/playback/model/AudioQuality;->LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 71
    .line 72
    sget-object v3, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_RES_LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 73
    .line 74
    filled-new-array {v0, v1, v2, v3}, [Lcom/apple/android/music/playback/model/AudioQuality;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    goto :goto_0

    .line 83
    :cond_3
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_EFFICIENCY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 84
    .line 85
    sget-object v1, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 86
    .line 87
    filled-new-array {v0, v1}, [Lcom/apple/android/music/playback/model/AudioQuality;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    :goto_0
    check-cast v0, Ljava/lang/Iterable;

    .line 96
    .line 97
    new-instance v1, Ljava/util/ArrayList;

    .line 98
    .line 99
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    :cond_4
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_6

    .line 111
    .line 112
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    check-cast v2, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 117
    .line 118
    sget-object v3, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->optionLabels:Ljava/util/Map;

    .line 119
    .line 120
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    check-cast v3, Lkotlin/Pair;

    .line 125
    .line 126
    if-eqz v3, :cond_5

    .line 127
    .line 128
    invoke-virtual {v3}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    check-cast v4, Ljava/lang/Number;

    .line 133
    .line 134
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    invoke-virtual {v3}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    check-cast v3, Ljava/lang/Number;

    .line 143
    .line 144
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    new-instance v5, LSa/Q;

    .line 149
    .line 150
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    invoke-virtual {v6}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    invoke-virtual {v6, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    const-string v6, "getString(...)"

    .line 163
    .line 164
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    invoke-virtual {v6}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    invoke-virtual {v6, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    invoke-direct {v5, v2, v4, v3}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_5
    const/4 v5, 0x0

    .line 184
    :goto_2
    if-eqz v5, :cond_4

    .line 185
    .line 186
    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    goto :goto_1

    .line 190
    :cond_6
    return-object v1
.end method

.method private final confirmationsFor(Lcom/apple/android/music/playback/model/AudioQuality;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/model/AudioQuality;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$f;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$f;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$f;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$f;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$f;-><init>(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$f;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$f;->c:I

    .line 30
    .line 31
    sget-object v3, Lbi/x;->a:Lbi/x;

    .line 32
    .line 33
    const/4 v4, 0x2

    .line 34
    const/4 v5, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v5, :cond_2

    .line 38
    .line 39
    if-ne v2, v4, :cond_1

    .line 40
    .line 41
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget-object p2, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$e;->b:[I

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    aget p1, p2, p1

    .line 67
    .line 68
    if-eq p1, v5, :cond_8

    .line 69
    .line 70
    if-eq p1, v4, :cond_4

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->audioType:Lcom/apple/android/music/settings2/model/a;

    .line 74
    .line 75
    sget-object p2, Lcom/apple/android/music/settings2/model/a;->CELLULAR:Lcom/apple/android/music/settings2/model/a;

    .line 76
    .line 77
    if-ne p1, p2, :cond_5

    .line 78
    .line 79
    sget-object p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->HIGH_RES_STREAMING_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 80
    .line 81
    sget-object p1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->HIGH_RES_HARDWARE_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 82
    .line 83
    filled-new-array {p0, p1}, [Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :cond_5
    sget-object p2, Lcom/apple/android/music/settings2/model/a;->WIFI:Lcom/apple/android/music/settings2/model/a;

    .line 93
    .line 94
    if-ne p1, p2, :cond_6

    .line 95
    .line 96
    sget-object p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->HIGH_RES_HARDWARE_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 97
    .line 98
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    return-object p0

    .line 103
    :cond_6
    sget-object p2, Lcom/apple/android/music/settings2/model/a;->DOWNLOAD:Lcom/apple/android/music/settings2/model/a;

    .line 104
    .line 105
    if-ne p1, p2, :cond_b

    .line 106
    .line 107
    iput v4, v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$f;->c:I

    .line 108
    .line 109
    invoke-direct {p0, v0}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->isDownloadingOnCellular(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    if-ne p2, v1, :cond_7

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_7
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    .line 117
    .line 118
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    if-eqz p0, :cond_b

    .line 123
    .line 124
    sget-object p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->HIGH_RES_DOWNLOAD_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 125
    .line 126
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    return-object p0

    .line 131
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->audioType:Lcom/apple/android/music/settings2/model/a;

    .line 132
    .line 133
    sget-object p2, Lcom/apple/android/music/settings2/model/a;->CELLULAR:Lcom/apple/android/music/settings2/model/a;

    .line 134
    .line 135
    if-ne p1, p2, :cond_9

    .line 136
    .line 137
    sget-object p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->LOSSLESS_STREAMING_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 138
    .line 139
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    return-object p0

    .line 144
    :cond_9
    sget-object p2, Lcom/apple/android/music/settings2/model/a;->DOWNLOAD:Lcom/apple/android/music/settings2/model/a;

    .line 145
    .line 146
    if-ne p1, p2, :cond_b

    .line 147
    .line 148
    iput v5, v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$f;->c:I

    .line 149
    .line 150
    invoke-direct {p0, v0}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->isDownloadingOnCellular(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    if-ne p2, v1, :cond_a

    .line 155
    .line 156
    :goto_2
    return-object v1

    .line 157
    :cond_a
    :goto_3
    check-cast p2, Ljava/lang/Boolean;

    .line 158
    .line 159
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 160
    .line 161
    .line 162
    move-result p0

    .line 163
    if-eqz p0, :cond_b

    .line 164
    .line 165
    sget-object p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->LOSSLESS_DOWNLOAD_CONFIRMATION:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 166
    .line 167
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    return-object p0

    .line 172
    :cond_b
    :goto_4
    return-object v3
.end method

.method private final initialSelection()Lcom/apple/android/music/playback/model/AudioQuality;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->audioType:Lcom/apple/android/music/settings2/model/a;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$e;->a:[I

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    aget v0, v1, v0

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    sget-object v0, Lja/u0;->a:Lja/u0;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    sget-object v0, Lja/u0;->d:Ljava/lang/String;

    .line 26
    .line 27
    invoke-direct {p0, v0}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->parseQuality(Ljava/lang/String;)Lcom/apple/android/music/playback/model/AudioQuality;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    new-instance p0, Lai/n;

    .line 33
    .line 34
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getWifiAudioQuality()Lcom/apple/android/music/playback/model/AudioQuality;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    const-string v0, "getWifiAudioQuality(...)"

    .line 47
    .line 48
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_2
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getCellularAudioQuality()Lcom/apple/android/music/playback/model/AudioQuality;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const-string v0, "getCellularAudioQuality(...)"

    .line 61
    .line 62
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return-object p0
.end method

.method private final isDownloadingOnCellular(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object p0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$g;

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v0, v1, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0, v0, p1}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private final parseQuality(Ljava/lang/String;)Lcom/apple/android/music/playback/model/AudioQuality;
    .locals 1

    .line 1
    :try_start_0
    invoke-static {p1}, Lcom/apple/android/music/playback/model/AudioQuality;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/playback/model/AudioQuality;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    goto :goto_0

    .line 6
    :catchall_0
    move-exception p0

    .line 7
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :goto_0
    sget-object p1, Lcom/apple/android/music/playback/model/AudioQuality;->LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 12
    .line 13
    instance-of v0, p0, Lai/q$a;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    move-object p0, p1

    .line 18
    :cond_0
    check-cast p0, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 19
    .line 20
    return-object p0
.end method


# virtual methods
.method public final getScreenTitleRes()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->screenTitleRes:I

    .line 2
    .line 3
    return p0
.end method

.method public final getState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->state:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onConfirmationAccepted()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;->f:Ljava/util/List;

    .line 10
    .line 11
    check-cast v0, Ljava/lang/Iterable;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-static {v0, v1}, Lbi/v;->V(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    move-object v1, v0

    .line 19
    check-cast v1, Ljava/util/Collection;

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x0

    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->_state:LQj/j0;

    .line 29
    .line 30
    :cond_0
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    move-object v3, p0

    .line 35
    check-cast v3, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 36
    .line 37
    const/16 v4, 0x1f

    .line 38
    .line 39
    invoke-static {v3, v2, v2, v0, v4}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;->a(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;Lcom/apple/android/music/playback/model/AudioQuality;Lcom/apple/android/music/playback/model/AudioQuality;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-interface {v1, p0, v3}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->_state:LQj/j0;

    .line 51
    .line 52
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 57
    .line 58
    iget-object v0, v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;->e:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 59
    .line 60
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->_state:LQj/j0;

    .line 61
    .line 62
    :cond_2
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    move-object v4, v3

    .line 67
    check-cast v4, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 68
    .line 69
    sget-object v5, Lbi/x;->a:Lbi/x;

    .line 70
    .line 71
    const/16 v6, 0xf

    .line 72
    .line 73
    invoke-static {v4, v2, v2, v5, v6}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;->a(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;Lcom/apple/android/music/playback/model/AudioQuality;Lcom/apple/android/music/playback/model/AudioQuality;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-interface {v1, v3, v4}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_2

    .line 82
    .line 83
    if-eqz v0, :cond_3

    .line 84
    .line 85
    invoke-direct {p0, v0}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->applyQuality(Lcom/apple/android/music/playback/model/AudioQuality;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    :goto_0
    return-void
.end method

.method public final onConfirmationDismissed()V
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 9
    .line 10
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 11
    .line 12
    const/16 v3, 0xf

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-static {v1, v4, v4, v2, v3}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;->a(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;Lcom/apple/android/music/playback/model/AudioQuality;Lcom/apple/android/music/playback/model/AudioQuality;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    return-void
.end method

.method public final onQualitySelected(Lcom/apple/android/music/playback/model/AudioQuality;)V
    .locals 3

    .line 1
    const-string v0, "quality"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->_state:LQj/j0;

    .line 7
    .line 8
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;->b:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 15
    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;-><init>(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;Lcom/apple/android/music/playback/model/AudioQuality;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x3

    .line 30
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    return-void
.end method
