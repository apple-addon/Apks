.class public final Luc/c;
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
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Luc/c;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p1, p0, Luc/c;->b:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lz0/n;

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
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_6

    .line 25
    .line 26
    :cond_1
    :goto_0
    sget-object p2, Luc/J;->c:Luc/J;

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    sget-object v0, Luc/J;->e:LO2/e$a;

    .line 32
    .line 33
    const v1, 0x4f828278    # 4.379177E9f

    .line 34
    .line 35
    .line 36
    invoke-interface {p1, v1}, Lz0/n;->z(I)V

    .line 37
    .line 38
    .line 39
    const v1, -0x1fdef903

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v1}, Lz0/n;->z(I)V

    .line 43
    .line 44
    .line 45
    sget-object v1, LX2/j;->c:Lz0/T;

    .line 46
    .line 47
    invoke-interface {p1, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    if-eqz v1, :cond_8

    .line 52
    .line 53
    check-cast v1, LO2/e;

    .line 54
    .line 55
    invoke-interface {p1}, Lz0/n;->N()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v0}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-interface {p1}, Lz0/n;->N()V

    .line 63
    .line 64
    .line 65
    check-cast v0, Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {v0}, Lx9/a2;->c(Ljava/lang/String;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const/4 v1, 0x0

    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    move-object v2, v0

    .line 75
    check-cast v2, Ljava/util/Collection;

    .line 76
    .line 77
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-nez v2, :cond_2

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    move-object v0, v1

    .line 85
    :goto_1
    if-eqz v0, :cond_3

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_3
    iget-object v0, p0, Luc/c;->a:Ljava/util/List;

    .line 89
    .line 90
    :goto_2
    if-eqz v0, :cond_4

    .line 91
    .line 92
    invoke-virtual {p2, v0}, Luc/J;->j(Ljava/util/List;)Ljava/util/ArrayList;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    goto :goto_3

    .line 97
    :cond_4
    move-object p2, v1

    .line 98
    :goto_3
    const/4 v0, 0x6

    .line 99
    if-eqz p2, :cond_6

    .line 100
    .line 101
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_5

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_5
    const p0, 0x57ad1e45

    .line 109
    .line 110
    .line 111
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 112
    .line 113
    .line 114
    const/4 p0, 0x4

    .line 115
    invoke-static {p2, v1, p1, v0, p0}, Luc/G;->e(Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;II)V

    .line 116
    .line 117
    .line 118
    invoke-interface {p1}, Lz0/n;->J()V

    .line 119
    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_6
    :goto_4
    const v1, 0x57afe6e8

    .line 123
    .line 124
    .line 125
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 126
    .line 127
    .line 128
    sget-object v1, Lmc/O;->a:Lmc/O;

    .line 129
    .line 130
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    sget-object v1, LQb/a;->a:LQb/a;

    .line 134
    .line 135
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    invoke-static {}, LQb/a;->h()Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    iget-object p0, p0, Luc/c;->b:Landroid/content/Context;

    .line 143
    .line 144
    if-nez v1, :cond_7

    .line 145
    .line 146
    const v1, 0x7f140207

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    goto :goto_5

    .line 154
    :cond_7
    const v1, 0x7f140206

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    :goto_5
    const/4 v1, 0x0

    .line 162
    invoke-static {p2, p0, p1, v0, v1}, Luc/G;->e(Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;II)V

    .line 163
    .line 164
    .line 165
    invoke-interface {p1}, Lz0/n;->J()V

    .line 166
    .line 167
    .line 168
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 169
    .line 170
    return-object p0

    .line 171
    :cond_8
    new-instance p0, Ljava/lang/NullPointerException;

    .line 172
    .line 173
    const-string p1, "null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences"

    .line 174
    .line 175
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw p0
.end method
