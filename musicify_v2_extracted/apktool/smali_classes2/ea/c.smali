.class public final Lea/c;
.super Landroidx/recyclerview/widget/m$e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/m$e<",
        "Lfa/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lea/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lea/c;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/recyclerview/widget/m$e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lea/c;->a:Lea/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 2

    .line 1
    check-cast p1, Lfa/a;

    .line 2
    .line 3
    check-cast p2, Lfa/a;

    .line 4
    .line 5
    const-string p0, "oldItem"

    .line 6
    .line 7
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string p0, "newItem"

    .line 11
    .line 12
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    instance-of p0, p1, Lfa/e;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    instance-of p0, p2, Lfa/e;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    check-cast p1, Lfa/e;

    .line 24
    .line 25
    check-cast p2, Lfa/e;

    .line 26
    .line 27
    iget-object p0, p1, Lfa/e;->b:Lz3/w;

    .line 28
    .line 29
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 30
    .line 31
    iget-object p1, p0, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 32
    .line 33
    iget-object p2, p2, Lfa/e;->b:Lz3/w;

    .line 34
    .line 35
    iget-object p2, p2, Lz3/w;->d:Lz3/y;

    .line 36
    .line 37
    iget-object v0, p2, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 38
    .line 39
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_5

    .line 44
    .line 45
    iget-object p1, p0, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 46
    .line 47
    iget-object v0, p2, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 48
    .line 49
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_5

    .line 54
    .line 55
    iget-object p1, p2, Lz3/y;->n:Landroid/net/Uri;

    .line 56
    .line 57
    iget-object p0, p0, Lz3/y;->n:Landroid/net/Uri;

    .line 58
    .line 59
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_5

    .line 64
    .line 65
    goto/16 :goto_0

    .line 66
    .line 67
    :cond_0
    instance-of p0, p1, Lfa/d;

    .line 68
    .line 69
    if-eqz p0, :cond_1

    .line 70
    .line 71
    instance-of p0, p2, Lfa/d;

    .line 72
    .line 73
    if-eqz p0, :cond_1

    .line 74
    .line 75
    check-cast p1, Lfa/d;

    .line 76
    .line 77
    check-cast p2, Lfa/d;

    .line 78
    .line 79
    iget-object p0, p1, Lfa/d;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 80
    .line 81
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iget-object p2, p2, Lfa/d;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 86
    .line 87
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-eqz p1, :cond_5

    .line 96
    .line 97
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-eqz p1, :cond_5

    .line 110
    .line 111
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result p0

    .line 123
    if-eqz p0, :cond_5

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_1
    instance-of p0, p1, Lfa/c;

    .line 127
    .line 128
    iget v0, p1, Lfa/a;->a:I

    .line 129
    .line 130
    iget v1, p2, Lfa/a;->a:I

    .line 131
    .line 132
    if-eqz p0, :cond_2

    .line 133
    .line 134
    instance-of p0, p2, Lfa/c;

    .line 135
    .line 136
    if-eqz p0, :cond_2

    .line 137
    .line 138
    if-ne v0, v1, :cond_5

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_2
    instance-of p0, p1, Lfa/g;

    .line 142
    .line 143
    if-eqz p0, :cond_3

    .line 144
    .line 145
    instance-of p0, p2, Lfa/g;

    .line 146
    .line 147
    if-eqz p0, :cond_3

    .line 148
    .line 149
    check-cast p1, Lfa/g;

    .line 150
    .line 151
    iget-object p0, p1, Lfa/g;->b:Landroidx/lifecycle/H;

    .line 152
    .line 153
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    check-cast p2, Lfa/g;

    .line 158
    .line 159
    iget-object p1, p2, Lfa/g;->b:Landroidx/lifecycle/H;

    .line 160
    .line 161
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result p0

    .line 169
    return p0

    .line 170
    :cond_3
    instance-of p0, p1, Lfa/f;

    .line 171
    .line 172
    if-eqz p0, :cond_4

    .line 173
    .line 174
    instance-of p0, p2, Lfa/f;

    .line 175
    .line 176
    if-eqz p0, :cond_4

    .line 177
    .line 178
    check-cast p1, Lfa/f;

    .line 179
    .line 180
    iget-object p0, p1, Lfa/f;->b:Landroidx/lifecycle/H;

    .line 181
    .line 182
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    check-cast p2, Lfa/f;

    .line 187
    .line 188
    iget-object p1, p2, Lfa/f;->b:Landroidx/lifecycle/H;

    .line 189
    .line 190
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result p0

    .line 198
    return p0

    .line 199
    :cond_4
    if-ne v0, v1, :cond_5

    .line 200
    .line 201
    :goto_0
    const/4 p0, 0x1

    .line 202
    return p0

    .line 203
    :cond_5
    const/4 p0, 0x0

    .line 204
    return p0
