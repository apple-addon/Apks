.class public final synthetic LCk/z0;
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
    iput p2, p0, LCk/z0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/z0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LCk/z0;->c:Ljava/lang/Object;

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
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LCk/z0;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, LCk/z0;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LCk/z0;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, LD7/r;

    .line 12
    .line 13
    iget-object p0, v2, LD7/r;->b:Lz0/t0;

    .line 14
    .line 15
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Ljava/util/Set;

    .line 20
    .line 21
    check-cast v1, LD7/n;

    .line 22
    .line 23
    iget-object v0, v1, LD7/n;->a:Ljava/lang/String;

    .line 24
    .line 25
    invoke-interface {p0, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_0
    check-cast v2, LU/L;

    .line 35
    .line 36
    invoke-virtual {v2}, LU/L;->c()Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-nez p0, :cond_0

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance p0, Lw0/o1;

    .line 45
    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-direct {p0, v2, v3}, Lw0/o1;-><init>(LU/L;Lkotlin/coroutines/Continuation;)V

    .line 48
    .line 49
    .line 50
    const/4 v2, 0x3

    .line 51
    check-cast v1, LNj/G;

    .line 52
    .line 53
    invoke-static {v1, v3, v3, p0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 54
    .line 55
    .line 56
    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :pswitch_1
    check-cast v2, Ljava/lang/String;

    .line 62
    .line 63
    check-cast v1, Ljava/lang/Exception;

    .line 64
    .line 65
    invoke-static {v2, v1}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->d(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :pswitch_2
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 71
    .line 72
    check-cast v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 73
    .line 74
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->updatePinItemNewPositions()V

    .line 79
    .line 80
    .line 81
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->f()V

    .line 82
    .line 83
    .line 84
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 85
    .line 86
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 87
    .line 88
    const/4 v10, 0x0

    .line 89
    const-string v11, "contextualAction"

    .line 90
    .line 91
    move-object v3, v1

    .line 92
    check-cast v3, Landroid/content/Context;

    .line 93
    .line 94
    const-string v6, "Done"

    .line 95
    .line 96
    const/4 v7, 0x0

    .line 97
    const/4 v8, 0x0

    .line 98
    const/4 v9, 0x0

    .line 99
    invoke-static/range {v3 .. v11}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    return-object p0

    .line 105
    :pswitch_3
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 106
    .line 107
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 108
    .line 109
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->clearSelectedIdsForDeletion()V

    .line 114
    .line 115
    .line 116
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 117
    .line 118
    check-cast v1, Loi/l;

    .line 119
    .line 120
    invoke-interface {v1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0

    .line 126
    :pswitch_4
    check-cast v2, LN5/Z;

    .line 127
    .line 128
    iget-object p0, v2, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 129
    .line 130
    const-string v3, "getWorkDatabase(...)"

    .line 131
    .line 132
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    new-instance v3, LK3/n;

    .line 136
    .line 137
    check-cast v1, Ljava/util/UUID;

    .line 138
    .line 139
    invoke-direct {v3, v2, v0, v1}, LK3/n;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0, v3}, Landroidx/room/w;->runInTransaction(Ljava/lang/Runnable;)V

    .line 143
    .line 144
    .line 145
    iget-object p0, v2, LN5/Z;->b:Landroidx/work/a;

    .line 146
    .line 147
    iget-object v0, v2, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 148
    .line 149
    iget-object v1, v2, LN5/Z;->e:Ljava/util/List;

    .line 150
    .line 151
    invoke-static {p0, v0, v1}, LN5/u;->b(Landroidx/work/a;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 152
    .line 153
    .line 154
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    .line 156
    return-object p0

    .line 157
    :pswitch_5
    check-cast v2, Lz0/t0;

    .line 158
    .line 159
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    check-cast p0, Loi/a;

    .line 164
    .line 165
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    check-cast p0, Ljava/lang/Number;

    .line 170
    .line 171
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 172
    .line 173
    .line 174
    move-result p0

    .line 175
    check-cast v1, Lz0/t0;

    .line 176
    .line 177
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    check-cast v0, Ljava/lang/Number;

    .line 182
    .line 183
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 188
    .line 189
    div-float/2addr v0, v1

    .line 190
    div-float/2addr p0, v0

    .line 191
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    return-object p0

    .line 196
    nop

    .line 197
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
