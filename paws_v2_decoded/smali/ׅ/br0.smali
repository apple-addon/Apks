.class public final Lׅ/br0;
.super Lׅ/c4;
.source "_"

# interfaces
.implements Lׅ/v51;
.implements Lׅ/y51;


# instance fields
.field public final O:Landroid/graphics/drawable/Drawable;

.field public final synthetic o:Lcom/maxmpz/audioplayer/widget/MediaRouteChooserListLayout;

.field public final p:Landroid/graphics/drawable/Drawable;

.field public final О:Landroid/graphics/drawable/Drawable;

.field public о:Ljava/util/ArrayList;

.field public final р:Landroid/graphics/drawable/Drawable;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/widget/MediaRouteChooserListLayout;Landroid/content/Context;Lׅ/u62;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lׅ/br0;->o:Lcom/maxmpz/audioplayer/widget/MediaRouteChooserListLayout;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Lׅ/c4;-><init>(Landroid/content/Context;Lׅ/u62;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const p2, 0x7f0105a7

    .line 11
    .line 12
    .line 13
    const p3, 0x7f0105a6

    .line 14
    .line 15
    .line 16
    const v0, 0x7f0105a3

    .line 17
    .line 18
    .line 19
    const v1, 0x7f0105aa

    .line 20
    .line 21
    .line 22
    filled-new-array {v0, v1, p2, p3}, [I

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p1, p2}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/4 p2, 0x0

    .line 31
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iput-object p2, p0, Lׅ/br0;->р:Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    const/4 p2, 0x1

    .line 38
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    iput-object p2, p0, Lׅ/br0;->p:Landroid/graphics/drawable/Drawable;

    .line 43
    .line 44
    const/4 p2, 0x2

    .line 45
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    iput-object p2, p0, Lׅ/br0;->О:Landroid/graphics/drawable/Drawable;

    .line 50
    .line 51
    const/4 p2, 0x3

    .line 52
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    iput-object p2, p0, Lׅ/br0;->O:Landroid/graphics/drawable/Drawable;

    .line 57
    .line 58
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 59
    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public final o(I)I
    .locals 0

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const p1, 0x7f04004f

    .line 4
    .line 5
    .line 6
    return p1

    .line 7
    :cond_0
    invoke-super {p0, p1}, Lׅ/c4;->o(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public final В(JIIIZ)I
    .locals 0

    .line 1
    long-to-int p2, p1

    .line 2
    return p2
.end method

.method public final О(Lׅ/s51;Landroid/view/View;II)V
    .locals 9

    .line 1
    const/4 p1, -0x4

    .line 2
    if-ne p4, p1, :cond_0

    .line 3
    .line 4
    goto/16 :goto_8

    .line 5
    .line 6
    :cond_0
    iget-object p1, p0, Lׅ/br0;->о:Ljava/util/ArrayList;

    .line 7
    .line 8
    instance-of p3, p2, Lׅ/h61;

    .line 9
    .line 10
    if-eqz p3, :cond_a

    .line 11
    .line 12
    if-ltz p4, :cond_a

    .line 13
    .line 14
    if-eqz p1, :cond_a

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    if-ge p4, p3, :cond_a

    .line 21
    .line 22
    move-object p3, p2

    .line 23
    check-cast p3, Lׅ/h61;

    .line 24
    .line 25
    instance-of v0, p2, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    move-object v0, p2

    .line 31
    check-cast v0, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 32
    .line 33
    iput-boolean v1, v0, Lcom/maxmpz/widget/player/list/AAItemView;->W:Z

    .line 34
    .line 35
    :cond_1
    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lׅ/tr0;

    .line 40
    .line 41
    iget-object v6, p1, Lׅ/tr0;->A:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v0, p1, Lׅ/tr0;->О:Landroid/os/Bundle;

    .line 44
    .line 45
    invoke-static {v0}, Lcom/google/android/gms/cast/CastDevice;->B(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const/4 v2, 0x0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    iget-object v0, v0, Lcom/google/android/gms/cast/CastDevice;->X:Ljava/net/InetAddress;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    move-object v7, v0

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    move-object v7, v2

    .line 61
    :goto_0
    iget-boolean v0, p1, Lׅ/tr0;->X:Z

    .line 62
    .line 63
    invoke-virtual {p2, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 64
    .line 65
    .line 66
    const-string p2, ""

    .line 67
    .line 68
    const-string v3, "MediaRouteChooserListLayout"

    .line 69
    .line 70
    const-string v4, "Failed to load "

    .line 71
    .line 72
    iget-object v5, p1, Lׅ/tr0;->Х:Landroid/net/Uri;

    .line 73
    .line 74
    if-eqz v5, :cond_6

    .line 75
    .line 76
    :try_start_0
    iget-object v0, p0, Lׅ/br0;->o:Lcom/maxmpz/audioplayer/widget/MediaRouteChooserListLayout;

    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0, v5}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 87
    .line 88
    .line 89
    move-result-object v8
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 90
    :try_start_1
    invoke-static {v8, v2}, Landroid/graphics/drawable/Drawable;->createFromStream(Ljava/io/InputStream;Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    .line 91
    .line 92
    .line 93
    move-result-object v2
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    if-eqz v2, :cond_4

    .line 95
    .line 96
    if-eqz v8, :cond_3

    .line 97
    .line 98
    :try_start_2
    invoke-virtual {v8}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 99
    .line 100
    .line 101
    :cond_3
    :goto_1
    move-object v8, v2

    .line 102
    goto/16 :goto_7

    .line 103
    .line 104
    :catch_0
    move-exception v0

    .line 105
    move-object p1, v0

    .line 106
    invoke-static {v3, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_4
    if-eqz v8, :cond_6

    .line 111
    .line 112
    :try_start_3
    invoke-virtual {v8}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 113
    .line 114
    .line 115
    goto :goto_5

    .line 116
    :catch_1
    move-exception v0

    .line 117
    invoke-static {v3, p2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 118
    .line 119
    .line 120
    goto :goto_5

    .line 121
    :catchall_0
    move-exception v0

    .line 122
    move-object p1, v0

    .line 123
    move-object v2, v8

    .line 124
    goto :goto_3

    .line 125
    :catch_2
    move-exception v0

    .line 126
    move-object v2, v8

    .line 127
    goto :goto_2

    .line 128
    :catchall_1
    move-exception v0

    .line 129
    move-object p1, v0

    .line 130
    goto :goto_3

    .line 131
    :catch_3
    move-exception v0

    .line 132
    :goto_2
    :try_start_4
    new-instance v8, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {v8, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    invoke-static {v3, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 145
    .line 146
    .line 147
    if-eqz v2, :cond_6

    .line 148
    .line 149
    :try_start_5
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    .line 150
    .line 151
    .line 152
    goto :goto_5

    .line 153
    :goto_3
    if-eqz v2, :cond_5

    .line 154
    .line 155
    :try_start_6
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4

    .line 156
    .line 157
    .line 158
    goto :goto_4

    .line 159
    :catch_4
    move-exception v0

    .line 160
    move-object p3, v0

    .line 161
    invoke-static {v3, p2, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 162
    .line 163
    .line 164
    :cond_5
    :goto_4
    throw p1

    .line 165
    :cond_6
    :goto_5
    iget p2, p1, Lׅ/tr0;->H:I

    .line 166
    .line 167
    if-eq p2, v1, :cond_9

    .line 168
    .line 169
    const/4 v0, 0x2

    .line 170
    if-eq p2, v0, :cond_8

    .line 171
    .line 172
    iget-object p1, p1, Lׅ/tr0;->o:Ljava/util/ArrayList;

    .line 173
    .line 174
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    if-nez p1, :cond_7

    .line 179
    .line 180
    iget-object p1, p0, Lׅ/br0;->O:Landroid/graphics/drawable/Drawable;

    .line 181
    .line 182
    :goto_6
    move-object v2, p1

    .line 183
    goto :goto_1

    .line 184
    :cond_7
    iget-object p1, p0, Lׅ/br0;->р:Landroid/graphics/drawable/Drawable;

    .line 185
    .line 186
    goto :goto_6

    .line 187
    :cond_8
    iget-object p1, p0, Lׅ/br0;->О:Landroid/graphics/drawable/Drawable;

    .line 188
    .line 189
    goto :goto_6

    .line 190
    :cond_9
    iget-object p1, p0, Lׅ/br0;->p:Landroid/graphics/drawable/Drawable;

    .line 191
    .line 192
    goto :goto_6

    .line 193
    :goto_7
    int-to-long v3, p4

    .line 194
    move-object v2, p3

    .line 195
    check-cast v2, Lcom/maxmpz/widget/player/list/TextItemView;

    .line 196
    .line 197
    move v5, p4

    .line 198
    invoke-virtual/range {v2 .. v8}, Lcom/maxmpz/widget/player/list/TextItemView;->B1(JILjava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V

    .line 199
    .line 200
    .line 201
    :cond_a
    :goto_8
    return-void
.end method

.method public final х(I)J
    .locals 2

    .line 1
    int-to-long v0, p1

    .line 2
    return-wide v0
.end method
