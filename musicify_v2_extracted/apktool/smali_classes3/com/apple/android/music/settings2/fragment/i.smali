.class public final Lcom/apple/android/music/settings2/fragment/i;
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
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LSa/e0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LF7/e;


# direct methods
.method public constructor <init>(Ljava/util/List;LF7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/i;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/settings2/fragment/i;->b:LF7/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v12, p2

    .line 8
    .line 9
    check-cast v12, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$GroupedSection"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v2, 0x11

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v12}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v12}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_1
    :goto_0
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/i;->a:Ljava/util/List;

    .line 43
    .line 44
    move-object v2, v1

    .line 45
    check-cast v2, Ljava/lang/Iterable;

    .line 46
    .line 47
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v15

    .line 51
    const/4 v2, 0x0

    .line 52
    move v3, v2

    .line 53
    :goto_1
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-eqz v4, :cond_6

    .line 58
    .line 59
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    add-int/lit8 v16, v3, 0x1

    .line 64
    .line 65
    if-ltz v3, :cond_5

    .line 66
    .line 67
    check-cast v4, LSa/e0;

    .line 68
    .line 69
    move v5, v3

    .line 70
    iget-object v3, v4, LSa/e0;->b:Ljava/lang/String;

    .line 71
    .line 72
    const v6, 0x48d6bcc5

    .line 73
    .line 74
    .line 75
    invoke-interface {v12, v6}, Lz0/n;->P(I)V

    .line 76
    .line 77
    .line 78
    iget-object v6, v0, Lcom/apple/android/music/settings2/fragment/i;->b:LF7/e;

    .line 79
    .line 80
    invoke-interface {v12, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    invoke-interface {v12, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    or-int/2addr v7, v8

    .line 89
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    if-nez v7, :cond_2

    .line 94
    .line 95
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 96
    .line 97
    if-ne v8, v7, :cond_3

    .line 98
    .line 99
    :cond_2
    new-instance v8, Lcom/apple/android/music/collection2/fragment/c;

    .line 100
    .line 101
    const/4 v7, 0x2

    .line 102
    invoke-direct {v8, v6, v7, v4}, Lcom/apple/android/music/collection2/fragment/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v12, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_3
    move-object v9, v8

    .line 109
    check-cast v9, Loi/a;

    .line 110
    .line 111
    invoke-interface {v12}, Lz0/n;->J()V

    .line 112
    .line 113
    .line 114
    const/16 v13, 0x6c00

    .line 115
    .line 116
    const/16 v14, 0x361

    .line 117
    .line 118
    move v6, v2

    .line 119
    const/4 v2, 0x0

    .line 120
    iget-object v4, v4, LSa/e0;->c:Ljava/lang/String;

    .line 121
    .line 122
    move v7, v5

    .line 123
    const/4 v5, 0x1

    .line 124
    move v8, v6

    .line 125
    const/4 v6, 0x1

    .line 126
    move v10, v7

    .line 127
    const/4 v7, 0x0

    .line 128
    move v11, v8

    .line 129
    const/4 v8, 0x0

    .line 130
    move/from16 v17, v10

    .line 131
    .line 132
    const/4 v10, 0x0

    .line 133
    move/from16 v18, v11

    .line 134
    .line 135
    const/4 v11, 0x0

    .line 136
    move/from16 v0, v17

    .line 137
    .line 138
    invoke-static/range {v2 .. v14}, LSb/S4;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;ZZZZLoi/a;LH0/h;LH0/h;Lz0/n;II)V

    .line 139
    .line 140
    .line 141
    const v2, 0x1ccdad9

    .line 142
    .line 143
    .line 144
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 145
    .line 146
    .line 147
    invoke-static {v1}, Lbi/o;->s(Ljava/util/List;)I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    const/4 v6, 0x0

    .line 152
    if-eq v0, v2, :cond_4

    .line 153
    .line 154
    invoke-static {v12, v6}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->d(Lz0/n;I)V

    .line 155
    .line 156
    .line 157
    :cond_4
    invoke-interface {v12}, Lz0/n;->J()V

    .line 158
    .line 159
    .line 160
    move-object/from16 v0, p0

    .line 161
    .line 162
    move v2, v6

    .line 163
    move/from16 v3, v16

    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_5
    invoke-static {}, Lbi/o;->z()V

    .line 167
    .line 168
    .line 169
    const/4 v0, 0x0

    .line 170
    throw v0

    .line 171
    :cond_6
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 172
    .line 173
    return-object v0
.end method
