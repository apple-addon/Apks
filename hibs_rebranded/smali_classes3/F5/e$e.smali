.class public LF5/e$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF5/e$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF5/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LF5/e;


# direct methods
.method public constructor <init>(LF5/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF5/e$e;->a:LF5/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LF5/c;ZZ)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "LF5/c;",
            "ZZ)",
            "Ljava/util/List<",
            "LK5/g<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "key_detail"

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    if-eqz p4, :cond_0

    .line 12
    .line 13
    new-instance p3, LL5/a;

    .line 14
    .line 15
    invoke-virtual {p2}, LF5/c;->c()Ljava/util/HashMap;

    .line 16
    .line 17
    .line 18
    move-result-object p4

    .line 19
    const/4 v3, 0x6

    .line 20
    invoke-direct {p3, p1, p4, v3}, LL5/a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    new-instance p3, LL5/d;

    .line 27
    .line 28
    invoke-virtual {p2}, LF5/c;->e()Ljava/util/HashMap;

    .line 29
    .line 30
    .line 31
    move-result-object p4

    .line 32
    invoke-direct {p3, p1, p4, v3}, LL5/d;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    new-instance p3, LL5/c;

    .line 39
    .line 40
    invoke-direct {p3, p1, v3}, LL5/c;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    new-instance p3, LL5/a;

    .line 47
    .line 48
    invoke-virtual {p2}, LF5/c;->c()Ljava/util/HashMap;

    .line 49
    .line 50
    .line 51
    move-result-object p4

    .line 52
    invoke-direct {p3, p1, p4, v2}, LL5/a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    new-instance p3, LL5/f;

    .line 59
    .line 60
    invoke-virtual {p2}, LF5/c;->g()Ljava/util/HashMap;

    .line 61
    .line 62
    .line 63
    move-result-object p4

    .line 64
    invoke-direct {p3, p1, p4, v2}, LL5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2}, LF5/c;->f()Ljava/util/HashMap;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    invoke-virtual {p3}, Ljava/util/HashMap;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result p3

    .line 78
    if-nez p3, :cond_1

    .line 79
    .line 80
    invoke-virtual {p2}, LF5/c;->f()Ljava/util/HashMap;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    invoke-virtual {p3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p3

    .line 88
    check-cast p3, Ljava/lang/CharSequence;

    .line 89
    .line 90
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 91
    .line 92
    .line 93
    move-result p3

    .line 94
    if-nez p3, :cond_1

    .line 95
    .line 96
    new-instance p3, LL5/e;

    .line 97
    .line 98
    invoke-virtual {p2}, LF5/c;->f()Ljava/util/HashMap;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-direct {p3, p1, p2, v2}, LL5/e;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_0
    if-eqz p3, :cond_1

    .line 110
    .line 111
    new-instance p3, LL5/c;

    .line 112
    .line 113
    invoke-direct {p3, p1, v2}, LL5/c;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    new-instance p3, LL5/a;

    .line 120
    .line 121
    invoke-virtual {p2}, LF5/c;->c()Ljava/util/HashMap;

    .line 122
    .line 123
    .line 124
    move-result-object p4

    .line 125
    invoke-direct {p3, p1, p4, v2}, LL5/a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    new-instance p3, LL5/d;

    .line 132
    .line 133
    invoke-virtual {p2}, LF5/c;->e()Ljava/util/HashMap;

    .line 134
    .line 135
    .line 136
    move-result-object p4

    .line 137
    invoke-direct {p3, p1, p4, v2}, LL5/d;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    new-instance p3, LL5/f;

    .line 144
    .line 145
    invoke-virtual {p2}, LF5/c;->g()Ljava/util/HashMap;

    .line 146
    .line 147
    .line 148
    move-result-object p4

    .line 149
    invoke-direct {p3, p1, p4, v2}, LL5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    invoke-virtual {p2}, LF5/c;->f()Ljava/util/HashMap;

    .line 156
    .line 157
    .line 158
    move-result-object p3

    .line 159
    invoke-virtual {p3}, Ljava/util/HashMap;->isEmpty()Z

    .line 160
    .line 161
    .line 162
    move-result p3

    .line 163
    if-nez p3, :cond_1

    .line 164
    .line 165
    invoke-virtual {p2}, LF5/c;->f()Ljava/util/HashMap;

    .line 166
    .line 167
    .line 168
    move-result-object p3

    .line 169
    invoke-virtual {p3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p3

    .line 173
    check-cast p3, Ljava/lang/CharSequence;

    .line 174
    .line 175
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 176
    .line 177
    .line 178
    move-result p3

    .line 179
    if-nez p3, :cond_1

    .line 180
    .line 181
    new-instance p3, LL5/e;

    .line 182
    .line 183
    invoke-virtual {p2}, LF5/c;->f()Ljava/util/HashMap;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    invoke-direct {p3, p1, p2, v2}, LL5/e;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    :cond_1
    :goto_0
    return-object v0
.end method
