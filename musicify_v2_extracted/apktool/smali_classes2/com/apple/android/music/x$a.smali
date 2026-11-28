.class public final Lcom/apple/android/music/x$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/x;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/AppleMusicApplication;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/AppleMusicApplication;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/x$a;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Lcom/apple/android/music/storeapi/model/BagConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/BagConfig;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/x$a$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/x$a$a;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/x$a$a;->e:I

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
    iput v1, v0, Lcom/apple/android/music/x$a$a;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/x$a$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/x$a$a;-><init>(Lcom/apple/android/music/x$a;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/x$a$a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/x$a$a;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lcom/apple/android/music/x$a$a;->b:Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 37
    .line 38
    iget-object p0, v0, Lcom/apple/android/music/x$a$a;->a:Lcom/apple/android/music/x$a;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 56
    .line 57
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getExplicitBadgeTreatment()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    iget-object v2, p0, Lcom/apple/android/music/x$a;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 65
    .line 66
    iget-object v4, v2, Lcom/apple/android/music/AppleMusicApplication;->c:Ljava/lang/String;

    .line 67
    .line 68
    invoke-static {p2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    if-nez p2, :cond_3

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getExplicitBadgeTreatment()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    iput-object p2, v2, Lcom/apple/android/music/AppleMusicApplication;->c:Ljava/lang/String;

    .line 79
    .line 80
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lcom/apple/android/music/utils/i;->q()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    :cond_3
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->isEnhancedAudioEnabled()Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    invoke-virtual {p2, v2}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setEnhancedAudioEnabled(Z)V

    .line 95
    .line 96
    .line 97
    sget-object p2, Lja/i0;->a:Lja/i0;

    .line 98
    .line 99
    iput-object p0, v0, Lcom/apple/android/music/x$a$a;->a:Lcom/apple/android/music/x$a;

    .line 100
    .line 101
    iput-object p1, v0, Lcom/apple/android/music/x$a$a;->b:Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 102
    .line 103
    iput v3, v0, Lcom/apple/android/music/x$a$a;->e:I

    .line 104
    .line 105
    invoke-static {}, Lja/i0;->h()Lja/E0;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 110
    .line 111
    sget-object v3, Lja/i0;->g:LO2/e$a;

    .line 112
    .line 113
    invoke-virtual {p2, v3, v2, v0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    if-ne p2, v1, :cond_4

    .line 118
    .line 119
    return-object v1

    .line 120
    :cond_4
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    .line 121
    .line 122
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    if-nez p2, :cond_7

    .line 127
    .line 128
    iget-object p0, p0, Lcom/apple/android/music/x$a;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 129
    .line 130
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 131
    .line 132
    if-nez p1, :cond_5

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getLyricsTranslationsEnabledByDefault()Z

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    invoke-static {p0}, Lja/i0;->n(Z)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getLyricsTransliterationsEnabledByDefault()Z

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    invoke-static {p0}, Lja/i0;->m(Z)V

    .line 147
    .line 148
    .line 149
    :try_start_0
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getLyricsLargerTextDefaultSetting()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    if-nez p0, :cond_6

    .line 154
    .line 155
    const-string p0, ""

    .line 156
    .line 157
    :cond_6
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    const-string p2, "getDefault(...)"

    .line 162
    .line 163
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0, p1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    const-string p1, "toUpperCase(...)"

    .line 171
    .line 172
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-static {p0}, Lcom/apple/android/music/player/O;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/player/O;

    .line 176
    .line 177
    .line 178
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 179
    goto :goto_2

    .line 180
    :catch_0
    sget-object p0, Lcom/apple/android/music/player/O;->LYRICS:Lcom/apple/android/music/player/O;

    .line 181
    .line 182
    :goto_2
    if-eqz p0, :cond_7

    .line 183
    .line 184
    invoke-static {p0}, Lja/i0;->k(Lcom/apple/android/music/player/O;)V

    .line 185
    .line 186
    .line 187
    :cond_7
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 188
    .line 189
    return-object p0
.end method

.method public final bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/x$a;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
