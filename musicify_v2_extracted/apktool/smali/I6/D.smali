.class public final LI6/D;
.super LI6/V;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI6/V<",
        "Lcom/apple/android/medialibrary/results/SVMediaError;",
        ">;"
    }
.end annotation


# instance fields
.field public f:Landroid/content/Context;

.field public g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public h:LXh/c;

.field public i:LXh/c;

.field public j:Lcom/apple/android/medialibrary/library/a$b;

.field public k:Ljava/lang/String;


# direct methods
.method public static v(Ljava/io/File;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->isDirectory()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    array-length v0, p0

    .line 18
    const/4 v1, 0x0

    .line 19
    :goto_0
    if-ge v1, v0, :cond_1

    .line 20
    .line 21
    aget-object v2, p0, v1

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const-string v4, "MediaLibrary"

    .line 28
    .line 29
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    return-void
.end method


# virtual methods
.method public final t()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final u(Lzh/o;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI6/V;->c:LG6/g;

    .line 2
    .line 3
    invoke-interface {v0}, LG6/g;->state()Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IDLE:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 11
    .line 12
    iget-object v1, p0, LI6/D;->j:Lcom/apple/android/medialibrary/library/a$b;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Lcom/apple/android/medialibrary/library/a$b;->b(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/library/a$b;->a(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, LI6/D;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->reset()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    new-instance v3, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-direct {v3, v4}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, LI6/D;->f:Landroid/content/Context;

    .line 44
    .line 45
    invoke-static {v1}, LL6/a;->d(Landroid/content/Context;)LL6/a;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    new-instance v5, LB6/h;

    .line 50
    .line 51
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v4, v5}, LL6/a;->b(LB6/h;)V

    .line 55
    .line 56
    .line 57
    iget-object v4, v4, LL6/a;->a:Landroid/content/SharedPreferences;

    .line 58
    .line 59
    invoke-interface {v4}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    const-string v5, "cloud_revision"

    .line 64
    .line 65
    const-wide/16 v6, 0x0

    .line 66
    .line 67
    invoke-interface {v4, v5, v6, v7}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-interface {v4}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 72
    .line 73
    .line 74
    iget-object v4, p0, LI6/D;->k:Ljava/lang/String;

    .line 75
    .line 76
    if-eqz v4, :cond_1

    .line 77
    .line 78
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    const v6, 0x7f050008

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-eqz v5, :cond_0

    .line 90
    .line 91
    invoke-virtual {v1, v2}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    new-instance v4, Ljava/io/File;

    .line 100
    .line 101
    invoke-static {v2}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    sget-object v5, Ljava/io/File;->separator:Ljava/lang/String;

    .line 106
    .line 107
    const-string v6, "Fuse"

    .line 108
    .line 109
    invoke-static {v2, v5, v6}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-direct {v4, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-eqz v2, :cond_1

    .line 121
    .line 122
    invoke-static {v4}, LI6/D;->v(Ljava/io/File;)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_0
    new-instance v2, Ljava/io/File;

    .line 127
    .line 128
    invoke-direct {v2, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v2}, LI6/D;->v(Ljava/io/File;)V

    .line 132
    .line 133
    .line 134
    :cond_1
    :goto_0
    const-string v2, "context"

    .line 135
    .line 136
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-static {v1}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    const-string v4, "getInstance(...)"

    .line 144
    .line 145
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    const-string v5, "DeorphaningWorker"

    .line 149
    .line 150
    invoke-virtual {v2, v5}, LN5/Z;->c(Ljava/lang/String;)LM5/w;

    .line 151
    .line 152
    .line 153
    invoke-static {v1}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    const-string v5, "RefreshMetadataWorker"

    .line 161
    .line 162
    invoke-virtual {v2, v5}, LN5/Z;->c(Ljava/lang/String;)LM5/w;

    .line 163
    .line 164
    .line 165
    invoke-static {v1}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    const-string v4, "UpdateSubsPlaylistsWrk"

    .line 173
    .line 174
    invoke-virtual {v2, v4}, LN5/Z;->c(Ljava/lang/String;)LM5/w;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    sget-object v4, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 182
    .line 183
    if-ne v2, v4, :cond_2

    .line 184
    .line 185
    sget-object v2, LG6/f;->INSTANCE:LG6/f;

    .line 186
    .line 187
    invoke-virtual {v2, v1}, LG6/f;->e(Landroid/content/Context;)V

    .line 188
    .line 189
    .line 190
    :cond_2
    iget-object v1, p0, LI6/D;->h:LXh/c;

    .line 191
    .line 192
    invoke-virtual {v1}, LXh/c;->q()Z

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    if-eqz v2, :cond_3

    .line 197
    .line 198
    invoke-virtual {v1, v0}, LXh/c;->c(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    :cond_3
    invoke-virtual {v1}, LXh/c;->b()V

    .line 202
    .line 203
    .line 204
    iget-object v0, p0, LI6/D;->i:LXh/c;

    .line 205
    .line 206
    invoke-virtual {v0}, LXh/c;->b()V

    .line 207
    .line 208
    .line 209
    iget-object p0, p0, LI6/V;->d:LAh/b;

    .line 210
    .line 211
    if-eqz p0, :cond_4

    .line 212
    .line 213
    invoke-interface {p0}, LAh/b;->e()Z

    .line 214
    .line 215
    .line 216
    move-result p0

    .line 217
    if-eqz p0, :cond_4

    .line 218
    .line 219
    return-void

    .line 220
    :cond_4
    invoke-interface {p1, v3}, Lzh/o;->onSuccess(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    return-void
.end method
