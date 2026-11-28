.class public final Lcom/apple/android/music/library3/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LV/v;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:LCk/c0;

.field public final synthetic c:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

.field public final synthetic d:LSb/F5;

.field public final synthetic e:Loi/a;

.field public final synthetic f:Z

.field public final synthetic g:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/util/List;LCk/c0;Lcom/apple/android/music/library3/LibraryComposeContentFragment;LSb/F5;Loi/a;ZLjava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/r;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/r;->b:LCk/c0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/r;->c:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/r;->d:LSb/F5;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/library3/r;->e:Loi/a;

    .line 13
    .line 14
    iput-boolean p6, p0, Lcom/apple/android/music/library3/r;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/library3/r;->g:Ljava/util/List;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LV/v;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v7

    .line 10
    check-cast p3, Lz0/n;

    .line 11
    .line 12
    check-cast p4, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    and-int/lit8 p2, p1, 0x6

    .line 19
    .line 20
    const/4 p4, 0x2

    .line 21
    if-nez p2, :cond_1

    .line 22
    .line 23
    invoke-interface {p3, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    const/4 p2, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move p2, p4

    .line 32
    :goto_0
    or-int/2addr p2, p1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move p2, p1

    .line 35
    :goto_1
    and-int/lit8 p1, p1, 0x30

    .line 36
    .line 37
    if-nez p1, :cond_3

    .line 38
    .line 39
    invoke-interface {p3, v7}, Lz0/n;->e(I)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    const/16 p1, 0x20

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 p1, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr p2, p1

    .line 51
    :cond_3
    and-int/lit16 p1, p2, 0x93

    .line 52
    .line 53
    const/16 v1, 0x92

    .line 54
    .line 55
    const/4 v9, 0x1

    .line 56
    if-eq p1, v1, :cond_4

    .line 57
    .line 58
    move p1, v9

    .line 59
    goto :goto_3

    .line 60
    :cond_4
    const/4 p1, 0x0

    .line 61
    :goto_3
    and-int/lit8 v1, p2, 0x1

    .line 62
    .line 63
    invoke-interface {p3, v1, p1}, Lz0/n;->s(IZ)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_5

    .line 68
    .line 69
    iget-object p1, p0, Lcom/apple/android/music/library3/r;->a:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {p1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    move-object v2, p1

    .line 76
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 77
    .line 78
    const p1, -0x7e2bd403

    .line 79
    .line 80
    .line 81
    invoke-interface {p3, p1}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    new-instance v3, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    const-string v4, "library-pin_item-key-type:"

    .line 95
    .line 96
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string p1, "-pid:"

    .line 103
    .line 104
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 115
    .line 116
    const v3, 0x7f0700e6

    .line 117
    .line 118
    .line 119
    invoke-static {p3, v3}, LE1/M;->f(Lz0/n;I)F

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    int-to-float p4, p4

    .line 124
    div-float/2addr v3, p4

    .line 125
    const/4 p4, 0x0

    .line 126
    invoke-static {v1, p4, v3, v9}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 127
    .line 128
    .line 129
    move-result-object p4

    .line 130
    new-instance v1, Lcom/apple/android/music/library3/v;

    .line 131
    .line 132
    iget-object v4, p0, Lcom/apple/android/music/library3/r;->d:LSb/F5;

    .line 133
    .line 134
    iget-object v8, p0, Lcom/apple/android/music/library3/r;->g:Ljava/util/List;

    .line 135
    .line 136
    iget-object v3, p0, Lcom/apple/android/music/library3/r;->c:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 137
    .line 138
    iget-object v5, p0, Lcom/apple/android/music/library3/r;->e:Loi/a;

    .line 139
    .line 140
    iget-boolean v6, p0, Lcom/apple/android/music/library3/r;->f:Z

    .line 141
    .line 142
    invoke-direct/range {v1 .. v8}, Lcom/apple/android/music/library3/v;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/library3/LibraryComposeContentFragment;LSb/F5;Loi/a;ZILjava/util/List;)V

    .line 143
    .line 144
    .line 145
    const v2, -0x7d142c62

    .line 146
    .line 147
    .line 148
    invoke-static {v2, v9, v1, p3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    and-int/lit8 p2, p2, 0xe

    .line 153
    .line 154
    const/high16 v1, 0x180000

    .line 155
    .line 156
    or-int v8, p2, v1

    .line 157
    .line 158
    iget-object v1, p0, Lcom/apple/android/music/library3/r;->b:LCk/c0;

    .line 159
    .line 160
    const/16 v9, 0x18

    .line 161
    .line 162
    const/4 v4, 0x0

    .line 163
    const/4 v5, 0x0

    .line 164
    move-object v2, p1

    .line 165
    move-object v7, p3

    .line 166
    move-object v3, p4

    .line 167
    invoke-static/range {v0 .. v9}, LCk/Y;->a(LV/v;LCk/c0;Ljava/lang/String;LO0/i;ZLO0/i;LH0/h;Lz0/n;II)V

    .line 168
    .line 169
    .line 170
    invoke-interface {v7}, Lz0/n;->J()V

    .line 171
    .line 172
    .line 173
    goto :goto_4

    .line 174
    :cond_5
    move-object v7, p3

    .line 175
    invoke-interface {v7}, Lz0/n;->I()V

    .line 176
    .line 177
    .line 178
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 179
    .line 180
    return-object p0
.end method
