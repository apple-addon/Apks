.class public final synthetic Ll0/W0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/util/ArrayList;)V
    .locals 0

    .line 1
    const/4 p1, 0x2

    iput p1, p0, Ll0/W0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Ll0/W0;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, Ll0/W0;->a:I

    iput-object p1, p0, Ll0/W0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Ll0/W0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/n;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object p0, p0, Ll0/W0;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-static {p0, p1, p2}, Lvc/k;->a(Ljava/util/ArrayList;Lz0/n;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_0
    check-cast p1, Li1/x;

    .line 29
    .line 30
    check-cast p2, LU0/c;

    .line 31
    .line 32
    invoke-virtual {p1}, Li1/x;->a()V

    .line 33
    .line 34
    .line 35
    iget-wide p1, p2, LU0/c;->a:J

    .line 36
    .line 37
    iget-object p0, p0, Ll0/W0;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Lkotlin/jvm/internal/E;

    .line 40
    .line 41
    iput-wide p1, p0, Lkotlin/jvm/internal/E;->a:J

    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_1
    check-cast p1, Lp1/j0;

    .line 47
    .line 48
    check-cast p2, Lp1/k0;

    .line 49
    .line 50
    iget-object p0, p0, Ll0/W0;->b:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p0, Ll0/b1;

    .line 53
    .line 54
    invoke-virtual {p0}, Ll0/b1;->v2()V

    .line 55
    .line 56
    .line 57
    iget-object p2, p0, Ll0/b1;->U:Lm0/q;

    .line 58
    .line 59
    invoke-virtual {p2}, Lm0/q;->d()V

    .line 60
    .line 61
    .line 62
    iget-object p2, p1, Lp1/j0;->a:Landroid/content/ClipData;

    .line 63
    .line 64
    invoke-virtual {p2}, Landroid/content/ClipData;->getItemCount()I

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    const/4 v0, 0x0

    .line 69
    move v1, v0

    .line 70
    move v2, v1

    .line 71
    :goto_0
    const/4 v3, 0x1

    .line 72
    iget-object v4, p1, Lp1/j0;->a:Landroid/content/ClipData;

    .line 73
    .line 74
    if-ge v1, p2, :cond_2

    .line 75
    .line 76
    if-nez v2, :cond_1

    .line 77
    .line 78
    invoke-virtual {v4, v1}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v2}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    if-eqz v2, :cond_0

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_0
    move v2, v0

    .line 90
    goto :goto_2

    .line 91
    :cond_1
    :goto_1
    move v2, v3

    .line 92
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_2
    const/4 p1, 0x0

    .line 96
    if-eqz v2, :cond_6

    .line 97
    .line 98
    new-instance p2, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v4}, Landroid/content/ClipData;->getItemCount()I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    move v2, v0

    .line 108
    move v5, v2

    .line 109
    :goto_3
    if-ge v2, v1, :cond_5

    .line 110
    .line 111
    invoke-virtual {v4, v2}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    invoke-virtual {v6}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    if-eqz v6, :cond_4

    .line 120
    .line 121
    if-eqz v5, :cond_3

    .line 122
    .line 123
    const-string v5, "\n"

    .line 124
    .line 125
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    :cond_3
    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    move v5, v3

    .line 132
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_5
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    const-string v1, "toString(...)"

    .line 140
    .line 141
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_6
    move-object p2, p1

    .line 146
    :goto_4
    invoke-static {p0}, LM/c;->a(Ln1/f;)LM/a;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    if-nez v1, :cond_8

    .line 151
    .line 152
    if-eqz p2, :cond_7

    .line 153
    .line 154
    iget-object p0, p0, Ll0/b1;->Q:Ll0/m1;

    .line 155
    .line 156
    const/16 v1, 0xe

    .line 157
    .line 158
    invoke-static {p0, p2, p1, v0, v1}, Ll0/m1;->h(Ll0/m1;Ljava/lang/CharSequence;Ln0/c;ZI)V

    .line 159
    .line 160
    .line 161
    :cond_7
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 162
    .line 163
    return-object p0

    .line 164
    :cond_8
    invoke-virtual {v1}, LM/a;->a()LL/b;

    .line 165
    .line 166
    .line 167
    throw p1

    .line 168
    nop

    .line 169
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