.end method

.method public final b(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 3

    .line 1
    check-cast p1, Lfa/a;

    .line 2
    .line 3
    check-cast p2, Lfa/a;

    .line 4
    .line 5
    const-string p0, "oldItem"

    .line 6
    .line 7
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string p0, "newItem"

    .line 11
    .line 12
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    instance-of p0, p1, Lfa/e;

    .line 16
    .line 17
    if-eqz p0, :cond_2

    .line 18
    .line 19
    instance-of p0, p2, Lfa/e;

    .line 20
    .line 21
    if-eqz p0, :cond_2

    .line 22
    .line 23
    check-cast p1, Lfa/e;

    .line 24
    .line 25
    iget-object p0, p1, Lfa/e;->b:Lz3/w;

    .line 26
    .line 27
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 28
    .line 29
    iget-object p0, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    const-string v0, "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"

    .line 33
    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 37
    .line 38
    .line 39
    move-result-wide v1

    .line 40
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    move-object p0, p1

    .line 46
    :goto_0
    check-cast p2, Lfa/e;

    .line 47
    .line 48
    iget-object p2, p2, Lfa/e;->b:Lz3/w;

    .line 49
    .line 50
    iget-object p2, p2, Lz3/w;->d:Lz3/y;

    .line 51
    .line 52
    iget-object p2, p2, Lz3/y;->J:Landroid/os/Bundle;

    .line 53
    .line 54
    if-eqz p2, :cond_1

    .line 55
    .line 56
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 57
    .line 58
    .line 59
    move-result-wide p1

    .line 60
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    :cond_1
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    return p0

    .line 69
    :cond_2
    instance-of p0, p1, Lfa/d;

    .line 70
    .line 71
    if-eqz p0, :cond_3

    .line 72
    .line 73
    instance-of p0, p2, Lfa/d;

    .line 74
    .line 75
    if-eqz p0, :cond_3

    .line 76
    .line 77
    check-cast p1, Lfa/d;

    .line 78
    .line 79
    iget-object p0, p1, Lfa/d;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 80
    .line 81
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    check-cast p2, Lfa/d;

    .line 86
    .line 87
    iget-object p1, p2, Lfa/d;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 88
    .line 89
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    return p0

    .line 98
    :cond_3
    instance-of p0, p1, Lfa/c;

    .line 99
    .line 100
    if-eqz p0, :cond_4

    .line 101
    .line 102
    instance-of p0, p2, Lfa/c;

    .line 103
    .line 104
    if-eqz p0, :cond_4

    .line 105
    .line 106
    check-cast p1, Lfa/c;

    .line 107
    .line 108
    check-cast p2, Lfa/c;

    .line 109
    .line 110
    iget p0, p1, Lfa/c;->b:I

    .line 111
    .line 112
    iget p1, p2, Lfa/c;->b:I

    .line 113
    .line 114
    if-ne p0, p1, :cond_5

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_4
    iget p0, p1, Lfa/a;->a:I

    .line 118
    .line 119
    iget p1, p2, Lfa/a;->a:I

    .line 120
    .line 121
    if-ne p0, p1, :cond_5

    .line 122
    .line 123
    :goto_1
    const/4 p0, 0x1

    .line 124
    return p0

    .line 125
    :cond_5
    const/4 p0, 0x0

    .line 126
    return p0
.end method
