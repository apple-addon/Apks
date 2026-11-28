.class public final Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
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
            "LSa/Q;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;

.field public final synthetic c:Lz0/r0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;Ljava/util/List;Lz0/r0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$a;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$a;->b:Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$a;->c:Lz0/r0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const-string v0, "$this$item"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 p1, p3, 0x11

    .line 17
    .line 18
    const/16 p3, 0x10

    .line 19
    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_2

    .line 33
    .line 34
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 35
    .line 36
    sget-object p3, LRb/n;->d:Lz0/E1;

    .line 37
    .line 38
    invoke-interface {p2, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    check-cast p3, Lbc/a;

    .line 43
    .line 44
    iget-wide v0, p3, Lbc/a;->q:J

    .line 45
    .line 46
    sget-object p3, LRb/n;->f:Lz0/E1;

    .line 47
    .line 48
    invoke-interface {p2, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    check-cast p3, Lbc/f;

    .line 53
    .line 54
    iget-object p3, p3, Lbc/f;->i:La0/g;

    .line 55
    .line 56
    invoke-static {p1, v0, v1, p3}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    sget-object p3, LO0/c$a;->a:LO0/e;

    .line 61
    .line 62
    const/4 v0, 0x0

    .line 63
    invoke-static {p3, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    invoke-interface {p2}, Lz0/n;->m()J

    .line 68
    .line 69
    .line 70
    move-result-wide v1

    .line 71
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-interface {p2}, Lz0/n;->q()Lz0/J0;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-static {p1, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 84
    .line 85
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 89
    .line 90
    invoke-interface {p2}, Lz0/n;->k()Lz0/c;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    if-eqz v4, :cond_5

    .line 95
    .line 96
    invoke-interface {p2}, Lz0/n;->G()V

    .line 97
    .line 98
    .line 99
    invoke-interface {p2}, Lz0/n;->g()Z

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    if-eqz v4, :cond_2

    .line 104
    .line 105
    invoke-interface {p2, v3}, Lz0/n;->H(Loi/a;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    invoke-interface {p2}, Lz0/n;->r()V

    .line 110
    .line 111
    .line 112
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 113
    .line 114
    invoke-static {p3, v3, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 115
    .line 116
    .line 117
    sget-object p3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 118
    .line 119
    invoke-static {v2, p3, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 120
    .line 121
    .line 122
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object p3

    .line 126
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 127
    .line 128
    invoke-static {p2, p3, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 129
    .line 130
    .line 131
    sget-object p3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 132
    .line 133
    invoke-static {p2, p3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 134
    .line 135
    .line 136
    sget-object p3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 137
    .line 138
    invoke-static {p1, p3, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 139
    .line 140
    .line 141
    sget p1, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->g:I

    .line 142
    .line 143
    iget-object p1, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$a;->c:Lz0/r0;

    .line 144
    .line 145
    invoke-interface {p1}, Lz0/r0;->p()I

    .line 146
    .line 147
    .line 148
    move-result p3

    .line 149
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    .line 151
    .line 152
    move-result-object p3

    .line 153
    const v1, 0x796dc553

    .line 154
    .line 155
    .line 156
    invoke-interface {p2, v1}, Lz0/n;->P(I)V

    .line 157
    .line 158
    .line 159
    iget-object v1, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$a;->b:Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;

    .line 160
    .line 161
    invoke-interface {p2, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    or-int/2addr v2, v3

    .line 170
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    if-nez v2, :cond_3

    .line 175
    .line 176
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 177
    .line 178
    if-ne v3, v2, :cond_4

    .line 179
    .line 180
    :cond_3
    new-instance v3, LBa/g;

    .line 181
    .line 182
    const/4 v2, 0x4

    .line 183
    invoke-direct {v3, v1, v2, p1}, LBa/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    :cond_4
    check-cast v3, Loi/l;

    .line 190
    .line 191
    invoke-interface {p2}, Lz0/n;->J()V

    .line 192
    .line 193
    .line 194
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$a;->a:Ljava/util/List;

    .line 195
    .line 196
    invoke-static {p0, p3, v3, p2, v0}, LSb/x2;->a(Ljava/util/List;Ljava/io/Serializable;Loi/l;Lz0/n;I)V

    .line 197
    .line 198
    .line 199
    invoke-interface {p2}, Lz0/n;->u()V

    .line 200
    .line 201
    .line 202
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 203
    .line 204
    return-object p0

    .line 205
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 206
    .line 207
    .line 208
    const/4 p0, 0x0

    .line 209
    throw p0
.end method
