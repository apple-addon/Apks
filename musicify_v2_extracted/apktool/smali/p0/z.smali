.class public final Lp0/z;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/E1;

.field public static final b:Lp0/y;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LQ7/f;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, LQ7/f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/E1;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lp0/z;->a:Lz0/E1;

    .line 13
    .line 14
    new-instance v0, Lp0/y;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lp0/z;->b:Lp0/y;

    .line 20
    .line 21
    return-void
.end method

.method public static final a(Ld0/a;Landroid/content/Context;ZLjava/lang/CharSequence;Lz1/W;Lp0/s;Loi/l;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld0/a;",
            "Landroid/content/Context;",
            "Z",
            "Ljava/lang/CharSequence;",
            "Lz1/W;",
            "Lp0/s;",
            "Loi/l<",
            "-",
            "Ld0/a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p3, :cond_a

    .line 2
    .line 3
    if-eqz p4, :cond_a

    .line 4
    .line 5
    if-eqz p5, :cond_a

    .line 6
    .line 7
    instance-of v0, p5, Lp0/x;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_5

    .line 12
    .line 13
    :cond_0
    check-cast p5, Lp0/x;

    .line 14
    .line 15
    iget-object v0, p5, Lp0/x;->e:LZj/c;

    .line 16
    .line 17
    invoke-virtual {v0}, LZj/c;->f()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x0

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    iget-object v1, p5, Lp0/x;->g:Lz0/C0;

    .line 26
    .line 27
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lp0/e0;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    iget-wide v3, v1, Lp0/e0;->b:J

    .line 36
    .line 37
    iget-wide v5, p4, Lz1/W;->a:J

    .line 38
    .line 39
    invoke-static {v5, v6, v3, v4}, Lz1/W;->c(JJ)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_2

    .line 44
    .line 45
    iget-object v3, v1, Lp0/e0;->a:Ljava/lang/CharSequence;

    .line 46
    .line 47
    invoke-static {p3, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_2

    .line 52
    .line 53
    iget-object v1, v1, Lp0/e0;->c:Landroid/view/textclassifier/TextClassification;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    move-object v1, v2

    .line 57
    :goto_0
    invoke-virtual {v0, v2}, LZj/c;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    move-object v2, v1

    .line 61
    :goto_1
    if-nez v2, :cond_3

    .line 62
    .line 63
    invoke-interface {p6, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_3
    invoke-virtual {v2}, Landroid/view/textclassifier/TextClassification;->getActions()Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Ljava/util/Collection;

    .line 72
    .line 73
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    iget-object p5, p5, Lp0/x;->h:Ljava/lang/Object;

    .line 78
    .line 79
    const/4 v1, 0x0

    .line 80
    if-nez v0, :cond_4

    .line 81
    .line 82
    new-instance v0, Le0/h;

    .line 83
    .line 84
    invoke-direct {v0, p5, v2, v1}, Le0/h;-><init>(Ljava/lang/Object;Landroid/view/textclassifier/TextClassification;I)V

    .line 85
    .line 86
    .line 87
    iget-object v3, p0, Ld0/a;->a:LF/H;

    .line 88
    .line 89
    invoke-virtual {v3, v0}, LF/H;->g(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    invoke-virtual {v2}, Landroid/view/textclassifier/TextClassification;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    if-nez v0, :cond_5

    .line 98
    .line 99
    invoke-virtual {v2}, Landroid/view/textclassifier/TextClassification;->getLabel()Ljava/lang/CharSequence;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-nez v0, :cond_7

    .line 108
    .line 109
    :cond_5
    invoke-virtual {v2}, Landroid/view/textclassifier/TextClassification;->getIntent()Landroid/content/Intent;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-nez v0, :cond_6

    .line 114
    .line 115
    invoke-virtual {v2}, Landroid/view/textclassifier/TextClassification;->getOnClickListener()Landroid/view/View$OnClickListener;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    if-eqz v0, :cond_7

    .line 120
    .line 121
    :cond_6
    new-instance v0, Le0/h;

    .line 122
    .line 123
    const/4 v3, -0x1

    .line 124
    invoke-direct {v0, p5, v2, v3}, Le0/h;-><init>(Ljava/lang/Object;Landroid/view/textclassifier/TextClassification;I)V

    .line 125
    .line 126
    .line 127
    iget-object v3, p0, Ld0/a;->a:LF/H;

    .line 128
    .line 129
    invoke-virtual {v3, v0}, LF/H;->g(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    :cond_7
    :goto_2
    invoke-interface {p6, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2}, Landroid/view/textclassifier/TextClassification;->getActions()Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object p6

    .line 139
    move-object v0, p6

    .line 140
    check-cast v0, Ljava/util/Collection;

    .line 141
    .line 142
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    :goto_3
    if-ge v1, v0, :cond_9

    .line 147
    .line 148
    invoke-interface {p6, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    check-cast v3, Landroid/app/RemoteAction;

    .line 153
    .line 154
    if-lez v1, :cond_8

    .line 155
    .line 156
    new-instance v3, Le0/h;

    .line 157
    .line 158
    invoke-direct {v3, p5, v2, v1}, Le0/h;-><init>(Ljava/lang/Object;Landroid/view/textclassifier/TextClassification;I)V

    .line 159
    .line 160
    .line 161
    iget-object v4, p0, Ld0/a;->a:LF/H;

    .line 162
    .line 163
    invoke-virtual {v4, v3}, LF/H;->g(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :cond_8
    add-int/lit8 v1, v1, 0x1

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_9
    :goto_4
    iget-wide v7, p4, Lz1/W;->a:J

    .line 170
    .line 171
    move-object v3, p0

    .line 172
    move-object v4, p1

    .line 173
    move v5, p2

    .line 174
    move-object v6, p3

    .line 175
    invoke-static/range {v3 .. v8}, Lc0/d;->a(Ld0/a;Landroid/content/Context;ZLjava/lang/CharSequence;J)V

    .line 176
    .line 177
    .line 178
    return-void

    .line 179
    :cond_a
    :goto_5
    invoke-interface {p6, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    if-eqz p3, :cond_b

    .line 183
    .line 184
    if-eqz p4, :cond_b

    .line 185
    .line 186
    iget-wide p4, p4, Lz1/W;->a:J

    .line 187
    .line 188
    invoke-static/range {p0 .. p5}, Lc0/d;->a(Ld0/a;Landroid/content/Context;ZLjava/lang/CharSequence;J)V

    .line 189
    .line 190
    .line 191
    :cond_b
    return-void
.end method

.method public static final b(Lp0/C;LG1/c;Lz0/n;)Lp0/s;
    .locals 4

    .line 1
    const v0, 0x19a9604b

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/content/Context;

    .line 14
    .line 15
    sget-object v1, Lp0/z;->a:Lz0/E1;

    .line 16
    .line 17
    invoke-interface {p2, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lei/e;

    .line 22
    .line 23
    invoke-interface {p2, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-interface {p2, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    or-int/2addr v2, v3

    .line 32
    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    or-int/2addr v2, v3

    .line 37
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-nez v2, :cond_0

    .line 42
    .line 43
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 44
    .line 45
    if-ne v3, v2, :cond_1

    .line 46
    .line 47
    :cond_0
    sget-object v2, Lp0/z;->b:Lp0/y;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    new-instance v3, Lp0/x;

    .line 53
    .line 54
    invoke-direct {v3, v1, v0, p0, p1}, Lp0/x;-><init>(Lei/e;Landroid/content/Context;Lp0/C;LG1/c;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    check-cast v3, Lp0/s;

    .line 61
    .line 62
    invoke-interface {p2}, Lz0/n;->J()V

    .line 63
    .line 64
    .line 65
    return-object v3
.end method
