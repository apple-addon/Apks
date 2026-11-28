.class public final Lcom/apple/android/music/replayinapp/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LX/K;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/Comparison;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:I

.field public final synthetic d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/replayinapp/a;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/List;ILjava/util/List;Ljava/util/List;Loi/l;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/Comparison;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;I",
            "Ljava/util/List<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Ljava/util/List<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/replayinapp/a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/c;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/replayinapp/c;->b:Ljava/util/List;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/replayinapp/c;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/replayinapp/c;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/replayinapp/c;->e:Ljava/util/List;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/replayinapp/c;->f:Loi/l;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/replayinapp/c;->g:Loi/l;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, LX/K;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    move-object v9, p3

    .line 10
    check-cast v9, Lz0/n;

    .line 11
    .line 12
    check-cast p4, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    const-string p3, "$this$HorizontalPager"

    .line 18
    .line 19
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/apple/android/music/replayinapp/c;->a:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    .line 29
    .line 30
    iget-object p2, p0, Lcom/apple/android/music/replayinapp/c;->b:Ljava/util/List;

    .line 31
    .line 32
    check-cast p2, Ljava/lang/Iterable;

    .line 33
    .line 34
    new-instance p3, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result p4

    .line 47
    if-eqz p4, :cond_1

    .line 48
    .line 49
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p4

    .line 53
    instance-of v0, p4, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 54
    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    new-instance p2, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    :cond_2
    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result p4

    .line 74
    if-eqz p4, :cond_3

    .line 75
    .line 76
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p4

    .line 80
    move-object v0, p4

    .line 81
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 82
    .line 83
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Comparison;->getType()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_2

    .line 96
    .line 97
    invoke-virtual {p2, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_3
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 102
    .line 103
    .line 104
    move-result p3

    .line 105
    const/4 p4, 0x2

    .line 106
    if-ne p3, p4, :cond_6

    .line 107
    .line 108
    const/4 p3, 0x0

    .line 109
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p3

    .line 113
    move-object v2, p3

    .line 114
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 115
    .line 116
    const/4 p3, 0x1

    .line 117
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    move-object v3, p2

    .line 122
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Comparison;->getTitle()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Comparison;->getType()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    const p2, 0x6f8d0469

    .line 133
    .line 134
    .line 135
    invoke-interface {v9, p2}, Lz0/n;->P(I)V

    .line 136
    .line 137
    .line 138
    invoke-interface {v9, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result p2

    .line 142
    iget-object p3, p0, Lcom/apple/android/music/replayinapp/c;->g:Loi/l;

    .line 143
    .line 144
    invoke-interface {v9, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result p4

    .line 148
    or-int/2addr p2, p4

    .line 149
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p4

    .line 153
    if-nez p2, :cond_4

    .line 154
    .line 155
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 156
    .line 157
    if-ne p4, p2, :cond_5

    .line 158
    .line 159
    :cond_4
    new-instance p4, LTa/Y;

    .line 160
    .line 161
    const/4 p2, 0x3

    .line 162
    invoke-direct {p4, p1, p2, p3}, LTa/Y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-interface {v9, p4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    :cond_5
    move-object v8, p4

    .line 169
    check-cast v8, Loi/a;

    .line 170
    .line 171
    invoke-interface {v9}, Lz0/n;->J()V

    .line 172
    .line 173
    .line 174
    iget-object v5, p0, Lcom/apple/android/music/replayinapp/c;->d:Ljava/util/List;

    .line 175
    .line 176
    iget-object v6, p0, Lcom/apple/android/music/replayinapp/c;->e:Ljava/util/List;

    .line 177
    .line 178
    iget-object v7, p0, Lcom/apple/android/music/replayinapp/c;->f:Loi/l;

    .line 179
    .line 180
    iget v4, p0, Lcom/apple/android/music/replayinapp/c;->c:I

    .line 181
    .line 182
    const/4 v10, 0x0

    .line 183
    invoke-static/range {v0 .. v10}, Lwa/v;->c(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Lcom/apple/android/music/mediaapi/models/MusicSummaries;ILjava/util/List;Ljava/util/List;Loi/l;Loi/a;Lz0/n;I)V

    .line 184
    .line 185
    .line 186
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 187
    .line 188
    return-object p0
.end method
