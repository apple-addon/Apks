.class public final Lcom/apple/android/music/icloud2/fragment/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz0/t0;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/g;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/g;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    check-cast v2, LS/A;

    .line 7
    .line 8
    move-object/from16 v14, p2

    .line 9
    .line 10
    check-cast v14, Lz0/n;

    .line 11
    .line 12
    move-object/from16 v3, p3

    .line 13
    .line 14
    check-cast v3, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const-string v4, "$this$PreferenceCard"

    .line 21
    .line 22
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    and-int/lit8 v2, v3, 0x11

    .line 26
    .line 27
    const/16 v3, 0x10

    .line 28
    .line 29
    if-ne v2, v3, :cond_1

    .line 30
    .line 31
    invoke-interface {v14}, Lz0/n;->j()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-interface {v14}, Lz0/n;->I()V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_1

    .line 42
    .line 43
    :cond_1
    :goto_0
    sget v2, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;->f:I

    .line 44
    .line 45
    iget-object v2, v0, Lcom/apple/android/music/icloud2/fragment/g;->a:Lz0/t0;

    .line 46
    .line 47
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Ljava/lang/String;

    .line 52
    .line 53
    const v4, -0x76f5a42a

    .line 54
    .line 55
    .line 56
    invoke-interface {v14, v4}, Lz0/n;->P(I)V

    .line 57
    .line 58
    .line 59
    invoke-interface {v14, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 68
    .line 69
    if-nez v4, :cond_2

    .line 70
    .line 71
    if-ne v5, v6, :cond_3

    .line 72
    .line 73
    :cond_2
    new-instance v5, LSa/L;

    .line 74
    .line 75
    const/4 v4, 0x1

    .line 76
    invoke-direct {v5, v2, v4}, LSa/L;-><init>(Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    invoke-interface {v14, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    :cond_3
    move-object v4, v5

    .line 83
    check-cast v4, Loi/l;

    .line 84
    .line 85
    invoke-interface {v14}, Lz0/n;->J()V

    .line 86
    .line 87
    .line 88
    const v2, 0x7f1404a6

    .line 89
    .line 90
    .line 91
    invoke-static {v14, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v8

    .line 95
    const/16 v16, 0x0

    .line 96
    .line 97
    const/16 v17, 0x71c

    .line 98
    .line 99
    const/4 v5, 0x0

    .line 100
    move-object v2, v6

    .line 101
    const/4 v6, 0x0

    .line 102
    const/4 v7, 0x0

    .line 103
    const/4 v9, 0x1

    .line 104
    const/4 v10, 0x7

    .line 105
    const/4 v11, 0x0

    .line 106
    const/4 v12, 0x0

    .line 107
    const/4 v13, 0x0

    .line 108
    const/high16 v15, 0xd80000

    .line 109
    .line 110
    invoke-static/range {v3 .. v17}, La9/s;->c(Ljava/lang/String;Loi/l;LO0/i$a;LO0/i;Ljava/lang/String;Ljava/lang/String;ZIILoi/a;LH0/h;Lz0/n;III)V

    .line 111
    .line 112
    .line 113
    invoke-static {v14, v1}, La9/s;->b(Lz0/n;I)V

    .line 114
    .line 115
    .line 116
    iget-object v0, v0, Lcom/apple/android/music/icloud2/fragment/g;->b:Lz0/t0;

    .line 117
    .line 118
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    check-cast v3, Ljava/lang/String;

    .line 123
    .line 124
    const v4, -0x76f57543

    .line 125
    .line 126
    .line 127
    invoke-interface {v14, v4}, Lz0/n;->P(I)V

    .line 128
    .line 129
    .line 130
    invoke-interface {v14, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    if-nez v4, :cond_4

    .line 139
    .line 140
    if-ne v5, v2, :cond_5

    .line 141
    .line 142
    :cond_4
    new-instance v5, Lb9/q;

    .line 143
    .line 144
    invoke-direct {v5, v0, v1}, Lb9/q;-><init>(Lz0/t0;I)V

    .line 145
    .line 146
    .line 147
    invoke-interface {v14, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    :cond_5
    move-object v4, v5

    .line 151
    check-cast v4, Loi/l;

    .line 152
    .line 153
    invoke-interface {v14}, Lz0/n;->J()V

    .line 154
    .line 155
    .line 156
    const v0, 0x7f140376

    .line 157
    .line 158
    .line 159
    invoke-static {v14, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    const/16 v16, 0x0

    .line 164
    .line 165
    const/16 v17, 0x61c

    .line 166
    .line 167
    const/4 v5, 0x0

    .line 168
    const/4 v6, 0x0

    .line 169
    const/4 v7, 0x0

    .line 170
    const/4 v9, 0x1

    .line 171
    const/4 v10, 0x7

    .line 172
    const/4 v11, 0x7

    .line 173
    const/4 v12, 0x0

    .line 174
    const/4 v13, 0x0

    .line 175
    const/high16 v15, 0x6d80000

    .line 176
    .line 177
    invoke-static/range {v3 .. v17}, La9/s;->c(Ljava/lang/String;Loi/l;LO0/i$a;LO0/i;Ljava/lang/String;Ljava/lang/String;ZIILoi/a;LH0/h;Lz0/n;III)V

    .line 178
    .line 179
    .line 180
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 181
    .line 182
    return-object v0
.end method
