.class public final Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->PageContent(Lz0/n;I)V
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
.field public final synthetic a:F

.field public final synthetic b:Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;


# direct methods
.method public constructor <init>(FLcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$d;->a:F

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$d;->b:Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LU/d;

    .line 3
    .line 4
    move-object/from16 v11, p2

    .line 5
    .line 6
    check-cast v11, Lz0/n;

    .line 7
    .line 8
    move-object/from16 v1, p3

    .line 9
    .line 10
    check-cast v1, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const-string v2, "$this$item"

    .line 17
    .line 18
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    and-int/lit8 v0, v1, 0x11

    .line 22
    .line 23
    const/16 v1, 0x10

    .line 24
    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    invoke-interface {v11}, Lz0/n;->j()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-interface {v11}, Lz0/n;->I()V

    .line 35
    .line 36
    .line 37
    goto/16 :goto_2

    .line 38
    .line 39
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 40
    .line 41
    iget v3, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$d;->a:F

    .line 42
    .line 43
    const/16 v6, 0xd

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    const/4 v4, 0x0

    .line 47
    const/4 v5, 0x0

    .line 48
    invoke-static/range {v1 .. v6}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 53
    .line 54
    invoke-interface {v11, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Lbc/a;

    .line 59
    .line 60
    iget-wide v1, v1, Lbc/a;->q:J

    .line 61
    .line 62
    sget-object v3, LRb/n;->f:Lz0/E1;

    .line 63
    .line 64
    invoke-interface {v11, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Lbc/f;

    .line 69
    .line 70
    iget-object v3, v3, Lbc/f;->i:La0/g;

    .line 71
    .line 72
    invoke-static {v0, v1, v2, v3}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    sget-object v1, LO0/c$a;->a:LO0/e;

    .line 77
    .line 78
    const/4 v2, 0x0

    .line 79
    invoke-static {v1, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-interface {v11}, Lz0/n;->m()J

    .line 84
    .line 85
    .line 86
    move-result-wide v2

    .line 87
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    invoke-interface {v11}, Lz0/n;->q()Lz0/J0;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-static {v0, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 100
    .line 101
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 105
    .line 106
    invoke-interface {v11}, Lz0/n;->k()Lz0/c;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    if-eqz v5, :cond_3

    .line 111
    .line 112
    invoke-interface {v11}, Lz0/n;->G()V

    .line 113
    .line 114
    .line 115
    invoke-interface {v11}, Lz0/n;->g()Z

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    if-eqz v5, :cond_2

    .line 120
    .line 121
    invoke-interface {v11, v4}, Lz0/n;->H(Loi/a;)V

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_2
    invoke-interface {v11}, Lz0/n;->r()V

    .line 126
    .line 127
    .line 128
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 129
    .line 130
    invoke-static {v1, v4, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 131
    .line 132
    .line 133
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 134
    .line 135
    invoke-static {v3, v1, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 136
    .line 137
    .line 138
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 143
    .line 144
    invoke-static {v11, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 145
    .line 146
    .line 147
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 148
    .line 149
    invoke-static {v11, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 150
    .line 151
    .line 152
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 153
    .line 154
    invoke-static {v0, v1, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 155
    .line 156
    .line 157
    const v0, 0x7f14093c

    .line 158
    .line 159
    .line 160
    invoke-static {v11, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$d;->b:Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;

    .line 165
    .line 166
    const v12, 0x30c00

    .line 167
    .line 168
    .line 169
    const/16 v13, 0x355

    .line 170
    .line 171
    const/4 v1, 0x0

    .line 172
    const/4 v3, 0x0

    .line 173
    const/4 v4, 0x1

    .line 174
    const/4 v5, 0x0

    .line 175
    const/4 v6, 0x1

    .line 176
    const/4 v7, 0x0

    .line 177
    iget-object v8, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->b:LBa/K;

    .line 178
    .line 179
    const/4 v9, 0x0

    .line 180
    const/4 v10, 0x0

    .line 181
    invoke-static/range {v1 .. v13}, LSb/S4;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;ZZZZLoi/a;LH0/h;LH0/h;Lz0/n;II)V

    .line 182
    .line 183
    .line 184
    invoke-interface {v11}, Lz0/n;->u()V

    .line 185
    .line 186
    .line 187
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 188
    .line 189
    return-object p0

    .line 190
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 191
    .line 192
    .line 193
    const/4 p0, 0x0

    .line 194
    throw p0
.end method
