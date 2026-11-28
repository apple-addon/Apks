.class public final enum Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/fragment/PlayerMainFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "l"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

.field public static final enum LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

.field public static final enum QUEUE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

.field public static final enum SONG:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;


# instance fields
.field private final mClz:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "+",
            "Lcom/apple/android/music/player/fragment/m;",
            ">;"
        }
    .end annotation
.end field

.field private final mTag:Ljava/lang/String;

.field private final mWidgetToResMap:Ljava/util/EnumMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/EnumMap<",
            "Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 2
    .line 3
    sget-object v4, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 4
    .line 5
    new-instance v1, Landroid/util/Pair;

    .line 6
    .line 7
    sget-object v6, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->COVER_ART_CONTAINER:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 8
    .line 9
    const v2, 0x7f1407e2

    .line 10
    .line 11
    .line 12
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-direct {v1, v6, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    new-instance v2, Landroid/util/Pair;

    .line 20
    .line 21
    sget-object v7, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->COVER_ART_IMAGE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 22
    .line 23
    const v3, 0x7f1407e3

    .line 24
    .line 25
    .line 26
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-direct {v2, v7, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Landroid/util/Pair;

    .line 34
    .line 35
    sget-object v8, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->VIDEO_SURFACE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 36
    .line 37
    const v5, 0x7f1407ed

    .line 38
    .line 39
    .line 40
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    invoke-direct {v3, v8, v5}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    filled-new-array {v1, v2, v3}, [Landroid/util/Pair;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    const-string v1, "SONG"

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    const-class v3, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 55
    .line 56
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;-><init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/String;[Landroid/util/Pair;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->SONG:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 60
    .line 61
    new-instance v9, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 62
    .line 63
    sget-object v13, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->h0:Ljava/lang/String;

    .line 64
    .line 65
    new-instance v1, Landroid/util/Pair;

    .line 66
    .line 67
    const v2, 0x7f14064b

    .line 68
    .line 69
    .line 70
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-direct {v1, v6, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    new-instance v2, Landroid/util/Pair;

    .line 78
    .line 79
    const v3, 0x7f14064c

    .line 80
    .line 81
    .line 82
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-direct {v2, v7, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    new-instance v3, Landroid/util/Pair;

    .line 90
    .line 91
    const v4, 0x7f140657

    .line 92
    .line 93
    .line 94
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-direct {v3, v8, v4}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    filled-new-array {v1, v2, v3}, [Landroid/util/Pair;

    .line 102
    .line 103
    .line 104
    move-result-object v14

    .line 105
    const-string v10, "LYRICS"

    .line 106
    .line 107
    const/4 v11, 0x1

    .line 108
    const-class v12, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 109
    .line 110
    invoke-direct/range {v9 .. v14}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;-><init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/String;[Landroid/util/Pair;)V

    .line 111
    .line 112
    .line 113
    sput-object v9, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 114
    .line 115
    new-instance v10, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 116
    .line 117
    sget-object v14, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->i0:Ljava/lang/String;

    .line 118
    .line 119
    new-instance v1, Landroid/util/Pair;

    .line 120
    .line 121
    const v2, 0x7f140841

    .line 122
    .line 123
    .line 124
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-direct {v1, v6, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    new-instance v2, Landroid/util/Pair;

    .line 132
    .line 133
    const v3, 0x7f140842

    .line 134
    .line 135
    .line 136
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    invoke-direct {v2, v7, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    new-instance v3, Landroid/util/Pair;

    .line 144
    .line 145
    const v4, 0x7f140846

    .line 146
    .line 147
    .line 148
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    invoke-direct {v3, v8, v4}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    filled-new-array {v1, v2, v3}, [Landroid/util/Pair;

    .line 156
    .line 157
    .line 158
    move-result-object v15

    .line 159
    const-string v11, "QUEUE"

    .line 160
    .line 161
    const/4 v12, 0x2

    .line 162
    const-class v13, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 163
    .line 164
    invoke-direct/range {v10 .. v15}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;-><init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/String;[Landroid/util/Pair;)V

    .line 165
    .line 166
    .line 167
    sput-object v10, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->QUEUE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 168
    .line 169
    filled-new-array {v0, v9, v10}, [Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    sput-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->$VALUES:[Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 174
    .line 175
    return-void
.end method

.method public varargs constructor <init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/String;[Landroid/util/Pair;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/apple/android/music/player/fragment/m;",
            ">;",
            "Ljava/lang/String;",
            "[",
            "Landroid/util/Pair<",
            "Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/EnumMap;

    .line 5
    .line 6
    const-class p2, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 7
    .line 8
    invoke-direct {p1, p2}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->mWidgetToResMap:Ljava/util/EnumMap;

    .line 12
    .line 13
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->mClz:Ljava/lang/Class;

    .line 14
    .line 15
    iput-object p4, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->mTag:Ljava/lang/String;

    .line 16
    .line 17
    array-length p1, p5

    .line 18
    const/4 p2, 0x0

    .line 19
    :goto_0
    if-ge p2, p1, :cond_0

    .line 20
    .line 21
    aget-object p3, p5, p2

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->mWidgetToResMap:Ljava/util/EnumMap;

    .line 24
    .line 25
    iget-object v0, p3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 28
    .line 29
    iget-object p3, p3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p3, Ljava/lang/Integer;

    .line 32
    .line 33
    invoke-virtual {p4, v0, p3}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    add-int/lit8 p2, p2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->$VALUES:[Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Lcom/apple/android/music/common/fragment/a;
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->mClz:Ljava/lang/Class;

    .line 2
    .line 3
    const-string v1, "newInstance"

    .line 4
    .line 5
    const-class v2, Landroid/os/Bundle;

    .line 6
    .line 7
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Landroid/os/Bundle;

    .line 16
    .line 17
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 18
    .line 19
    .line 20
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/apple/android/music/common/fragment/a;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    return-object v0

    .line 32
    :catch_0
    move-exception v0

    .line 33
    goto :goto_0

    .line 34
    :catch_1
    move-exception v0

    .line 35
    goto :goto_1

    .line 36
    :catch_2
    move-exception v0

    .line 37
    goto :goto_2

    .line 38
    :goto_0
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->mClz:Ljava/lang/Class;

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    new-instance p0, Ljava/lang/RuntimeException;

    .line 49
    .line 50
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :goto_1
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->mClz:Ljava/lang/Class;

    .line 57
    .line 58
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    new-instance p0, Ljava/lang/RuntimeException;

    .line 62
    .line 63
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    throw p0

    .line 67
    :goto_2
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 68
    .line 69
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->mClz:Ljava/lang/Class;

    .line 70
    .line 71
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    new-instance p0, Ljava/lang/RuntimeException;

    .line 75
    .line 76
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    throw p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->mTag:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->mWidgetToResMap:Ljava/util/EnumMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/EnumMap;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->mWidgetToResMap:Ljava/util/EnumMap;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Integer;

    .line 16
    .line 17
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 18
    .line 19
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method
