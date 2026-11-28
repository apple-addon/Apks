.class public final Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "",
        "valueSelected",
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
.field public static final synthetic g:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public b:I

.field public c:I

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LSa/Q;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$c;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$c;-><init>(Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$d;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$d;-><init>(Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$e;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$e;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$f;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$f;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$g;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$g;-><init>(Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 50
    .line 51
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->d:Ljava/util/List;

    .line 52
    .line 53
    const-string v0, ""

    .line 54
    .line 55
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->e:Ljava/lang/String;

    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 13

    .line 1
    const v1, -0x39408ab0

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    new-array v2, v1, [Ljava/lang/Object;

    .line 9
    .line 10
    const v3, 0x399ee82e

    .line 11
    .line 12
    .line 13
    invoke-interface {p1, v3}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 25
    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    if-ne v4, v5, :cond_1

    .line 29
    .line 30
    :cond_0
    new-instance v4, Lcom/apple/android/music/library2/q;

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    invoke-direct {v4, p0, v3}, Lcom/apple/android/music/library2/q;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    check-cast v4, Loi/a;

    .line 40
    .line 41
    invoke-interface {p1}, Lz0/n;->J()V

    .line 42
    .line 43
    .line 44
    invoke-static {v2, v4, p1, v1}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lz0/r0;

    .line 49
    .line 50
    invoke-static {p1}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 51
    .line 52
    .line 53
    move-result-object v12

    .line 54
    iget-object v3, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->d:Ljava/util/List;

    .line 55
    .line 56
    const v4, 0x399f0168

    .line 57
    .line 58
    .line 59
    invoke-interface {p1, v4}, Lz0/n;->P(I)V

    .line 60
    .line 61
    .line 62
    if-nez v3, :cond_2

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    const/4 v4, 0x3

    .line 66
    invoke-static {v1, p1, v4}, LU/O;->a(ILz0/n;I)LU/L;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 71
    .line 72
    const/4 v8, 0x6

    .line 73
    const/4 v10, 0x0

    .line 74
    invoke-static {v7, v12, v10, v8}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    sget-object v8, LSb/v;->a:LSb/v;

    .line 79
    .line 80
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    const/16 v8, 0x180

    .line 84
    .line 85
    invoke-static {v1, v10, p1, v8, v4}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    sget-object v4, LRb/n;->c:Lz0/E1;

    .line 90
    .line 91
    invoke-interface {p1, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    check-cast v4, Lbc/l;

    .line 96
    .line 97
    iget v4, v4, Lbc/l;->b:F

    .line 98
    .line 99
    const/4 v8, 0x2

    .line 100
    invoke-static {v4, v8}, LS/O0;->a(FI)LS/T0;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-static {v1, v4, p1}, LO2/j;->j(LS/T0;LS/R0;Lz0/n;)LS/T0;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    const v4, 0x76df8027

    .line 109
    .line 110
    .line 111
    invoke-interface {p1, v4}, Lz0/n;->P(I)V

    .line 112
    .line 113
    .line 114
    invoke-interface {p1, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    invoke-interface {p1, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v8

    .line 122
    or-int/2addr v4, v8

    .line 123
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    or-int/2addr v4, v8

    .line 128
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    if-nez v4, :cond_3

    .line 133
    .line 134
    if-ne v8, v5, :cond_4

    .line 135
    .line 136
    :cond_3
    new-instance v8, Lcom/apple/android/music/settings2/fragment/B;

    .line 137
    .line 138
    invoke-direct {v8, p0, v3, v2}, Lcom/apple/android/music/settings2/fragment/B;-><init>(Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;Ljava/util/List;Lz0/r0;)V

    .line 139
    .line 140
    .line 141
    invoke-interface {p1, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_4
    check-cast v8, Loi/l;

    .line 145
    .line 146
    invoke-interface {p1}, Lz0/n;->J()V

    .line 147
    .line 148
    .line 149
    move-object v2, v1

    .line 150
    move-object v1, v6

    .line 151
    const/4 v6, 0x0

    .line 152
    move-object v0, v7

    .line 153
    const/4 v7, 0x0

    .line 154
    const/4 v3, 0x0

    .line 155
    const/4 v4, 0x0

    .line 156
    const/4 v5, 0x0

    .line 157
    const/4 v10, 0x0

    .line 158
    const/16 v11, 0x1f8

    .line 159
    .line 160
    move-object v9, p1

    .line 161
    invoke-static/range {v0 .. v11}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 162
    .line 163
    .line 164
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 165
    .line 166
    :goto_0
    invoke-interface {p1}, Lz0/n;->J()V

    .line 167
    .line 168
    .line 169
    sget-object v0, LRb/n;->b:Lz0/E1;

    .line 170
    .line 171
    invoke-virtual {v0, v12}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    sget-object v1, Lcom/apple/android/music/settings2/fragment/u;->a:LH0/h;

    .line 176
    .line 177
    const/16 v2, 0x38

    .line 178
    .line 179
    invoke-static {v0, v1, p1, v2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 180
    .line 181
    .line 182
    invoke-interface {p1}, Lz0/n;->J()V

    .line 183
    .line 184
    .line 185
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const-string v0, "default_value"

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->b:I

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireArguments()Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-string v0, "selected_value"

    .line 22
    .line 23
    iget v1, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->b:I

    .line 24
    .line 25
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput p1, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->c:I

    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireArguments()Landroid/os/Bundle;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string v0, "preference_key"

    .line 36
    .line 37
    const-string v1, ""

    .line 38
    .line 39
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->e:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-lez p1, :cond_3

    .line 50
    .line 51
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireArguments()Landroid/os/Bundle;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const-string v0, "requireArguments(...)"

    .line 56
    .line 57
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    sget-object v0, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 61
    .line 62
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 63
    .line 64
    const/16 v1, 0x21

    .line 65
    .line 66
    const/4 v2, 0x0

    .line 67
    if-lt v0, v1, :cond_0

    .line 68
    .line 69
    invoke-static {p1}, Lcom/apple/android/music/utils/X;->a(Landroid/os/Bundle;)[Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, [Landroid/os/Parcelable;

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_0
    const-string v0, "entries"

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelableArray(Ljava/lang/String;)[Landroid/os/Parcelable;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    move-object p1, v2

    .line 86
    :goto_0
    check-cast p1, [LSa/Q;

    .line 87
    .line 88
    if-eqz p1, :cond_2

    .line 89
    .line 90
    invoke-static {p1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    goto :goto_1

    .line 95
    :cond_2
    move-object p1, v2

    .line 96
    :goto_1
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->d:Ljava/util/List;

    .line 97
    .line 98
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireArguments()Landroid/os/Bundle;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    const-string v0, "preference_description"

    .line 103
    .line 104
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->f:Ljava/lang/String;

    .line 109
    .line 110
    return-void

    .line 111
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 112
    .line 113
    const-string p1, "ListPreferenceFragment requires ARG_PREFERENCE_KEY in its arguments bundle"

    .line 114
    .line 115
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw p0
.end method
