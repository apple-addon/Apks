.class public final LRi/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LEi/e;LSi/g;Luj/H;LSi/a;)V
    .locals 0

    const/4 p2, 0x1

    iput p2, p0, LRi/F;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRi/F;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LRi/F;->a:I

    iput-object p1, p0, LRi/F;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LRi/F;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LRi/F;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Lcom/apple/android/music/ui/modal/O0;

    .line 10
    .line 11
    const-string p0, "submenuActions"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    invoke-static {v1, v0, p0, v0}, LYb/f;->dismissModalBottomSheet$default(LYb/f;Loi/a;ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 23
    .line 24
    invoke-virtual {v1, p1}, LYb/f;->showModalBottomSheet(Lcom/apple/android/music/ui/modal/O0;)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_0
    check-cast p1, LVi/Z$a$a;

    .line 31
    .line 32
    const-string p0, "$this$function"

    .line 33
    .line 34
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    sget-object p0, LVi/Q;->b:LVi/h;

    .line 38
    .line 39
    filled-new-array {p0}, [LVi/h;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v1, Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p1, v1, v0}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 46
    .line 47
    .line 48
    filled-new-array {p0}, [LVi/h;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p1, v1, p0}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 53
    .line 54
    .line 55
    sget-object p0, Llj/c;->BOOLEAN:Llj/c;

    .line 56
    .line 57
    invoke-virtual {p1, p0}, LVi/Z$a$a;->c(Llj/c;)V

    .line 58
    .line 59
    .line 60
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0

    .line 63
    :pswitch_1
    check-cast p1, Lvj/g;

    .line 64
    .line 65
    const-string p0, "kotlinTypeRefiner"

    .line 66
    .line 67
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    check-cast v1, LEi/e;

    .line 71
    .line 72
    invoke-static {v1}, Lkj/d;->f(LEi/h;)Ldj/b;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-nez p0, :cond_0

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    invoke-virtual {p1, p0}, Lvj/g;->d(Ldj/b;)V

    .line 80
    .line 81
    .line 82
    :goto_0
    return-object v0

    .line 83
    :pswitch_2
    check-cast p1, Ldj/f;

    .line 84
    .line 85
    const-string p0, "name"

    .line 86
    .line 87
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    check-cast v1, LRi/L;

    .line 91
    .line 92
    iget-object p0, v1, LRi/L;->c:LRi/v;

    .line 93
    .line 94
    if-eqz p0, :cond_1

    .line 95
    .line 96
    iget-object p0, p0, LRi/L;->f:Ltj/g;

    .line 97
    .line 98
    check-cast p0, Ltj/c$k;

    .line 99
    .line 100
    invoke-virtual {p0, p1}, Ltj/c$k;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    check-cast p0, Ljava/util/Collection;

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    .line 108
    .line 109
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 110
    .line 111
    .line 112
    iget-object v0, v1, LRi/L;->e:Ltj/i;

    .line 113
    .line 114
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    check-cast v0, LRi/c;

    .line 119
    .line 120
    invoke-interface {v0, p1}, LRi/c;->e(Ldj/f;)Ljava/util/Collection;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-eqz v2, :cond_3

    .line 133
    .line 134
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    check-cast v2, LUi/q;

    .line 139
    .line 140
    invoke-virtual {v1, v2}, LRi/L;->t(LUi/q;)LPi/e;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-virtual {v1, v2}, LRi/L;->r(LPi/e;)Z

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    if-eqz v3, :cond_2

    .line 149
    .line 150
    iget-object v3, v1, LRi/L;->b:LQi/i;

    .line 151
    .line 152
    iget-object v3, v3, LQi/i;->a:LQi/c;

    .line 153
    .line 154
    iget-object v3, v3, LQi/c;->g:LOi/j$a;

    .line 155
    .line 156
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_3
    invoke-virtual {v1, p1, p0}, LRi/L;->j(Ldj/f;Ljava/util/ArrayList;)V

    .line 164
    .line 165
    .line 166
    :goto_2
    return-object p0

    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
