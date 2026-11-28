.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a%\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\"\u001a\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lkotlin/Function0;",
        "",
        "content",
        "WebContainerTheme",
        "(Loi/p;Lz0/n;I)V",
        "Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;",
        "uiStyle",
        "WebContainerViewTheme",
        "(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;Lz0/n;I)V",
        "Lz0/O0;",
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;",
        "LocalOriginalAMSUIKitTheme",
        "Lz0/O0;",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final LocalOriginalAMSUIKitTheme:Lz0/O0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/O0<",
            "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LBa/k0;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, LBa/k0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/T;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt;->LocalOriginalAMSUIKitTheme:Lz0/O0;

    .line 13
    .line 14
    return-void
.end method

.method private static final LocalOriginalAMSUIKitTheme$lambda$0()Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v1, "LocalOriginalAMSUIKitTheme not provided"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public static final WebContainerTheme(Loi/p;Lz0/n;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "content"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x31e22a77

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    and-int/lit8 v0, p2, 0x6

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v0, v1

    .line 27
    :goto_0
    or-int/2addr v0, p2

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v0, p2

    .line 30
    :goto_1
    and-int/lit8 v2, v0, 0x3

    .line 31
    .line 32
    if-ne v2, v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p1}, Lz0/q;->j()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 42
    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_3
    :goto_2
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt;->LocalOriginalAMSUIKitTheme:Lz0/O0;

    .line 46
    .line 47
    sget-object v2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 48
    .line 49
    const/4 v3, 0x6

    .line 50
    invoke-virtual {v2, p1, v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v1, v2}, Lz0/O0;->b(Ljava/lang/Object;)Lz0/P0;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    shl-int/lit8 v0, v0, 0x3

    .line 59
    .line 60
    and-int/lit8 v0, v0, 0x70

    .line 61
    .line 62
    const/16 v2, 0x8

    .line 63
    .line 64
    or-int/2addr v0, v2

    .line 65
    invoke-static {v1, p0, p1, v0}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 66
    .line 67
    .line 68
    :goto_3
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-eqz p1, :cond_4

    .line 73
    .line 74
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/i0;

    .line 75
    .line 76
    invoke-direct {v0, p2, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/i0;-><init>(ILoi/p;)V

    .line 77
    .line 78
    .line 79
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 80
    .line 81
    :cond_4
    return-void
.end method

.method private static final WebContainerTheme$lambda$1(Loi/p;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p2, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt;->WebContainerTheme(Loi/p;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static final WebContainerViewTheme(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;Lz0/n;I)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "uiStyle"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "content"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, -0x43a5ba39

    .line 12
    .line 13
    .line 14
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    and-int/lit8 p2, p3, 0x6

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    if-nez p2, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    invoke-virtual {v5, p2}, Lz0/q;->e(I)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    const/4 p2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move p2, v0

    .line 36
    :goto_0
    or-int/2addr p2, p3

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move p2, p3

    .line 39
    :goto_1
    and-int/lit8 v1, p3, 0x30

    .line 40
    .line 41
    if-nez v1, :cond_3

    .line 42
    .line 43
    invoke-virtual {v5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    const/16 v1, 0x20

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v1, 0x10

    .line 53
    .line 54
    :goto_2
    or-int/2addr p2, v1

    .line 55
    :cond_3
    and-int/lit8 v1, p2, 0x13

    .line 56
    .line 57
    const/16 v2, 0x12

    .line 58
    .line 59
    if-ne v1, v2, :cond_5

    .line 60
    .line 61
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_4

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 69
    .line 70
    .line 71
    goto :goto_5

    .line 72
    :cond_5
    :goto_3
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 73
    .line 74
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    aget v1, v1, v2

    .line 79
    .line 80
    const/4 v8, 0x0

    .line 81
    const/4 v2, 0x1

    .line 82
    const/4 v3, 0x3

    .line 83
    if-eq v1, v2, :cond_8

    .line 84
    .line 85
    const/4 v2, 0x6

    .line 86
    if-eq v1, v0, :cond_7

    .line 87
    .line 88
    if-ne v1, v3, :cond_6

    .line 89
    .line 90
    const v0, 0xee0372c

    .line 91
    .line 92
    .line 93
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    .line 94
    .line 95
    .line 96
    sget-object v1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->Companion:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion;

    .line 97
    .line 98
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 99
    .line 100
    invoke-virtual {v0, v5, v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getTintColor-0d7_KjU()J

    .line 105
    .line 106
    .line 107
    move-result-wide v3

    .line 108
    const/4 v7, 0x0

    .line 109
    const/4 v2, 0x1

    .line 110
    const/16 v6, 0x186

    .line 111
    .line 112
    invoke-virtual/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion;->default-iJQMabo(ZJLz0/n;II)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v5, v8}, Lz0/q;->Y(Z)V

    .line 117
    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_6
    const p0, 0xee00514

    .line 121
    .line 122
    .line 123
    invoke-static {p0, v5, v8}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    throw p0

    .line 128
    :cond_7
    const v0, 0xee01ced

    .line 129
    .line 130
    .line 131
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    .line 132
    .line 133
    .line 134
    sget-object v1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->Companion:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion;

    .line 135
    .line 136
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 137
    .line 138
    invoke-virtual {v0, v5, v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getTintColor-0d7_KjU()J

    .line 143
    .line 144
    .line 145
    move-result-wide v3

    .line 146
    const/4 v7, 0x0

    .line 147
    const/4 v2, 0x0

    .line 148
    const/16 v6, 0x186

    .line 149
    .line 150
    invoke-virtual/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion;->default-iJQMabo(ZJLz0/n;II)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-virtual {v5, v8}, Lz0/q;->Y(Z)V

    .line 155
    .line 156
    .line 157
    :goto_4
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->getLocalAMSUIKitColorScheme()Lz0/O0;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v1, v0}, Lz0/O0;->b(Ljava/lang/Object;)Lz0/P0;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    and-int/lit8 p2, p2, 0x70

    .line 166
    .line 167
    const/16 v1, 0x8

    .line 168
    .line 169
    or-int/2addr p2, v1

    .line 170
    invoke-static {v0, p1, v5, p2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 171
    .line 172
    .line 173
    :goto_5
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 174
    .line 175
    .line 176
    move-result-object p2

    .line 177
    if-eqz p2, :cond_9

    .line 178
    .line 179
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/h0;

    .line 180
    .line 181
    invoke-direct {v0, p0, p1, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/h0;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;I)V

    .line 182
    .line 183
    .line 184
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 185
    .line 186
    return-void

    .line 187
    :cond_8
    const v0, -0x32deaa25    # -1.691724E8f

    .line 188
    .line 189
    .line 190
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    .line 191
    .line 192
    .line 193
    shr-int/2addr p2, v3

    .line 194
    and-int/lit8 p2, p2, 0xe

    .line 195
    .line 196
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    invoke-interface {p1, v5, p2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v5, v8}, Lz0/q;->Y(Z)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    if-eqz p2, :cond_9

    .line 211
    .line 212
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/g0;

    .line 213
    .line 214
    invoke-direct {v0, p0, p1, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/g0;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;I)V

    .line 215
    .line 216
    .line 217
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 218
    .line 219
    :cond_9
    return-void
.end method

.method private static final WebContainerViewTheme$lambda$2(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p3, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt;->WebContainerViewTheme(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final WebContainerViewTheme$lambda$3(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p3, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt;->WebContainerViewTheme(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt;->WebContainerViewTheme$lambda$2(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Loi/p;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt;->WebContainerTheme$lambda$1(Loi/p;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c()Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt;->LocalOriginalAMSUIKitTheme$lambda$0()Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic d(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt;->WebContainerViewTheme$lambda$3(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
