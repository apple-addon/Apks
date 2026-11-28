.class public final synthetic Landroidx/work/impl/utils/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/work/impl/utils/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/work/impl/utils/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/work/impl/utils/b;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Landroidx/work/impl/utils/b;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, Landroidx/work/impl/utils/b;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, Landroidx/work/impl/utils/b;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, LD7/q;

    .line 12
    .line 13
    iget-object p0, v2, LD7/q;->a:Lz0/t0;

    .line 14
    .line 15
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, LD7/e;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    check-cast v1, LD7/h;

    .line 24
    .line 25
    const-string v2, "row"

    .line 26
    .line 27
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, v1, LD7/h;->a:LD7/s;

    .line 31
    .line 32
    iget-object p0, p0, LD7/e;->a:Ljava/util/Set;

    .line 33
    .line 34
    invoke-interface {p0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-ne p0, v0, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v0, 0x0

    .line 42
    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :pswitch_0
    check-cast v2, Lz0/D1;

    .line 48
    .line 49
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Ljava/lang/Number;

    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    check-cast v1, Lz0/D1;

    .line 60
    .line 61
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Ljava/lang/Number;

    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    mul-float/2addr v0, p0

    .line 72
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0

    .line 77
    :pswitch_1
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 78
    .line 79
    check-cast v1, Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;

    .line 80
    .line 81
    invoke-static {v2, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->r1(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;)Lkotlin/Unit;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :pswitch_2
    sget p0, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;->f:I

    .line 87
    .line 88
    check-cast v2, LVb/B;

    .line 89
    .line 90
    check-cast v1, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment$a;

    .line 91
    .line 92
    invoke-virtual {v2, v1}, LVb/B;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    return-object p0

    .line 98
    :pswitch_3
    sget p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->g:I

    .line 99
    .line 100
    check-cast v1, Lz0/t0;

    .line 101
    .line 102
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    check-cast p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 107
    .line 108
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->a:Ljava/lang/String;

    .line 109
    .line 110
    const-string v0, "target"

    .line 111
    .line 112
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-lez v0, :cond_1

    .line 120
    .line 121
    sget-object v0, Landroid/util/Patterns;->EMAIL_ADDRESS:Ljava/util/regex/Pattern;

    .line 122
    .line 123
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    if-eqz p0, :cond_1

    .line 132
    .line 133
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    check-cast p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 138
    .line 139
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->a:Ljava/lang/String;

    .line 140
    .line 141
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 146
    .line 147
    iget-object v0, v0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->a:Ljava/lang/String;

    .line 148
    .line 149
    check-cast v2, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 150
    .line 151
    invoke-virtual {v2, p0, v0}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->y1(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    .line 156
    return-object p0

    .line 157
    :pswitch_4
    check-cast v2, LN5/Z;

    .line 158
    .line 159
    iget-object p0, v2, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 160
    .line 161
    const-string v3, "getWorkDatabase(...)"

    .line 162
    .line 163
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    new-instance v3, LN5/W;

    .line 167
    .line 168
    check-cast v1, Ljava/lang/String;

    .line 169
    .line 170
    invoke-direct {v3, p0, v1, v2, v0}, LN5/W;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0, v3}, Landroidx/room/w;->runInTransaction(Ljava/lang/Runnable;)V

    .line 174
    .line 175
    .line 176
    iget-object p0, v2, LN5/Z;->b:Landroidx/work/a;

    .line 177
    .line 178
    iget-object v0, v2, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 179
    .line 180
    iget-object v1, v2, LN5/Z;->e:Ljava/util/List;

    .line 181
    .line 182
    invoke-static {p0, v0, v1}, LN5/u;->b(Landroidx/work/a;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 183
    .line 184
    .line 185
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 186
    .line 187
    return-object p0

    .line 188
    nop

    .line 189
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
