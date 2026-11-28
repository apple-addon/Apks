.class public Lcom/auraudio/music/Activity/PEQActivity$b;
.super LX4/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/PEQActivity;->v2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/PEQActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/PEQActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$b;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 2
    .line 3
    invoke-direct {p0}, LX4/c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 10

    .line 1
    const/4 p1, 0x0

    .line 2
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity$b;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 3
    .line 4
    invoke-static {p2}, Lcom/auraudio/music/Activity/PEQActivity;->d4(Lcom/auraudio/music/Activity/PEQActivity;)Z

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity$b;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 12
    .line 13
    invoke-static {p2}, Lcom/auraudio/music/Activity/PEQActivity;->c4(Lcom/auraudio/music/Activity/PEQActivity;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity$b;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 20
    .line 21
    invoke-static {p2}, Lcom/auraudio/music/Activity/PEQActivity;->e4(Lcom/auraudio/music/Activity/PEQActivity;)Landroid/widget/SeekBar;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-static {p2}, Lcom/auraudio/music/Activity/q2;->a(Landroid/widget/SeekBar;)I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 p2, 0x0

    .line 31
    :goto_0
    invoke-static {}, Lcom/auraudio/music/Activity/PEQActivity;->f4()D

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    invoke-static {}, Lcom/auraudio/music/Activity/PEQActivity;->g4()D

    .line 36
    .line 37
    .line 38
    move-result-wide v2

    .line 39
    int-to-double v4, p2

    .line 40
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity$b;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 41
    .line 42
    invoke-static {p2}, Lcom/auraudio/music/Activity/PEQActivity;->e4(Lcom/auraudio/music/Activity/PEQActivity;)Landroid/widget/SeekBar;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p2}, Landroid/widget/ProgressBar;->getMax()I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    int-to-double v6, p2

    .line 51
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity$b;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 52
    .line 53
    invoke-static {p2}, Lcom/auraudio/music/Activity/PEQActivity;->h4(Lcom/auraudio/music/Activity/PEQActivity;)I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    int-to-double v8, p2

    .line 58
    invoke-static/range {v0 .. v9}, Lq6/e;->l(DDDDD)D

    .line 59
    .line 60
    .line 61
    move-result-wide p2

    .line 62
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity$b;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 63
    .line 64
    invoke-static {v0}, Lcom/auraudio/music/Activity/PEQActivity;->x4(Lcom/auraudio/music/Activity/PEQActivity;)Lq6/a;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {p2, p3}, Ljava/math/BigDecimal;->valueOf(D)Ljava/math/BigDecimal;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    const/4 p3, 0x2

    .line 73
    sget-object v1, Ljava/math/RoundingMode;->CEILING:Ljava/math/RoundingMode;

    .line 74
    .line 75
    invoke-virtual {p2, p3, v1}, Ljava/math/BigDecimal;->setScale(ILjava/math/RoundingMode;)Ljava/math/BigDecimal;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p2}, Ljava/math/BigDecimal;->intValue()I

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    iput p2, v0, Lq6/a;->f:I

    .line 84
    .line 85
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity$b;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 86
    .line 87
    invoke-virtual {p2}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 88
    .line 89
    .line 90
    move-result-wide v0

    .line 91
    invoke-static {p2, v0, v1}, Lcom/auraudio/music/Activity/PEQActivity;->y4(Lcom/auraudio/music/Activity/PEQActivity;D)V

    .line 92
    .line 93
    .line 94
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity$b;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 95
    .line 96
    invoke-static {p2}, Lcom/auraudio/music/Activity/PEQActivity;->z4(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 97
    .line 98
    .line 99
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity$b;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 100
    .line 101
    invoke-static {p2}, Lcom/auraudio/music/Activity/PEQActivity;->i4(Lcom/auraudio/music/Activity/PEQActivity;)Landroid/widget/TextView;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    iget-object p3, p0, Lcom/auraudio/music/Activity/PEQActivity$b;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 106
    .line 107
    const v0, 0x7f1304f4

    .line 108
    .line 109
    .line 110
    invoke-virtual {p3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p3

    .line 114
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity$b;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 115
    .line 116
    invoke-static {v0}, Lcom/auraudio/music/Activity/PEQActivity;->x4(Lcom/auraudio/music/Activity/PEQActivity;)Lq6/a;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v0}, Lq6/a;->c()D

    .line 121
    .line 122
    .line 123
    move-result-wide v0

    .line 124
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    const/4 v1, 0x1

    .line 129
    new-array v1, v1, [Ljava/lang/Object;

    .line 130
    .line 131
    aput-object v0, v1, p1

    .line 132
    .line 133
    invoke-static {p3, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 138
    .line 139
    .line 140
    return-void
.end method
