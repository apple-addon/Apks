.class public final Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u000f\u00b2\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000c\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\t\u001a\u00020\u00088\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u000b\u001a\u00020\n8\n@\nX\u008a\u008e\u0002\u00b2\u0006\u0014\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "d",
        "",
        "description",
        "title",
        "LV0/y;",
        "firstTrackColor",
        "",
        "saveClicked",
        "",
        "Ln7/a$a;",
        "coversData",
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
.field public static final g:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lz0/C0;

.field public final b:Lai/t;

.field public final c:F

.field public d:LSb/s1;

.field public final e:Ljava/lang/String;

.field public final f:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v1, "pageType"

    .line 4
    .line 5
    const-string v2, "MetadataEditor"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    filled-new-array {v0}, [Lkotlin/Pair;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    .line 6
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->a:Lz0/C0;

    .line 11
    .line 12
    new-instance v0, LAa/f;

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    invoke-direct {v0, p0, v1}, LAa/f;-><init>(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->b:Lai/t;

    .line 23
    .line 24
    const/16 v0, 0xb4

    .line 25
    .line 26
    int-to-float v0, v0

    .line 27
    iput v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->c:F

    .line 28
    .line 29
    const-string v0, "save_in_progress"

    .line 30
    .line 31
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->e:Ljava/lang/String;

    .line 32
    .line 33
    const-string v0, "is_edit_fragment_present"

    .line 34
    .line 35
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->f:Ljava/lang/String;

    .line 36
    .line 37
    return-void
.end method

.method public static final w1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Ljava/lang/String;Ljava/lang/String;Lz0/t0;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistSession()LJ9/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v1, LJ6/f$a;->PLAYLIST_ARTWORK_URL:LJ6/f$a;

    .line 14
    .line 15
    invoke-interface {v0, v1, p1}, LJ9/a;->setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->onSavePlaylist(Ljava/lang/String;)LNj/r0;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1}, LNj/r0;->isActive()Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-interface {p3, p2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    new-instance p2, LR4/i;

    .line 38
    .line 39
    const/4 p3, 0x4

    .line 40
    invoke-direct {p2, p0, p3}, LR4/i;-><init>(Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, p2}, LNj/r0;->G(Loi/l;)LNj/a0;

    .line 44
    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 8

    .line 1
    const p2, 0x2caf5db7

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const p2, -0x3be8fbe4

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 18
    .line 19
    if-ne p2, v0, :cond_0

    .line 20
    .line 21
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-interface {p1, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    move-object v2, p2

    .line 31
    check-cast v2, Lz0/t0;

    .line 32
    .line 33
    const p2, -0x3be8f409

    .line 34
    .line 35
    .line 36
    invoke-static {p1, p2}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    if-ne p2, v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getNewDescription()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    if-nez p2, :cond_1

    .line 51
    .line 52
    const-string p2, ""

    .line 53
    .line 54
    :cond_1
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-interface {p1, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    move-object v5, p2

    .line 62
    check-cast v5, Lz0/t0;

    .line 63
    .line 64
    invoke-interface {p1}, Lz0/n;->J()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getTitleToShow()LQj/x0;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-static {p2, p1}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getFirstTrackColor()LQj/x0;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-static {p2, p1}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    const v3, -0x3be8d726

    .line 94
    .line 95
    .line 96
    invoke-interface {p1, v3}, Lz0/n;->P(I)V

    .line 97
    .line 98
    .line 99
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    if-ne v3, v0, :cond_3

    .line 104
    .line 105
    new-instance v3, LSa/D;

    .line 106
    .line 107
    const/4 v6, 0x2

    .line 108
    invoke-direct {v3, v6}, LSa/D;-><init>(I)V

    .line 109
    .line 110
    .line 111
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_3
    check-cast v3, Loi/l;

    .line 115
    .line 116
    invoke-interface {p1}, Lz0/n;->J()V

    .line 117
    .line 118
    .line 119
    invoke-static {v1, v3, p1}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 120
    .line 121
    .line 122
    const v1, -0x3be8b2e8

    .line 123
    .line 124
    .line 125
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 126
    .line 127
    .line 128
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    if-ne v1, v0, :cond_4

    .line 133
    .line 134
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->a:Lz0/C0;

    .line 135
    .line 136
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    :cond_4
    move-object v6, v1

    .line 140
    check-cast v6, Lz0/t0;

    .line 141
    .line 142
    invoke-interface {p1}, Lz0/n;->J()V

    .line 143
    .line 144
    .line 145
    const v1, -0x3be8a7c1

    .line 146
    .line 147
    .line 148
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 149
    .line 150
    .line 151
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    if-nez v1, :cond_5

    .line 160
    .line 161
    if-ne v3, v0, :cond_6

    .line 162
    .line 163
    :cond_5
    new-instance v3, LF7/l;

    .line 164
    .line 165
    const/4 v1, 0x4

    .line 166
    invoke-direct {v3, p0, v1}, LF7/l;-><init>(Ljava/lang/Object;I)V

    .line 167
    .line 168
    .line 169
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    :cond_6
    move-object v7, v3

    .line 173
    check-cast v7, Loi/a;

    .line 174
    .line 175
    invoke-interface {p1}, Lz0/n;->J()V

    .line 176
    .line 177
    .line 178
    const v1, -0x3be89fd3

    .line 179
    .line 180
    .line 181
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 182
    .line 183
    .line 184
    invoke-interface {p1, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    if-nez v1, :cond_7

    .line 193
    .line 194
    if-ne v3, v0, :cond_8

    .line 195
    .line 196
    :cond_7
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$a;

    .line 197
    .line 198
    invoke-direct {v3, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$a;-><init>(Lz0/t0;)V

    .line 199
    .line 200
    .line 201
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    :cond_8
    move-object p2, v3

    .line 205
    check-cast p2, Loi/a;

    .line 206
    .line 207
    invoke-interface {p1}, Lz0/n;->J()V

    .line 208
    .line 209
    .line 210
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$b;

    .line 211
    .line 212
    move-object v3, p0

    .line 213
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$b;-><init>(Lz0/t0;Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Lz0/t0;Lz0/t0;Lz0/t0;)V

    .line 214
    .line 215
    .line 216
    const p0, -0x25be0b6f

    .line 217
    .line 218
    .line 219
    const/4 v0, 0x1

    .line 220
    invoke-static {p0, v0, v1, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    const/16 v0, 0x180

    .line 225
    .line 226
    invoke-static {v7, p2, p0, p1, v0}, LUa/X;->b(Loi/a;Loi/a;LH0/h;Lz0/n;I)V

    .line 227
    .line 228
    .line 229
    invoke-interface {p1}, Lz0/n;->J()V

    .line 230
    .line 231
    .line 232
    return-void
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getMetricsPageId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "MetadataEditor"

    .line 2
    .line 3
    return-object p0
.end method

.method public final isDarkTheme(Lz0/n;I)Z
    .locals 0

    .line 1
    const p0, 0x3f2d4bcc

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1}, Lz0/n;->J()V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0
.end method

.method public final onBackPressed()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->y1(Ljava/lang/Boolean;)V

    .line 3
    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 7

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f140490

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    new-instance v3, LK/n1;

    .line 12
    .line 13
    const/4 p1, 0x3

    .line 14
    invoke-direct {v3, p0, p1}, LK/n1;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    const-string v1, "temp_playlist_image_upload.png"

    .line 20
    .line 21
    const/16 v6, 0x18

    .line 22
    .line 23
    move-object v0, p0

    .line 24
    invoke-static/range {v0 .. v6}, LSb/q1;->a(Landroidx/fragment/app/o;Ljava/lang/String;Ljava/lang/String;Loi/l;LI/A0;Loi/a;I)LSb/s1;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object p0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->d:LSb/s1;

    .line 29
    .line 30
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$e;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$e;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 v3, 0x3

    .line 17
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    invoke-super {p0, p1, p2, p3}, LYb/f;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p0, v0}, Landroid/view/Window;->setNavigationBarContrastEnforced(Z)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-static {p0, v0}, Lx2/T;->a(Landroid/view/Window;Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->a:Lz0/C0;

    .line 10
    .line 11
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->e:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 24
    .line 25
    .line 26
    :try_start_0
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v0, v0, LO4/w;->b:LR4/m;

    .line 31
    .line 32
    const v1, 0x7f0a0080

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, LR4/m;->e(I)LO4/s;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    goto :goto_0

    .line 40
    :catch_0
    const/4 v0, 0x0

    .line 41
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->f:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1, p0, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const/4 v0, 0x3

    .line 2
    const-string v1, "view"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-static {p2, v1}, Lx2/T;->a(Landroid/view/Window;Z)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-virtual {p2, v1}, Landroid/view/Window;->setNavigationBarContrastEnforced(Z)V

    .line 28
    .line 29
    .line 30
    new-instance p2, LJ3/F;

    .line 31
    .line 32
    invoke-direct {p2, v0}, LJ3/F;-><init>(I)V

    .line 33
    .line 34
    .line 35
    sget-object v1, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 36
    .line 37
    invoke-static {p1, p2}, Lx2/E$d;->m(Landroid/view/View;Lx2/q;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getStartEditSessionLiveData()Landroidx/lifecycle/H;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    new-instance v1, LO4/D;

    .line 53
    .line 54
    invoke-direct {v1, p0, v0}, LO4/D;-><init>(Ljava/lang/Object;I)V

    .line 55
    .line 56
    .line 57
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0;

    .line 58
    .line 59
    invoke-direct {v0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getEndEditSessionLiveData()Landroidx/lifecycle/H;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    new-instance v0, LU5/N;

    .line 78
    .line 79
    const/4 v1, 0x2

    .line 80
    invoke-direct {v0, p0, v1}, LU5/N;-><init>(Ljava/lang/Object;I)V

    .line 81
    .line 82
    .line 83
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0;

    .line 84
    .line 85
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, p2, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public final onViewStateRestored(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onViewStateRestored(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->e:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v0

    .line 15
    :goto_0
    if-eqz v1, :cond_4

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->f:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistSaveJob()LNj/r0;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    invoke-interface {v1}, LNj/r0;->isActive()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    const/4 v2, 0x1

    .line 46
    if-ne v1, v2, :cond_2

    .line 47
    .line 48
    move v0, v2

    .line 49
    :cond_2
    if-eqz v0, :cond_3

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistSaveJob()LNj/r0;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/k0;

    .line 62
    .line 63
    const/4 v2, 0x0

    .line 64
    invoke-direct {v1, p0, v2, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/k0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v0, v1}, LNj/r0;->G(Loi/l;)LNj/a0;

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->y1(Ljava/lang/Boolean;)V

    .line 72
    .line 73
    .line 74
    :cond_4
    return-void
.end method

.method public final s1(Ln7/a$a;ILX/d;ZLoi/l;Lz0/n;I)V
    .locals 19

    .line 1
    move/from16 v2, p2

    .line 2
    .line 3
    move/from16 v8, p7

    .line 4
    .line 5
    const/4 v9, 0x1

    .line 6
    const v0, 0x1b53c1cd

    .line 7
    .line 8
    .line 9
    move-object/from16 v1, p6

    .line 10
    .line 11
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 12
    .line 13
    .line 14
    move-result-object v10

    .line 15
    and-int/lit8 v0, v8, 0x6

    .line 16
    .line 17
    move-object/from16 v5, p1

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v10, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x2

    .line 30
    :goto_0
    or-int/2addr v0, v8

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v0, v8

    .line 33
    :goto_1
    and-int/lit8 v1, v8, 0x30

    .line 34
    .line 35
    if-nez v1, :cond_3

    .line 36
    .line 37
    invoke-virtual {v10, v2}, Lz0/q;->e(I)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    const/16 v1, 0x20

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v1, 0x10

    .line 47
    .line 48
    :goto_2
    or-int/2addr v0, v1

    .line 49
    :cond_3
    and-int/lit16 v1, v8, 0x180

    .line 50
    .line 51
    move-object/from16 v4, p3

    .line 52
    .line 53
    if-nez v1, :cond_5

    .line 54
    .line 55
    invoke-virtual {v10, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_4

    .line 60
    .line 61
    const/16 v1, 0x100

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    const/16 v1, 0x80

    .line 65
    .line 66
    :goto_3
    or-int/2addr v0, v1

    .line 67
    :cond_5
    and-int/lit16 v1, v8, 0xc00

    .line 68
    .line 69
    move/from16 v6, p4

    .line 70
    .line 71
    if-nez v1, :cond_7

    .line 72
    .line 73
    invoke-virtual {v10, v6}, Lz0/q;->c(Z)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_6

    .line 78
    .line 79
    const/16 v1, 0x800

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_6
    const/16 v1, 0x400

    .line 83
    .line 84
    :goto_4
    or-int/2addr v0, v1

    .line 85
    :cond_7
    and-int/lit16 v1, v8, 0x6000

    .line 86
    .line 87
    move-object/from16 v7, p5

    .line 88
    .line 89
    if-nez v1, :cond_9

    .line 90
    .line 91
    invoke-virtual {v10, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_8

    .line 96
    .line 97
    const/16 v1, 0x4000

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_8
    const/16 v1, 0x2000

    .line 101
    .line 102
    :goto_5
    or-int/2addr v0, v1

    .line 103
    :cond_9
    const/high16 v1, 0x30000

    .line 104
    .line 105
    and-int/2addr v1, v8

    .line 106
    if-nez v1, :cond_b

    .line 107
    .line 108
    move-object/from16 v1, p0

    .line 109
    .line 110
    invoke-virtual {v10, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    if-eqz v3, :cond_a

    .line 115
    .line 116
    const/high16 v3, 0x20000

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_a
    const/high16 v3, 0x10000

    .line 120
    .line 121
    :goto_6
    or-int/2addr v0, v3

    .line 122
    goto :goto_7

    .line 123
    :cond_b
    move-object/from16 v1, p0

    .line 124
    .line 125
    :goto_7
    const v3, 0x12493

    .line 126
    .line 127
    .line 128
    and-int/2addr v0, v3

    .line 129
    const v3, 0x12492

    .line 130
    .line 131
    .line 132
    if-ne v0, v3, :cond_d

    .line 133
    .line 134
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-nez v0, :cond_c

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_c
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 142
    .line 143
    .line 144
    move-object/from16 v16, v10

    .line 145
    .line 146
    goto/16 :goto_a

    .line 147
    .line 148
    :cond_d
    :goto_8
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 153
    .line 154
    if-ne v0, v3, :cond_e

    .line 155
    .line 156
    sget-object v0, Lz0/V;->a:Lz0/S;

    .line 157
    .line 158
    invoke-virtual {v10}, Lz0/q;->p()Lei/e;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-static {v0, v10}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    :cond_e
    check-cast v0, LNj/G;

    .line 167
    .line 168
    const/4 v11, 0x0

    .line 169
    if-nez v2, :cond_f

    .line 170
    .line 171
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 172
    .line 173
    .line 174
    move-result-object v12

    .line 175
    if-eqz v12, :cond_10

    .line 176
    .line 177
    const v11, 0x7f140113

    .line 178
    .line 179
    .line 180
    invoke-virtual {v12, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v11

    .line 184
    goto :goto_9

    .line 185
    :cond_f
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 186
    .line 187
    .line 188
    move-result-object v12

    .line 189
    if-eqz v12, :cond_10

    .line 190
    .line 191
    add-int/lit8 v11, v2, 0x1

    .line 192
    .line 193
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 194
    .line 195
    .line 196
    move-result-object v11

    .line 197
    invoke-virtual {v4}, LX/d;->o()I

    .line 198
    .line 199
    .line 200
    move-result v13

    .line 201
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 202
    .line 203
    .line 204
    move-result-object v13

    .line 205
    filled-new-array {v11, v13}, [Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v11

    .line 209
    const v13, 0x7f140114

    .line 210
    .line 211
    .line 212
    invoke-virtual {v12, v13, v11}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v11

    .line 216
    :cond_10
    :goto_9
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 217
    .line 218
    const v13, 0x69cf1f5e

    .line 219
    .line 220
    .line 221
    invoke-virtual {v10, v13}, Lz0/q;->P(I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v10, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v13

    .line 228
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v14

    .line 232
    if-nez v13, :cond_11

    .line 233
    .line 234
    if-ne v14, v3, :cond_12

    .line 235
    .line 236
    :cond_11
    new-instance v14, LSa/L;

    .line 237
    .line 238
    const/4 v3, 0x3

    .line 239
    invoke-direct {v14, v11, v3}, LSa/L;-><init>(Ljava/lang/Object;I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v10, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    :cond_12
    check-cast v14, Loi/l;

    .line 246
    .line 247
    const/4 v3, 0x0

    .line 248
    invoke-virtual {v10, v3}, Lz0/q;->Y(Z)V

    .line 249
    .line 250
    .line 251
    invoke-static {v12, v14}, Lw1/v;->a(LO0/i;Loi/l;)LO0/i;

    .line 252
    .line 253
    .line 254
    move-result-object v11

    .line 255
    move-object v3, v0

    .line 256
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;

    .line 257
    .line 258
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/collection/mediaapi/fragment/o0;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;ILNj/G;LX/d;Ln7/a$a;ZLoi/l;)V

    .line 259
    .line 260
    .line 261
    const v1, -0x29546265

    .line 262
    .line 263
    .line 264
    invoke-static {v1, v9, v0, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 265
    .line 266
    .line 267
    move-result-object v15

    .line 268
    const/4 v13, 0x0

    .line 269
    const/4 v14, 0x0

    .line 270
    move-object/from16 v16, v10

    .line 271
    .line 272
    move-object v10, v11

    .line 273
    const/4 v11, 0x0

    .line 274
    const/4 v12, 0x0

    .line 275
    const/high16 v17, 0x30000

    .line 276
    .line 277
    const/16 v18, 0x1e

    .line 278
    .line 279
    invoke-static/range {v10 .. v18}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 280
    .line 281
    .line 282
    :goto_a
    invoke-virtual/range {v16 .. v16}, Lz0/q;->a0()Lz0/S0;

    .line 283
    .line 284
    .line 285
    move-result-object v9

    .line 286
    if-eqz v9, :cond_13

    .line 287
    .line 288
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;

    .line 289
    .line 290
    move-object/from16 v1, p0

    .line 291
    .line 292
    move-object/from16 v2, p1

    .line 293
    .line 294
    move/from16 v3, p2

    .line 295
    .line 296
    move-object/from16 v4, p3

    .line 297
    .line 298
    move/from16 v5, p4

    .line 299
    .line 300
    move-object/from16 v6, p5

    .line 301
    .line 302
    move v7, v8

    .line 303
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/collection/mediaapi/fragment/j0;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Ln7/a$a;ILX/d;ZLoi/l;I)V

    .line 304
    .line 305
    .line 306
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 307
    .line 308
    :cond_13
    return-void
.end method

.method public final t1(Ljava/lang/String;Loi/l;Loi/l;Loi/l;ZLz0/n;I)V
    .locals 29

    move-object/from16 v1, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    move-object/from16 v4, p3

    const-string v0, "description"

    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onCoverSelected"

    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onCoverSaved"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onSetDescription"

    move-object/from16 v9, p4

    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, -0x2a788779

    move-object/from16 v2, p6

    .line 1
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    move-result-object v10

    invoke-virtual {v10, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v0

    const/16 v2, 0x20

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/16 v0, 0x10

    :goto_0
    or-int v0, p7, v0

    invoke-virtual {v10, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    const/16 v3, 0x100

    goto :goto_1

    :cond_1
    const/16 v3, 0x80

    :goto_1
    or-int/2addr v0, v3

    invoke-virtual {v10, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x800

    goto :goto_2

    :cond_2
    const/16 v3, 0x400

    :goto_2
    or-int/2addr v0, v3

    move/from16 v3, p5

    invoke-virtual {v10, v3}, Lz0/q;->c(Z)Z

    move-result v6

    if-eqz v6, :cond_3

    const/high16 v6, 0x20000

    goto :goto_3

    :cond_3
    const/high16 v6, 0x10000

    :goto_3
    or-int/2addr v0, v6

    invoke-virtual {v10, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    const/high16 v6, 0x100000

    goto :goto_4

    :cond_4
    const/high16 v6, 0x80000

    :goto_4
    or-int v11, v0, v6

    const v0, 0x92493

    and-int/2addr v0, v11

    const v6, 0x92492

    if-ne v0, v6, :cond_7

    invoke-virtual {v10}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_5

    .line 2
    :cond_5
    invoke-virtual {v10}, Lz0/q;->I()V

    :cond_6
    move-object v0, v1

    goto/16 :goto_9

    .line 3
    :cond_7
    :goto_5
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getData()LQj/x0;

    move-result-object v0

    invoke-static {v0, v10}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    move-result-object v0

    .line 4
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 5
    sget-object v0, Lp1/o0;->t:Lz0/E1;

    .line 6
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp1/r1;

    .line 7
    invoke-interface {v0}, Lp1/r1;->a()J

    move-result-wide v12

    shr-long/2addr v12, v2

    long-to-int v0, v12

    invoke-static {v10, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->v(Lz0/n;I)F

    move-result v0

    .line 8
    sget-object v2, Lp1/o0;->h:Lz0/E1;

    .line 9
    invoke-virtual {v10, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 10
    check-cast v2, LO1/c;

    .line 11
    sget-object v12, LRb/n;->c:Lz0/E1;

    .line 12
    invoke-virtual {v10, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v6

    .line 13
    check-cast v6, Lbc/l;

    .line 14
    iget v14, v6, Lbc/l;->g:F

    .line 15
    new-instance v6, Lkotlin/jvm/internal/C;

    invoke-direct {v6}, Lkotlin/jvm/internal/C;-><init>()V

    .line 16
    iget v13, v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->c:F

    sub-float/2addr v0, v13

    const/4 v15, 0x2

    int-to-float v5, v15

    div-float/2addr v0, v5

    .line 17
    iput v0, v6, Lkotlin/jvm/internal/C;->a:F

    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getArtworkCovers()LQj/x0;

    move-result-object v0

    invoke-static {v0, v10}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    move-result-object v0

    .line 19
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    move-result-object v5

    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getCurrentCoverIndex()I

    move-result v5

    const v15, 0x65dcbeeb

    .line 20
    invoke-virtual {v10, v15}, Lz0/q;->P(I)V

    invoke-virtual {v10, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v15

    .line 21
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v3

    move/from16 v17, v14

    .line 22
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    if-nez v15, :cond_8

    if-ne v3, v14, :cond_9

    .line 23
    :cond_8
    new-instance v3, LI/A0;

    const/4 v15, 0x6

    invoke-direct {v3, v0, v15}, LI/A0;-><init>(Ljava/lang/Object;I)V

    .line 24
    invoke-virtual {v10, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 25
    :cond_9
    check-cast v3, Loi/a;

    const/4 v15, 0x0

    .line 26
    invoke-virtual {v10, v15}, Lz0/q;->Y(Z)V

    .line 27
    invoke-static {v3, v5, v10, v15}, LX/X;->b(Loi/a;ILz0/n;I)LX/d;

    move-result-object v3

    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    move-result-object v18

    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPid()J

    move-result-wide v18

    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v15

    move-object/from16 v18, v0

    const v0, 0x65dcc9d1

    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    invoke-virtual {v10, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v0

    move/from16 v19, v0

    .line 29
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v0

    if-nez v19, :cond_a

    if-ne v0, v14, :cond_b

    .line 30
    :cond_a
    new-instance v0, LF7/e;

    const/4 v4, 0x3

    invoke-direct {v0, v1, v4}, LF7/e;-><init>(Ljava/lang/Object;I)V

    .line 31
    invoke-virtual {v10, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 32
    :cond_b
    check-cast v0, Loi/l;

    const/4 v4, 0x0

    .line 33
    invoke-virtual {v10, v4}, Lz0/q;->Y(Z)V

    .line 34
    invoke-static {v15, v0, v10}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    const v0, 0x65dcdfa7

    .line 35
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    invoke-virtual {v10, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v0

    and-int/lit16 v4, v11, 0x380

    const/16 v15, 0x100

    if-ne v4, v15, :cond_c

    const/4 v4, 0x1

    goto :goto_6

    :cond_c
    const/4 v4, 0x0

    :goto_6
    or-int/2addr v0, v4

    .line 36
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v4

    const/4 v15, 0x0

    if-nez v0, :cond_d

    if-ne v4, v14, :cond_e

    .line 37
    :cond_d
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/p0;

    invoke-direct {v4, v3, v8, v15}, Lcom/apple/android/music/collection/mediaapi/fragment/p0;-><init>(LX/d;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 38
    invoke-virtual {v10, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 39
    :cond_e
    check-cast v4, Loi/p;

    const/4 v0, 0x0

    .line 40
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 41
    invoke-static {v3, v4, v10}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 42
    sget-object v27, LO0/i$a;->a:LO0/i$a;

    .line 43
    sget-object v0, LO0/c$a;->n:LO0/e$a;

    .line 44
    new-instance v4, LS/e0;

    invoke-direct {v4, v0}, LS/e0;-><init>(LO0/e$a;)V

    const/high16 v7, 0x3f800000    # 1.0f

    .line 45
    invoke-static {v4, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v4

    const v15, 0x65dd0d2a

    .line 46
    invoke-virtual {v10, v15}, Lz0/q;->P(I)V

    .line 47
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v14, :cond_f

    .line 48
    new-instance v15, LK/y0;

    const/4 v7, 0x3

    invoke-direct {v15, v7}, LK/y0;-><init>(I)V

    .line 49
    invoke-virtual {v10, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 50
    :cond_f
    check-cast v15, Loi/l;

    const/4 v7, 0x0

    .line 51
    invoke-virtual {v10, v7}, Lz0/q;->Y(Z)V

    .line 52
    invoke-static {v4, v7, v15}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    move-result-object v4

    .line 53
    new-instance v15, Lcom/apple/android/music/collection/mediaapi/fragment/d0;

    const/4 v7, 0x0

    invoke-direct {v15, v7, v6, v2, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/d0;-><init>(ILjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v4, v15}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    move-result-object v7

    .line 54
    iget v2, v6, Lkotlin/jvm/internal/C;->a:F

    const/4 v15, 0x2

    invoke-static {v2, v15}, LS/O0;->a(FI)LS/T0;

    move-result-object v16

    .line 55
    new-instance v2, LX/n$a;

    invoke-direct {v2, v13}, LX/n$a;-><init>(F)V

    move-object v4, v0

    .line 56
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/q0;

    move-object v13, v4

    move v4, v5

    move-object/from16 v6, v18

    move-object/from16 v5, p3

    move-object/from16 v18, v2

    move-object v2, v3

    move/from16 v3, p5

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/collection/mediaapi/fragment/q0;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;LX/d;ZILoi/l;Lz0/t0;)V

    const v3, -0x2a157b5d

    const/4 v4, 0x1

    invoke-static {v3, v4, v0, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v23

    const/16 v22, 0x0

    const/16 v25, 0x6000

    move-object v0, v14

    const/4 v14, 0x1

    move-object v3, v12

    move-object/from16 v12, v16

    const/16 v16, 0x0

    move v4, v15

    move/from16 v15, v17

    const/16 v17, 0x0

    move-object v5, v13

    move-object/from16 v13, v18

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v6, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v26, 0x3fc0

    move-object/from16 v24, v7

    move-object v7, v0

    move v0, v11

    move-object/from16 v11, v24

    move-object/from16 v24, v10

    move-object v10, v2

    move v2, v6

    const/4 v6, 0x0

    .line 57
    invoke-static/range {v10 .. v26}, LX/A;->a(LX/d;LO0/i;LS/T0;LX/n;IFLO0/e$b;LO/v1;ZLoi/l;LX/a;LP/o$a;LK/X0;LH0/h;Lz0/n;II)V

    move-object v11, v10

    move-object/from16 v10, v24

    .line 58
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v12

    .line 59
    check-cast v12, Lbc/l;

    .line 60
    iget v12, v12, Lbc/l;->g:F

    .line 61
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v13

    .line 62
    check-cast v13, Lbc/l;

    .line 63
    iget v13, v13, Lbc/l;->g:F

    const/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0xa

    move/from16 v21, v12

    move/from16 v23, v13

    move-object/from16 v20, v27

    .line 64
    invoke-static/range {v20 .. v25}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v12

    move-object/from16 v13, v20

    const v14, 0x65ddd2b6

    invoke-virtual {v10, v14}, Lz0/q;->P(I)V

    .line 65
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v14

    .line 66
    check-cast v14, Lbc/l;

    .line 67
    iget-boolean v14, v14, Lbc/l;->x:Z

    if-nez v14, :cond_10

    const/high16 v14, 0x3f800000    # 1.0f

    .line 68
    invoke-static {v13, v14}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v3

    goto :goto_7

    .line 69
    :cond_10
    invoke-virtual {v10, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v3

    .line 70
    check-cast v3, Lbc/l;

    .line 71
    iget v3, v3, Lbc/l;->r:F

    .line 72
    invoke-static {v13, v3}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v3

    .line 73
    new-instance v14, LS/e0;

    invoke-direct {v14, v5}, LS/e0;-><init>(LO0/e$a;)V

    invoke-interface {v3, v14}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v3

    .line 74
    :goto_7
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 75
    invoke-interface {v12, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v3

    shr-int/lit8 v12, v0, 0xf

    and-int/lit8 v12, v12, 0x70

    .line 76
    invoke-virtual {v1, v11, v10, v12}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->u1(LX/d;Lz0/n;I)V

    .line 77
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    move-result-object v11

    invoke-virtual {v11}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getTitleToShow()LQj/x0;

    move-result-object v11

    invoke-static {v11, v10}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    move-result-object v11

    const v12, 0x65de381a

    invoke-virtual {v10, v12}, Lz0/q;->P(I)V

    .line 78
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    move-result-object v12

    invoke-virtual {v12}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isEditMetaDataOnly()Z

    move-result v12

    if-eqz v12, :cond_15

    .line 79
    invoke-static {v13, v4}, LS/f1;->x(LO0/i;I)LO0/i;

    move-result-object v12

    .line 80
    sget-object v13, LO0/c$a;->k:LO0/e$b;

    invoke-static {v12, v13, v4}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    move-result-object v4

    .line 81
    new-instance v12, LS/e0;

    invoke-direct {v12, v5}, LS/e0;-><init>(LO0/e$a;)V

    invoke-interface {v4, v12}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v13

    const/4 v4, 0x6

    int-to-float v4, v4

    const/16 v18, 0x2

    move v14, v15

    const/4 v15, 0x0

    move/from16 v16, v14

    move/from16 v17, v4

    .line 82
    invoke-static/range {v13 .. v18}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v4

    const v5, 0x65de6b49

    .line 83
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    invoke-virtual {v10, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    .line 84
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v12

    if-nez v5, :cond_11

    if-ne v12, v7, :cond_12

    .line 85
    :cond_11
    new-instance v12, LC9/k;

    const/4 v5, 0x7

    invoke-direct {v12, v1, v5}, LC9/k;-><init>(Ljava/lang/Object;I)V

    .line 86
    invoke-virtual {v10, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 87
    :cond_12
    check-cast v12, Loi/l;

    .line 88
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 89
    invoke-static {v4, v2, v12}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    move-result-object v4

    .line 90
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v5

    move-object v11, v5

    check-cast v11, Ljava/lang/String;

    .line 91
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 92
    invoke-virtual {v10, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v5

    .line 93
    check-cast v5, Lbc/g;

    .line 94
    iget-object v5, v5, Lbc/g;->a:Lg8/a;

    .line 95
    invoke-virtual {v5, v10}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v13

    .line 96
    invoke-static {v10}, LXb/m;->b(Lz0/n;)Lw0/u5;

    move-result-object v5

    .line 97
    sget-object v12, LRb/n;->d:Lz0/E1;

    .line 98
    invoke-virtual {v10, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v12

    .line 99
    check-cast v12, Lbc/a;

    .line 100
    iget-wide v14, v12, Lbc/a;->l:J

    const v12, 0x3f333333    # 0.7f

    .line 101
    invoke-static {v14, v15, v12}, LV0/y;->b(JF)J

    move-result-wide v14

    const/4 v12, -0x2

    .line 102
    invoke-static {v5, v14, v15, v6, v12}, Lw0/u5;->b(Lw0/u5;JLp0/A0;I)Lw0/u5;

    move-result-object v24

    const v5, 0x65de8308

    .line 103
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    invoke-virtual {v10, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    .line 104
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v12

    if-nez v5, :cond_13

    if-ne v12, v7, :cond_14

    .line 105
    :cond_13
    new-instance v12, LSb/K1;

    const/4 v5, 0x3

    invoke-direct {v12, v1, v5}, LSb/K1;-><init>(Ljava/lang/Object;I)V

    .line 106
    invoke-virtual {v10, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 107
    :cond_14
    check-cast v12, Loi/l;

    .line 108
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 109
    sget-object v16, Lcom/apple/android/music/collection/mediaapi/fragment/H;->a:LH0/h;

    const/16 v23, 0x0

    const/high16 v26, 0x180000

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x3fb0

    move-object/from16 v25, v10

    move-object v10, v4

    .line 110
    invoke-static/range {v10 .. v28}, LXb/m;->a(LO0/i;Ljava/lang/String;Loi/l;Lz1/X;ILjava/lang/String;LH0/h;ZZZIILoi/a;Loi/p;Lw0/u5;Lz0/n;III)V

    move-object/from16 v10, v25

    .line 111
    :cond_15
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    and-int/lit8 v4, v0, 0x70

    or-int/lit16 v4, v4, 0x180

    shr-int/lit8 v0, v0, 0x9

    and-int/lit16 v0, v0, 0x1c00

    or-int v5, v4, v0

    move-object v0, v1

    move-object v1, v3

    move-object v3, v9

    move-object v4, v10

    move v9, v2

    move-object/from16 v2, p1

    .line 112
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->v1(LO0/i;Ljava/lang/String;Loi/l;Lz0/n;I)V

    .line 113
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    move-result-object v2

    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getHidePublicSwitch()Z

    move-result v2

    if-nez v2, :cond_19

    .line 114
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v2

    if-eqz v2, :cond_16

    const v3, 0x7f140800

    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v15

    move-object v2, v15

    goto :goto_8

    :cond_16
    move-object v2, v6

    .line 115
    :goto_8
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    move-result-object v3

    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistPublicSwitchState()Lz0/t0;

    move-result-object v3

    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    const v4, 0x65def38e

    invoke-virtual {v10, v4}, Lz0/q;->P(I)V

    invoke-virtual {v10, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v4

    .line 116
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_17

    if-ne v5, v7, :cond_18

    .line 117
    :cond_17
    new-instance v5, LSb/F5;

    const/4 v4, 0x5

    invoke-direct {v5, v0, v4}, LSb/F5;-><init>(Ljava/lang/Object;I)V

    .line 118
    invoke-virtual {v10, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 119
    :cond_18
    move-object v4, v5

    check-cast v4, Loi/l;

    .line 120
    invoke-virtual {v10, v9}, Lz0/q;->Y(Z)V

    const/4 v6, 0x0

    move-object v5, v10

    .line 121
    invoke-static/range {v1 .. v6}, LSb/Q4;->a(LO0/i;Ljava/lang/String;ZLoi/l;Lz0/n;I)V

    .line 122
    :cond_19
    :goto_9
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    move-result-object v9

    if-eqz v9, :cond_1a

    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/e0;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p7

    move-object v3, v8

    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/collection/mediaapi/fragment/e0;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Ljava/lang/String;Loi/l;Loi/l;Loi/l;ZI)V

    .line 123
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    :cond_1a
    return-void
.end method

.method public final u1(LX/d;Lz0/n;I)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const v5, 0x4cc4a2cf    # 1.0309388E8f

    .line 9
    .line 10
    .line 11
    move-object/from16 v6, p2

    .line 12
    .line 13
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v11

    .line 17
    const/4 v5, 0x6

    .line 18
    and-int/lit8 v6, v2, 0x6

    .line 19
    .line 20
    const/4 v14, 0x4

    .line 21
    if-nez v6, :cond_1

    .line 22
    .line 23
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    if-eqz v6, :cond_0

    .line 28
    .line 29
    move v6, v14

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v6, 0x2

    .line 32
    :goto_0
    or-int/2addr v6, v2

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v6, v2

    .line 35
    :goto_1
    and-int/lit8 v7, v2, 0x30

    .line 36
    .line 37
    if-nez v7, :cond_3

    .line 38
    .line 39
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-eqz v7, :cond_2

    .line 44
    .line 45
    const/16 v7, 0x20

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v7, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr v6, v7

    .line 51
    :cond_3
    move v15, v6

    .line 52
    and-int/lit8 v6, v15, 0x13

    .line 53
    .line 54
    const/16 v7, 0x12

    .line 55
    .line 56
    if-ne v6, v7, :cond_5

    .line 57
    .line 58
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-nez v6, :cond_4

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 66
    .line 67
    .line 68
    goto/16 :goto_b

    .line 69
    .line 70
    :cond_5
    :goto_3
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 75
    .line 76
    if-ne v6, v7, :cond_6

    .line 77
    .line 78
    sget-object v6, Lz0/V;->a:Lz0/S;

    .line 79
    .line 80
    invoke-virtual {v11}, Lz0/q;->p()Lei/e;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-static {v6, v11}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    :cond_6
    check-cast v6, LNj/G;

    .line 89
    .line 90
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 91
    .line 92
    const/4 v9, 0x0

    .line 93
    const/4 v10, 0x3

    .line 94
    invoke-static {v8, v9, v10}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 95
    .line 96
    .line 97
    move-result-object v10

    .line 98
    const/high16 v12, 0x3f800000    # 1.0f

    .line 99
    .line 100
    invoke-static {v10, v12}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 101
    .line 102
    .line 103
    move-result-object v16

    .line 104
    sget v18, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$d;->b:F

    .line 105
    .line 106
    sget v20, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$d;->c:F

    .line 107
    .line 108
    const/16 v17, 0x0

    .line 109
    .line 110
    const/16 v19, 0x0

    .line 111
    .line 112
    const/16 v21, 0x5

    .line 113
    .line 114
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 115
    .line 116
    .line 117
    move-result-object v10

    .line 118
    sget-object v12, LS/e;->e:LS/e$c;

    .line 119
    .line 120
    sget-object v13, LO0/c$a;->j:LO0/e$b;

    .line 121
    .line 122
    invoke-static {v12, v13, v11, v5}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 123
    .line 124
    .line 125
    move-result-object v12

    .line 126
    const/16 v16, 0x1

    .line 127
    .line 128
    iget-wide v4, v11, Lz0/q;->T:J

    .line 129
    .line 130
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    invoke-static {v10, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 139
    .line 140
    .line 141
    move-result-object v10

    .line 142
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 143
    .line 144
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 148
    .line 149
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 150
    .line 151
    .line 152
    iget-boolean v9, v11, Lz0/q;->S:Z

    .line 153
    .line 154
    if-eqz v9, :cond_7

    .line 155
    .line 156
    invoke-virtual {v11, v13}, Lz0/q;->H(Loi/a;)V

    .line 157
    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_7
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 161
    .line 162
    .line 163
    :goto_4
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 164
    .line 165
    invoke-static {v12, v9, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 166
    .line 167
    .line 168
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 169
    .line 170
    invoke-static {v5, v9, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 171
    .line 172
    .line 173
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 178
    .line 179
    invoke-static {v11, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 180
    .line 181
    .line 182
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 183
    .line 184
    invoke-static {v11, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 185
    .line 186
    .line 187
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 188
    .line 189
    invoke-static {v10, v4, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 190
    .line 191
    .line 192
    const v4, 0x21cfe930

    .line 193
    .line 194
    .line 195
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1}, LX/d;->o()I

    .line 199
    .line 200
    .line 201
    move-result v4

    .line 202
    move v5, v3

    .line 203
    :goto_5
    if-ge v5, v4, :cond_11

    .line 204
    .line 205
    if-nez v5, :cond_9

    .line 206
    .line 207
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 208
    .line 209
    .line 210
    move-result-object v9

    .line 211
    if-eqz v9, :cond_8

    .line 212
    .line 213
    const v10, 0x7f140113

    .line 214
    .line 215
    .line 216
    invoke-virtual {v9, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v9

    .line 220
    goto :goto_6

    .line 221
    :cond_8
    const/4 v9, 0x0

    .line 222
    goto :goto_6

    .line 223
    :cond_9
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 224
    .line 225
    .line 226
    move-result-object v9

    .line 227
    if-eqz v9, :cond_8

    .line 228
    .line 229
    add-int/lit8 v10, v5, 0x1

    .line 230
    .line 231
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 232
    .line 233
    .line 234
    move-result-object v10

    .line 235
    invoke-virtual {v1}, LX/d;->o()I

    .line 236
    .line 237
    .line 238
    move-result v12

    .line 239
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 240
    .line 241
    .line 242
    move-result-object v12

    .line 243
    filled-new-array {v10, v12}, [Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v10

    .line 247
    const v12, 0x7f140114

    .line 248
    .line 249
    .line 250
    invoke-virtual {v9, v12, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    :goto_6
    new-instance v10, LS/r1;

    .line 255
    .line 256
    invoke-direct {v10}, LS/r1;-><init>()V

    .line 257
    .line 258
    .line 259
    const v12, -0x367bd35

    .line 260
    .line 261
    .line 262
    invoke-virtual {v11, v12}, Lz0/q;->P(I)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v11, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v12

    .line 269
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v13

    .line 273
    if-nez v12, :cond_a

    .line 274
    .line 275
    if-ne v13, v7, :cond_b

    .line 276
    .line 277
    :cond_a
    new-instance v13, Lcom/apple/android/music/collection/mediaapi/fragment/f0;

    .line 278
    .line 279
    invoke-direct {v13, v9, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/f0;-><init>(Ljava/lang/String;I)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    :cond_b
    check-cast v13, Loi/l;

    .line 286
    .line 287
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 288
    .line 289
    .line 290
    invoke-static {v10, v13}, Lw1/v;->a(LO0/i;Loi/l;)LO0/i;

    .line 291
    .line 292
    .line 293
    move-result-object v18

    .line 294
    const v9, -0x367a584

    .line 295
    .line 296
    .line 297
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v11, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v9

    .line 304
    and-int/lit8 v10, v15, 0xe

    .line 305
    .line 306
    if-ne v10, v14, :cond_c

    .line 307
    .line 308
    move/from16 v10, v16

    .line 309
    .line 310
    goto :goto_7

    .line 311
    :cond_c
    move v10, v3

    .line 312
    :goto_7
    or-int/2addr v9, v10

    .line 313
    invoke-virtual {v11, v5}, Lz0/q;->e(I)Z

    .line 314
    .line 315
    .line 316
    move-result v10

    .line 317
    or-int/2addr v9, v10

    .line 318
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v10

    .line 322
    if-nez v9, :cond_d

    .line 323
    .line 324
    if-ne v10, v7, :cond_e

    .line 325
    .line 326
    :cond_d
    new-instance v10, LZb/k;

    .line 327
    .line 328
    invoke-direct {v10, v5, v6, v1}, LZb/k;-><init>(ILNj/G;LX/d;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v11, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    :cond_e
    move-object/from16 v22, v10

    .line 335
    .line 336
    check-cast v22, Loi/a;

    .line 337
    .line 338
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 339
    .line 340
    .line 341
    const/16 v20, 0x0

    .line 342
    .line 343
    const/16 v21, 0x0

    .line 344
    .line 345
    const/16 v19, 0x0

    .line 346
    .line 347
    const/16 v23, 0xf

    .line 348
    .line 349
    invoke-static/range {v18 .. v23}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 350
    .line 351
    .line 352
    move-result-object v9

    .line 353
    iget-object v10, v1, LX/U;->u:Lz0/M;

    .line 354
    .line 355
    invoke-virtual {v10}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v10

    .line 359
    check-cast v10, Ljava/lang/Number;

    .line 360
    .line 361
    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    .line 362
    .line 363
    .line 364
    move-result v10

    .line 365
    if-ne v10, v5, :cond_f

    .line 366
    .line 367
    const v10, -0x3678147

    .line 368
    .line 369
    .line 370
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 371
    .line 372
    .line 373
    sget-object v10, LRb/n;->d:Lz0/E1;

    .line 374
    .line 375
    invoke-virtual {v11, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v10

    .line 379
    check-cast v10, Lbc/a;

    .line 380
    .line 381
    iget-wide v12, v10, Lbc/a;->l:J

    .line 382
    .line 383
    :goto_8
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 384
    .line 385
    .line 386
    goto :goto_9

    .line 387
    :cond_f
    const v10, -0x36779f2

    .line 388
    .line 389
    .line 390
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 391
    .line 392
    .line 393
    sget-object v10, LRb/n;->d:Lz0/E1;

    .line 394
    .line 395
    invoke-virtual {v11, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v10

    .line 399
    check-cast v10, Lbc/a;

    .line 400
    .line 401
    iget-wide v12, v10, Lbc/a;->l:J

    .line 402
    .line 403
    const v10, 0x3e4ccccd    # 0.2f

    .line 404
    .line 405
    .line 406
    invoke-static {v12, v13, v10}, LV0/y;->b(JF)J

    .line 407
    .line 408
    .line 409
    move-result-wide v12

    .line 410
    goto :goto_8

    .line 411
    :goto_9
    if-nez v5, :cond_10

    .line 412
    .line 413
    const v10, -0x698619ed

    .line 414
    .line 415
    .line 416
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 417
    .line 418
    .line 419
    const v10, 0x7f0807a8

    .line 420
    .line 421
    .line 422
    const/4 v14, 0x6

    .line 423
    invoke-static {v10, v11, v14}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 424
    .line 425
    .line 426
    move-result-object v10

    .line 427
    sget v14, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$d;->a:F

    .line 428
    .line 429
    invoke-static {v9, v14}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 430
    .line 431
    .line 432
    move-result-object v9

    .line 433
    move-object v14, v8

    .line 434
    move-object v8, v9

    .line 435
    move-wide/from16 v24, v12

    .line 436
    .line 437
    move-object v12, v6

    .line 438
    move-object v6, v10

    .line 439
    move-wide/from16 v9, v24

    .line 440
    .line 441
    const/4 v13, 0x0

    .line 442
    move-object/from16 v19, v7

    .line 443
    .line 444
    const/4 v7, 0x0

    .line 445
    move-object/from16 v20, v12

    .line 446
    .line 447
    const/16 v12, 0x38

    .line 448
    .line 449
    const/16 v17, 0x0

    .line 450
    .line 451
    invoke-static/range {v6 .. v13}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 452
    .line 453
    .line 454
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 455
    .line 456
    .line 457
    goto :goto_a

    .line 458
    :cond_10
    move-object/from16 v20, v6

    .line 459
    .line 460
    move-object/from16 v19, v7

    .line 461
    .line 462
    move-object v14, v8

    .line 463
    const/16 v17, 0x0

    .line 464
    .line 465
    const v6, -0x6980b4f9

    .line 466
    .line 467
    .line 468
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 469
    .line 470
    .line 471
    sget v6, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment$d;->d:F

    .line 472
    .line 473
    invoke-static {v9, v6}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 474
    .line 475
    .line 476
    move-result-object v6

    .line 477
    sget-object v7, La0/h;->a:La0/g;

    .line 478
    .line 479
    invoke-static {v6, v7}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 480
    .line 481
    .line 482
    move-result-object v6

    .line 483
    sget-object v7, LV0/a0;->a:LV0/a0$a;

    .line 484
    .line 485
    invoke-static {v6, v12, v13, v7}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 486
    .line 487
    .line 488
    move-result-object v6

    .line 489
    invoke-static {v6, v11, v3}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 490
    .line 491
    .line 492
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 493
    .line 494
    .line 495
    :goto_a
    const/16 v6, 0xa

    .line 496
    .line 497
    int-to-float v6, v6

    .line 498
    invoke-static {v14, v6}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 499
    .line 500
    .line 501
    move-result-object v6

    .line 502
    invoke-static {v6, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 503
    .line 504
    .line 505
    add-int/lit8 v5, v5, 0x1

    .line 506
    .line 507
    move-object v8, v14

    .line 508
    move-object/from16 v7, v19

    .line 509
    .line 510
    move-object/from16 v6, v20

    .line 511
    .line 512
    const/4 v14, 0x4

    .line 513
    goto/16 :goto_5

    .line 514
    .line 515
    :cond_11
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 516
    .line 517
    .line 518
    move/from16 v3, v16

    .line 519
    .line 520
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 521
    .line 522
    .line 523
    :goto_b
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 524
    .line 525
    .line 526
    move-result-object v3

    .line 527
    if-eqz v3, :cond_12

    .line 528
    .line 529
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/g0;

    .line 530
    .line 531
    invoke-direct {v4, v0, v1, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/g0;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;LX/d;I)V

    .line 532
    .line 533
    .line 534
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 535
    .line 536
    :cond_12
    return-void
.end method

.method public final v1(LO0/i;Ljava/lang/String;Loi/l;Lz0/n;I)V
    .locals 40
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v6, p2

    .line 4
    .line 5
    move-object/from16 v7, p3

    .line 6
    .line 7
    move/from16 v8, p5

    .line 8
    .line 9
    const v1, -0x55bcf9ae

    .line 10
    .line 11
    .line 12
    move-object/from16 v2, p4

    .line 13
    .line 14
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v15

    .line 18
    invoke-virtual {v15, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v9, 0x2

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v1, v9

    .line 28
    :goto_0
    or-int/2addr v1, v8

    .line 29
    invoke-virtual {v15, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    const/16 v2, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v2, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v1, v2

    .line 41
    and-int/lit16 v2, v8, 0x180

    .line 42
    .line 43
    if-nez v2, :cond_3

    .line 44
    .line 45
    invoke-virtual {v15, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    const/16 v2, 0x100

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v2, 0x80

    .line 55
    .line 56
    :goto_2
    or-int/2addr v1, v2

    .line 57
    :cond_3
    and-int/lit16 v2, v8, 0xc00

    .line 58
    .line 59
    move-object/from16 v11, p0

    .line 60
    .line 61
    if-nez v2, :cond_5

    .line 62
    .line 63
    invoke-virtual {v15, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_4

    .line 68
    .line 69
    const/16 v2, 0x800

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    const/16 v2, 0x400

    .line 73
    .line 74
    :goto_3
    or-int/2addr v1, v2

    .line 75
    :cond_5
    move v12, v1

    .line 76
    and-int/lit16 v1, v12, 0x493

    .line 77
    .line 78
    const/16 v2, 0x492

    .line 79
    .line 80
    if-ne v1, v2, :cond_7

    .line 81
    .line 82
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-nez v1, :cond_6

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_6
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 90
    .line 91
    .line 92
    goto/16 :goto_9

    .line 93
    .line 94
    :cond_7
    :goto_4
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 95
    .line 96
    invoke-virtual {v15, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    check-cast v1, Landroid/content/Context;

    .line 101
    .line 102
    const v2, 0x7f140811

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    const-string v4, " "

    .line 110
    .line 111
    invoke-static {v3, v4, v6}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 116
    .line 117
    const v5, -0x122be209

    .line 118
    .line 119
    .line 120
    invoke-virtual {v15, v5}, Lz0/q;->P(I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v15, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v5

    .line 127
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v13

    .line 131
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 132
    .line 133
    if-nez v5, :cond_8

    .line 134
    .line 135
    if-ne v13, v14, :cond_9

    .line 136
    .line 137
    :cond_8
    new-instance v13, LU5/I;

    .line 138
    .line 139
    const/4 v5, 0x1

    .line 140
    invoke-direct {v13, v3, v5}, LU5/I;-><init>(Ljava/lang/String;I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v15, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    :cond_9
    check-cast v13, Loi/l;

    .line 147
    .line 148
    const/4 v3, 0x0

    .line 149
    invoke-virtual {v15, v3}, Lz0/q;->Y(Z)V

    .line 150
    .line 151
    .line 152
    const/4 v5, 0x1

    .line 153
    invoke-static {v4, v5, v13}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    sget-object v13, LS/e;->c:LS/e$l;

    .line 158
    .line 159
    sget-object v5, LO0/c$a;->m:LO0/e$a;

    .line 160
    .line 161
    invoke-static {v13, v5, v15, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    iget-wide v10, v15, Lz0/q;->T:J

    .line 166
    .line 167
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 168
    .line 169
    .line 170
    move-result v10

    .line 171
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    invoke-static {v4, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 180
    .line 181
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 185
    .line 186
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 187
    .line 188
    .line 189
    iget-boolean v13, v15, Lz0/q;->S:Z

    .line 190
    .line 191
    if-eqz v13, :cond_a

    .line 192
    .line 193
    invoke-virtual {v15, v3}, Lz0/q;->H(Loi/a;)V

    .line 194
    .line 195
    .line 196
    goto :goto_5

    .line 197
    :cond_a
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 198
    .line 199
    .line 200
    :goto_5
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 201
    .line 202
    invoke-static {v5, v3, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 203
    .line 204
    .line 205
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 206
    .line 207
    invoke-static {v11, v3, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 215
    .line 216
    invoke-static {v15, v3, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 217
    .line 218
    .line 219
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 220
    .line 221
    invoke-static {v15, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 222
    .line 223
    .line 224
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 225
    .line 226
    invoke-static {v4, v3, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v10

    .line 233
    const-string v1, "getString(...)"

    .line 234
    .line 235
    invoke-static {v10, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    sget-object v11, LRb/n;->c:Lz0/E1;

    .line 239
    .line 240
    invoke-virtual {v15, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    check-cast v1, Lbc/l;

    .line 245
    .line 246
    iget v2, v1, Lbc/l;->g:F

    .line 247
    .line 248
    const/4 v3, 0x0

    .line 249
    const/4 v4, 0x0

    .line 250
    const/4 v1, 0x0

    .line 251
    const/16 v5, 0xd

    .line 252
    .line 253
    const/4 v13, 0x0

    .line 254
    invoke-static/range {v0 .. v5}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    invoke-virtual {v15, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    check-cast v2, Lbc/l;

    .line 263
    .line 264
    iget v2, v2, Lbc/l;->n:F

    .line 265
    .line 266
    invoke-static {v1, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    const v2, 0x304badb

    .line 271
    .line 272
    .line 273
    invoke-virtual {v15, v2}, Lz0/q;->P(I)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    if-ne v2, v14, :cond_b

    .line 281
    .line 282
    new-instance v2, LK/Z0;

    .line 283
    .line 284
    const/4 v3, 0x1

    .line 285
    invoke-direct {v2, v3}, LK/Z0;-><init>(I)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v15, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    :cond_b
    check-cast v2, Loi/l;

    .line 292
    .line 293
    invoke-virtual {v15, v13}, Lz0/q;->Y(Z)V

    .line 294
    .line 295
    .line 296
    invoke-static {v1, v2}, Lw1/v;->a(LO0/i;Loi/l;)LO0/i;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    sget-object v2, LO0/c$a;->k:LO0/e$b;

    .line 301
    .line 302
    invoke-static {v1, v2, v9}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 303
    .line 304
    .line 305
    move-result-object v1

    .line 306
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 307
    .line 308
    invoke-virtual {v15, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v3

    .line 312
    check-cast v3, Lbc/a;

    .line 313
    .line 314
    iget-wide v3, v3, Lbc/a;->B:J

    .line 315
    .line 316
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 317
    .line 318
    invoke-virtual {v15, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v9

    .line 322
    check-cast v9, Lbc/g;

    .line 323
    .line 324
    iget-object v9, v9, Lbc/g;->u:Lg8/a;

    .line 325
    .line 326
    invoke-virtual {v9, v15}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 327
    .line 328
    .line 329
    move-result-object v29

    .line 330
    const/16 v28, 0x0

    .line 331
    .line 332
    const/16 v31, 0x0

    .line 333
    .line 334
    move/from16 v16, v13

    .line 335
    .line 336
    move-object v9, v14

    .line 337
    const-wide/16 v13, 0x0

    .line 338
    .line 339
    move-object/from16 v30, v15

    .line 340
    .line 341
    const/4 v15, 0x0

    .line 342
    move/from16 v18, v16

    .line 343
    .line 344
    const/16 v16, 0x0

    .line 345
    .line 346
    const/16 v19, 0x100

    .line 347
    .line 348
    const/16 v17, 0x0

    .line 349
    .line 350
    move/from16 v21, v18

    .line 351
    .line 352
    move/from16 v20, v19

    .line 353
    .line 354
    const-wide/16 v18, 0x0

    .line 355
    .line 356
    move/from16 v22, v20

    .line 357
    .line 358
    const/16 v20, 0x0

    .line 359
    .line 360
    move/from16 v23, v21

    .line 361
    .line 362
    const/16 v21, 0x0

    .line 363
    .line 364
    move/from16 v24, v22

    .line 365
    .line 366
    move/from16 v25, v23

    .line 367
    .line 368
    const-wide/16 v22, 0x0

    .line 369
    .line 370
    move/from16 v26, v24

    .line 371
    .line 372
    const/16 v24, 0x0

    .line 373
    .line 374
    move/from16 v27, v25

    .line 375
    .line 376
    const/16 v25, 0x0

    .line 377
    .line 378
    move/from16 v32, v26

    .line 379
    .line 380
    const/16 v26, 0x0

    .line 381
    .line 382
    move/from16 v33, v27

    .line 383
    .line 384
    const/16 v27, 0x0

    .line 385
    .line 386
    move/from16 v34, v32

    .line 387
    .line 388
    const/16 v32, 0x0

    .line 389
    .line 390
    move/from16 v35, v33

    .line 391
    .line 392
    const v33, 0x1fff8

    .line 393
    .line 394
    .line 395
    move-object/from16 v36, v11

    .line 396
    .line 397
    move-object/from16 v37, v10

    .line 398
    .line 399
    move-object v10, v1

    .line 400
    move/from16 v1, v35

    .line 401
    .line 402
    move-wide/from16 v38, v3

    .line 403
    .line 404
    move-object v4, v9

    .line 405
    move-object/from16 v9, v37

    .line 406
    .line 407
    move v3, v12

    .line 408
    move-wide/from16 v11, v38

    .line 409
    .line 410
    invoke-static/range {v9 .. v33}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 411
    .line 412
    .line 413
    move-object/from16 v15, v30

    .line 414
    .line 415
    const v9, 0x304e65b

    .line 416
    .line 417
    .line 418
    invoke-virtual {v15, v9}, Lz0/q;->P(I)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v9

    .line 425
    if-ne v9, v4, :cond_c

    .line 426
    .line 427
    new-instance v9, Lcom/apple/android/music/collection/mediaapi/fragment/h0;

    .line 428
    .line 429
    const/4 v10, 0x0

    .line 430
    invoke-direct {v9, v10}, Lcom/apple/android/music/collection/mediaapi/fragment/h0;-><init>(I)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v15, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 434
    .line 435
    .line 436
    :cond_c
    check-cast v9, Loi/l;

    .line 437
    .line 438
    invoke-virtual {v15, v1}, Lz0/q;->Y(Z)V

    .line 439
    .line 440
    .line 441
    invoke-static {v0, v9}, Lw1/v;->a(LO0/i;Loi/l;)LO0/i;

    .line 442
    .line 443
    .line 444
    move-result-object v9

    .line 445
    move-object/from16 v10, v36

    .line 446
    .line 447
    invoke-virtual {v15, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v10

    .line 451
    check-cast v10, Lbc/l;

    .line 452
    .line 453
    iget v10, v10, Lbc/l;->n:F

    .line 454
    .line 455
    invoke-static {v9, v10}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 456
    .line 457
    .line 458
    move-result-object v9

    .line 459
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 460
    .line 461
    .line 462
    move-result-object v10

    .line 463
    invoke-virtual {v10}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isPlaylistCollaborated()Z

    .line 464
    .line 465
    .line 466
    move-result v10

    .line 467
    if-eqz v10, :cond_e

    .line 468
    .line 469
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 470
    .line 471
    .line 472
    move-result-object v10

    .line 473
    invoke-virtual {v10}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isPlaylistHost()Z

    .line 474
    .line 475
    .line 476
    move-result v10

    .line 477
    if-eqz v10, :cond_d

    .line 478
    .line 479
    goto :goto_6

    .line 480
    :cond_d
    move v10, v1

    .line 481
    goto :goto_7

    .line 482
    :cond_e
    :goto_6
    const/4 v10, 0x1

    .line 483
    :goto_7
    invoke-virtual {v15, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 484
    .line 485
    .line 486
    move-result-object v5

    .line 487
    check-cast v5, Lbc/g;

    .line 488
    .line 489
    iget-object v5, v5, Lbc/g;->t:Lg8/a;

    .line 490
    .line 491
    invoke-virtual {v5, v15}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 492
    .line 493
    .line 494
    move-result-object v5

    .line 495
    invoke-static {v15}, LXb/m;->b(Lz0/n;)Lw0/u5;

    .line 496
    .line 497
    .line 498
    move-result-object v11

    .line 499
    invoke-virtual {v15, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v2

    .line 503
    check-cast v2, Lbc/a;

    .line 504
    .line 505
    iget-wide v12, v2, Lbc/a;->l:J

    .line 506
    .line 507
    const/4 v2, 0x0

    .line 508
    const/4 v14, -0x2

    .line 509
    invoke-static {v11, v12, v13, v2, v14}, Lw0/u5;->b(Lw0/u5;JLp0/A0;I)Lw0/u5;

    .line 510
    .line 511
    .line 512
    move-result-object v14

    .line 513
    const v2, 0x3050709

    .line 514
    .line 515
    .line 516
    invoke-virtual {v15, v2}, Lz0/q;->P(I)V

    .line 517
    .line 518
    .line 519
    and-int/lit16 v2, v3, 0x380

    .line 520
    .line 521
    const/16 v13, 0x100

    .line 522
    .line 523
    if-ne v2, v13, :cond_f

    .line 524
    .line 525
    const/4 v2, 0x1

    .line 526
    goto :goto_8

    .line 527
    :cond_f
    move v2, v1

    .line 528
    :goto_8
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    move-result-object v11

    .line 532
    if-nez v2, :cond_10

    .line 533
    .line 534
    if-ne v11, v4, :cond_11

    .line 535
    .line 536
    :cond_10
    new-instance v11, LF7/r;

    .line 537
    .line 538
    const/4 v2, 0x5

    .line 539
    invoke-direct {v11, v7, v2}, LF7/r;-><init>(Ljava/lang/Object;I)V

    .line 540
    .line 541
    .line 542
    invoke-virtual {v15, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 543
    .line 544
    .line 545
    :cond_11
    move-object v2, v11

    .line 546
    check-cast v2, Loi/l;

    .line 547
    .line 548
    invoke-virtual {v15, v1}, Lz0/q;->Y(Z)V

    .line 549
    .line 550
    .line 551
    sget-object v6, Lcom/apple/android/music/collection/mediaapi/fragment/H;->b:LH0/h;

    .line 552
    .line 553
    and-int/lit8 v1, v3, 0x70

    .line 554
    .line 555
    const/high16 v3, 0x180000

    .line 556
    .line 557
    or-int v16, v1, v3

    .line 558
    .line 559
    const/4 v12, 0x0

    .line 560
    const/4 v13, 0x0

    .line 561
    const/4 v4, 0x0

    .line 562
    move-object v3, v5

    .line 563
    const/4 v5, 0x0

    .line 564
    const/4 v8, 0x0

    .line 565
    move-object v0, v9

    .line 566
    const/4 v9, 0x0

    .line 567
    move v7, v10

    .line 568
    const/4 v10, 0x0

    .line 569
    const/4 v11, 0x0

    .line 570
    const/16 v17, 0x0

    .line 571
    .line 572
    const/16 v18, 0x3f30

    .line 573
    .line 574
    move-object/from16 v1, p2

    .line 575
    .line 576
    invoke-static/range {v0 .. v18}, LXb/m;->a(LO0/i;Ljava/lang/String;Loi/l;Lz1/X;ILjava/lang/String;LH0/h;ZZZIILoi/a;Loi/p;Lw0/u5;Lz0/n;III)V

    .line 577
    .line 578
    .line 579
    const/4 v0, 0x1

    .line 580
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 581
    .line 582
    .line 583
    :goto_9
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 584
    .line 585
    .line 586
    move-result-object v6

    .line 587
    if-eqz v6, :cond_12

    .line 588
    .line 589
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/i0;

    .line 590
    .line 591
    move-object/from16 v1, p0

    .line 592
    .line 593
    move-object/from16 v2, p1

    .line 594
    .line 595
    move-object/from16 v3, p2

    .line 596
    .line 597
    move-object/from16 v4, p3

    .line 598
    .line 599
    move/from16 v5, p5

    .line 600
    .line 601
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/fragment/i0;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;LO0/i;Ljava/lang/String;Loi/l;I)V

    .line 602
    .line 603
    .line 604
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 605
    .line 606
    :cond_12
    return-void
.end method

.method public final x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->b:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final y1(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    :try_start_0
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p1, p1, LO4/w;->b:LR4/m;

    .line 13
    .line 14
    const v0, 0x7f0a0080

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, LR4/m;->e(I)LO4/s;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :catch_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    if-nez p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->endSession()V

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const v0, 0x7f0b008a

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    sget-object v0, LTa/s;->a:LTa/s;

    .line 44
    .line 45
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    int-to-long v2, p1

    .line 50
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    invoke-static {v1, v2, v3}, LTa/s;->g(LNj/G;J)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 57
    .line 58
    .line 59
    return-void
.end method
