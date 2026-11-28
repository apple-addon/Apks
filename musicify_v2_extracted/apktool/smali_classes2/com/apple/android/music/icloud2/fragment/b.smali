.class public final Lcom/apple/android/music/icloud2/fragment/b;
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
.field public final synthetic a:LT0/A;

.field public final synthetic b:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public constructor <init>(LT0/A;Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/b;->a:LT0/A;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/b;->b:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/icloud2/fragment/b;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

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
    move-object/from16 v13, p2

    .line 8
    .line 9
    check-cast v13, Lz0/n;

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
    const-string v3, "$this$PreferenceCard"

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
    invoke-interface {v13}, Lz0/n;->j()Z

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
    invoke-interface {v13}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_1

    .line 41
    .line 42
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 43
    .line 44
    iget-object v2, v0, Lcom/apple/android/music/icloud2/fragment/b;->a:LT0/A;

    .line 45
    .line 46
    invoke-static {v1, v2}, LT0/D;->a(LO0/i;LT0/A;)LO0/i;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    sget v1, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->g:I

    .line 51
    .line 52
    iget-object v1, v0, Lcom/apple/android/music/icloud2/fragment/b;->c:Lz0/t0;

    .line 53
    .line 54
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    check-cast v2, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 59
    .line 60
    iget-object v2, v2, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->a:Ljava/lang/String;

    .line 61
    .line 62
    iget-object v0, v0, Lcom/apple/android/music/icloud2/fragment/b;->b:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->A1()Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    const v3, -0x546087de

    .line 69
    .line 70
    .line 71
    invoke-interface {v13, v3}, Lz0/n;->P(I)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v13, v8}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 83
    .line 84
    if-nez v3, :cond_2

    .line 85
    .line 86
    if-ne v4, v14, :cond_3

    .line 87
    .line 88
    :cond_2
    new-instance v6, Lcom/apple/android/music/icloud2/fragment/a;

    .line 89
    .line 90
    const-string v11, "search(Ljava/lang/String;)V"

    .line 91
    .line 92
    const/4 v12, 0x0

    .line 93
    const/4 v7, 0x1

    .line 94
    const-class v9, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 95
    .line 96
    const-string v10, "search"

    .line 97
    .line 98
    invoke-direct/range {v6 .. v12}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    invoke-interface {v13, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    move-object v4, v6

    .line 105
    :cond_3
    check-cast v4, Lvi/g;

    .line 106
    .line 107
    invoke-interface {v13}, Lz0/n;->J()V

    .line 108
    .line 109
    .line 110
    const v3, 0x7f14053b

    .line 111
    .line 112
    .line 113
    invoke-static {v13, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    move-object v3, v4

    .line 118
    check-cast v3, Loi/l;

    .line 119
    .line 120
    const v4, -0x5460554a

    .line 121
    .line 122
    .line 123
    invoke-interface {v13, v4}, Lz0/n;->P(I)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v13, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    invoke-interface {v13, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    or-int/2addr v4, v6

    .line 135
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    if-nez v4, :cond_4

    .line 140
    .line 141
    if-ne v6, v14, :cond_5

    .line 142
    .line 143
    :cond_4
    new-instance v6, Landroidx/work/impl/utils/b;

    .line 144
    .line 145
    const/4 v4, 0x1

    .line 146
    invoke-direct {v6, v0, v4, v1}, Landroidx/work/impl/utils/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-interface {v13, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    :cond_5
    move-object v11, v6

    .line 153
    check-cast v11, Loi/a;

    .line 154
    .line 155
    invoke-interface {v13}, Lz0/n;->J()V

    .line 156
    .line 157
    .line 158
    const/4 v15, 0x0

    .line 159
    const/16 v16, 0x454

    .line 160
    .line 161
    const/4 v4, 0x0

    .line 162
    const/4 v6, 0x0

    .line 163
    const/4 v8, 0x0

    .line 164
    const/4 v9, 0x6

    .line 165
    const/4 v10, 0x7

    .line 166
    const/4 v12, 0x0

    .line 167
    const/high16 v14, 0x6c00000

    .line 168
    .line 169
    invoke-static/range {v2 .. v16}, La9/s;->c(Ljava/lang/String;Loi/l;LO0/i$a;LO0/i;Ljava/lang/String;Ljava/lang/String;ZIILoi/a;LH0/h;Lz0/n;III)V

    .line 170
    .line 171
    .line 172
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    return-object v0
.end method
