.class public final Ll0/g1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR0/k;


# instance fields
.field public final synthetic a:LK/P;

.field public final synthetic b:Ll0/W0;

.field public final synthetic c:Lb9/a;

.field public final synthetic d:LVb/B;

.field public final synthetic e:LFj/n;

.field public final synthetic f:LD0/b;


# direct methods
.method public constructor <init>(LK/P;Ll0/W0;Lb9/a;LVb/B;LFj/n;LD0/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/g1;->a:LK/P;

    .line 5
    .line 6
    iput-object p2, p0, Ll0/g1;->b:Ll0/W0;

    .line 7
    .line 8
    iput-object p3, p0, Ll0/g1;->c:Lb9/a;

    .line 9
    .line 10
    iput-object p4, p0, Ll0/g1;->d:LVb/B;

    .line 11
    .line 12
    iput-object p5, p0, Ll0/g1;->e:LFj/n;

    .line 13
    .line 14
    iput-object p6, p0, Ll0/g1;->f:LD0/b;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final A0(LR0/d;)V
    .locals 6

    .line 1
    iget-object p0, p0, Ll0/g1;->d:LVb/B;

    .line 2
    .line 3
    iget-object p1, p1, LR0/d;->a:Landroid/view/DragEvent;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/DragEvent;->getX()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1}, Landroid/view/DragEvent;->getY()F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    int-to-long v0, v0

    .line 18
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    int-to-long v2, p1

    .line 23
    const/16 p1, 0x20

    .line 24
    .line 25
    shl-long/2addr v0, p1

    .line 26
    const-wide v4, 0xffffffffL

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    and-long/2addr v2, v4

    .line 32
    or-long/2addr v0, v2

    .line 33
    iget-object p0, p0, LVb/B;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Ll0/b1;

    .line 36
    .line 37
    iget-object p1, p0, Ll0/b1;->T:Ll0/l1;

    .line 38
    .line 39
    invoke-virtual {p1}, Ll0/l1;->b()Lm1/A;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    invoke-interface {p1}, Lm1/A;->b()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_0

    .line 50
    .line 51
    invoke-interface {p1, v0, v1}, Lm1/A;->i(J)J

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    :cond_0
    iget-object p1, p0, Ll0/b1;->T:Ll0/l1;

    .line 56
    .line 57
    const/4 v2, 0x1

    .line 58
    invoke-virtual {p1, v0, v1, v2}, Ll0/l1;->d(JZ)I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-ltz p1, :cond_1

    .line 63
    .line 64
    iget-object v2, p0, Ll0/b1;->Q:Ll0/m1;

    .line 65
    .line 66
    invoke-static {p1, p1}, LNj/u0;->d(II)J

    .line 67
    .line 68
    .line 69
    move-result-wide v3

    .line 70
    invoke-virtual {v2, v3, v4}, Ll0/m1;->j(J)V

    .line 71
    .line 72
    .line 73
    :cond_1
    iget-object p0, p0, Ll0/b1;->U:Lm0/q;

    .line 74
    .line 75
    sget-object p1, Lb0/F0;->Cursor:Lb0/F0;

    .line 76
    .line 77
    invoke-virtual {p0, p1, v0, v1}, Lm0/q;->z(Lb0/F0;J)V

    .line 78
    .line 79
    .line 80
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-void
.end method

.method public final B0(LR0/d;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/g1;->f:LD0/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LD0/b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Q(LR0/d;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Ll0/g1;->a:LK/P;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LK/P;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, LR0/d;->a:Landroid/view/DragEvent;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/DragEvent;->getClipData()Landroid/content/ClipData;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lp1/j0;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Lp1/j0;-><init>(Landroid/content/ClipData;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/DragEvent;->getClipDescription()Landroid/content/ClipDescription;

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Ll0/g1;->b:Ll0/W0;

    .line 21
    .line 22
    iget-object p0, p0, Ll0/W0;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Ll0/b1;

    .line 25
    .line 26
    invoke-virtual {p0}, Ll0/b1;->v2()V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Ll0/b1;->U:Lm0/q;

    .line 30
    .line 31
    invoke-virtual {p1}, Lm0/q;->d()V

    .line 32
    .line 33
    .line 34
    iget-object p1, v1, Lp1/j0;->a:Landroid/content/ClipData;

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/content/ClipData;->getItemCount()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    const/4 v0, 0x0

    .line 41
    move v2, v0

    .line 42
    move v3, v2

    .line 43
    :goto_0
    const/4 v4, 0x1

    .line 44
    iget-object v5, v1, Lp1/j0;->a:Landroid/content/ClipData;

    .line 45
    .line 46
    if-ge v2, p1, :cond_2

    .line 47
    .line 48
    if-nez v3, :cond_1

    .line 49
    .line 50
    invoke-virtual {v5, v2}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v3}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    if-eqz v3, :cond_0

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_0
    move v3, v0

    .line 62
    goto :goto_2

    .line 63
    :cond_1
    :goto_1
    move v3, v4

    .line 64
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    if-eqz v3, :cond_6

    .line 68
    .line 69
    new-instance p1, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5}, Landroid/content/ClipData;->getItemCount()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    move v2, v0

    .line 79
    :goto_3
    if-ge v0, v1, :cond_5

    .line 80
    .line 81
    invoke-virtual {v5, v0}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {v3}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    if-eqz v3, :cond_4

    .line 90
    .line 91
    if-eqz v2, :cond_3

    .line 92
    .line 93
    const-string v2, "\n"

    .line 94
    .line 95
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    :cond_3
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    move v2, v4

    .line 102
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_5
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    const-string v0, "toString(...)"

    .line 110
    .line 111
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_6
    const/4 p1, 0x0

    .line 116
    :goto_4
    invoke-static {p0}, LM/c;->a(Ln1/f;)LM/a;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    const/4 v1, 0x0

    .line 121
    if-nez v0, :cond_8

    .line 122
    .line 123
    if-eqz p1, :cond_7

    .line 124
    .line 125
    iget-object p0, p0, Ll0/b1;->Q:Ll0/m1;

    .line 126
    .line 127
    const/16 v0, 0xe

    .line 128
    .line 129
    const/4 v2, 0x0

    .line 130
    invoke-static {p0, p1, v1, v2, v0}, Ll0/m1;->h(Ll0/m1;Ljava/lang/CharSequence;Ln0/c;ZI)V

    .line 131
    .line 132
    .line 133
    :cond_7
    const/4 p0, 0x1

    .line 134
    return p0

    .line 135
    :cond_8
    invoke-virtual {v0}, LM/a;->a()LL/b;

    .line 136
    .line 137
    .line 138
    throw v1
.end method

.method public final i1(LR0/d;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final t1(LR0/d;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/g1;->e:LFj/n;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LFj/n;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final z1(LR0/d;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/g1;->c:Lb9/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb9/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method
