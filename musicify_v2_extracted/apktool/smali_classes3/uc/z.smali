.class public final Luc/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/t0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/ArrayList;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Luc/z;->a:Ljava/util/ArrayList;

    .line 5
    .line 6
    iput-object p1, p0, Luc/z;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Luc/z;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Luc/z;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_1
    :goto_0
    iget-object p1, p0, Luc/z;->a:Ljava/util/ArrayList;

    .line 28
    .line 29
    if-eqz p1, :cond_7

    .line 30
    .line 31
    iget-object p2, p0, Luc/z;->c:Lz0/t0;

    .line 32
    .line 33
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    check-cast p2, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_6

    .line 44
    .line 45
    new-instance v5, Lmc/E;

    .line 46
    .line 47
    iget-object p2, p0, Luc/z;->d:Lz0/t0;

    .line 48
    .line 49
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Lmc/O$d;

    .line 54
    .line 55
    iget-object v0, v0, Lmc/O$d;->c:Ljava/lang/String;

    .line 56
    .line 57
    if-nez v0, :cond_3

    .line 58
    .line 59
    invoke-static {p1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lmc/H;

    .line 64
    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    iget-object v0, v0, Lmc/H;->a:Ljava/lang/String;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    const/4 v0, 0x0

    .line 71
    :goto_1
    if-nez v0, :cond_3

    .line 72
    .line 73
    const-string v0, ""

    .line 74
    .line 75
    :cond_3
    move-object v6, v0

    .line 76
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Lmc/O$d;

    .line 81
    .line 82
    iget-object v7, v0, Lmc/O$d;->a:Ljava/lang/String;

    .line 83
    .line 84
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Lmc/O$d;

    .line 89
    .line 90
    iget-object v8, v0, Lmc/O$d;->e:Ljava/lang/String;

    .line 91
    .line 92
    invoke-static {p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Lmc/H;

    .line 97
    .line 98
    iget-object v9, v0, Lmc/H;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 99
    .line 100
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    check-cast p2, Lmc/O$d;

    .line 105
    .line 106
    iget-object v10, p2, Lmc/O$d;->b:Ljava/lang/String;

    .line 107
    .line 108
    iget-object p0, p0, Luc/z;->b:Landroid/content/Context;

    .line 109
    .line 110
    const p2, 0x7f1401f9

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v11

    .line 117
    invoke-direct/range {v5 .. v11}, Lmc/E;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-static {v5}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    check-cast p0, Ljava/util/Collection;

    .line 125
    .line 126
    new-instance p2, Ljava/util/ArrayList;

    .line 127
    .line 128
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 129
    .line 130
    .line 131
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    :cond_4
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_5

    .line 140
    .line 141
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    move-object v1, v0

    .line 146
    check-cast v1, Lmc/H;

    .line 147
    .line 148
    iget-object v1, v1, Lmc/H;->a:Ljava/lang/String;

    .line 149
    .line 150
    iget-object v2, v5, Lmc/E;->a:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    if-nez v1, :cond_4

    .line 157
    .line 158
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_5
    invoke-static {p2, p0}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    :cond_6
    move-object v0, p1

    .line 167
    sget-object v3, Luc/a;->a:LH0/h;

    .line 168
    .line 169
    const/4 v1, 0x0

    .line 170
    const/16 v5, 0x6000

    .line 171
    .line 172
    const/4 v2, 0x0

    .line 173
    invoke-static/range {v0 .. v5}, Lpc/c0;->a(Ljava/util/List;LX2/s;LO1/f;Loi/q;Lz0/n;I)V

    .line 174
    .line 175
    .line 176
    :cond_7
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    return-object p0
.end method
