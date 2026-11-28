.class public final Lcom/apple/android/music/profiles/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/W$d;

.field public final synthetic b:LZb/g;

.field public final synthetic c:LZb/g;

.field public final synthetic d:Lcom/apple/android/music/profiles/D;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles/W$d;LZb/g;LZb/g;Lcom/apple/android/music/profiles/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/P;->a:Lcom/apple/android/music/profiles/W$d;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/P;->b:LZb/g;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/P;->c:LZb/g;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/profiles/P;->d:Lcom/apple/android/music/profiles/D;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LU/d;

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
    check-cast p3, Lz0/n;

    .line 10
    .line 11
    check-cast p4, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p4

    .line 17
    const-string v0, "$this$items"

    .line 18
    .line 19
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 p1, p4, 0x30

    .line 23
    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    invoke-interface {p3, p2}, Lz0/n;->e(I)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    const/16 p1, 0x20

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/16 p1, 0x10

    .line 36
    .line 37
    :goto_0
    or-int/2addr p4, p1

    .line 38
    :cond_1
    and-int/lit16 p1, p4, 0x91

    .line 39
    .line 40
    const/16 p4, 0x90

    .line 41
    .line 42
    if-ne p1, p4, :cond_3

    .line 43
    .line 44
    invoke-interface {p3}, Lz0/n;->j()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-interface {p3}, Lz0/n;->I()V

    .line 52
    .line 53
    .line 54
    goto :goto_4

    .line 55
    :cond_3
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/profiles/P;->a:Lcom/apple/android/music/profiles/W$d;

    .line 56
    .line 57
    iget-object p4, p1, Lcom/apple/android/music/profiles/W$d;->d:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {p4, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    check-cast p2, Lcom/apple/android/music/profiles/o0;

    .line 64
    .line 65
    const p4, 0xf5bc2b2

    .line 66
    .line 67
    .line 68
    invoke-interface {p3, p4}, Lz0/n;->P(I)V

    .line 69
    .line 70
    .line 71
    iget-object p4, p2, Lcom/apple/android/music/profiles/o0;->a:Ljava/lang/String;

    .line 72
    .line 73
    const-string v0, "playlists"

    .line 74
    .line 75
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result p4

    .line 79
    if-eqz p4, :cond_4

    .line 80
    .line 81
    const p4, 0x7f14080c

    .line 82
    .line 83
    .line 84
    invoke-static {p3, p4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p4

    .line 88
    goto :goto_2

    .line 89
    :cond_4
    iget-object p4, p2, Lcom/apple/android/music/profiles/o0;->b:Ljava/lang/String;

    .line 90
    .line 91
    :goto_2
    invoke-interface {p3}, Lz0/n;->J()V

    .line 92
    .line 93
    .line 94
    const v0, 0xf5bd970

    .line 95
    .line 96
    .line 97
    invoke-interface {p3, v0}, Lz0/n;->P(I)V

    .line 98
    .line 99
    .line 100
    iget-boolean v0, p2, Lcom/apple/android/music/profiles/o0;->n:Z

    .line 101
    .line 102
    invoke-interface {p3, v0}, Lz0/n;->c(Z)Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    if-nez v1, :cond_5

    .line 111
    .line 112
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 113
    .line 114
    if-ne v2, v1, :cond_6

    .line 115
    .line 116
    :cond_5
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-interface {p3, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_6
    check-cast v2, Ljava/lang/Boolean;

    .line 124
    .line 125
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    invoke-interface {p3}, Lz0/n;->J()V

    .line 130
    .line 131
    .line 132
    if-eqz v0, :cond_7

    .line 133
    .line 134
    iget-object v0, p0, Lcom/apple/android/music/profiles/P;->b:LZb/g;

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/profiles/P;->c:LZb/g;

    .line 138
    .line 139
    :goto_3
    sget-object v1, LRb/n;->h:Lz0/E1;

    .line 140
    .line 141
    invoke-virtual {v1, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    new-instance v1, Lcom/apple/android/music/profiles/O;

    .line 146
    .line 147
    iget-object p0, p0, Lcom/apple/android/music/profiles/P;->d:Lcom/apple/android/music/profiles/D;

    .line 148
    .line 149
    invoke-direct {v1, p2, p4, p0, p1}, Lcom/apple/android/music/profiles/O;-><init>(Lcom/apple/android/music/profiles/o0;Ljava/lang/String;Lcom/apple/android/music/profiles/D;Lcom/apple/android/music/profiles/W$d;)V

    .line 150
    .line 151
    .line 152
    const p0, 0x72e01251

    .line 153
    .line 154
    .line 155
    const/4 p1, 0x1

    .line 156
    invoke-static {p0, p1, v1, p3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    const/16 p1, 0x38

    .line 161
    .line 162
    invoke-static {v0, p0, p3, p1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 163
    .line 164
    .line 165
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    .line 167
    return-object p0
.end method
