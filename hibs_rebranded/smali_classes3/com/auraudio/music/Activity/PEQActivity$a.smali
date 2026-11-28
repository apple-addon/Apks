.class public Lcom/auraudio/music/Activity/PEQActivity$a;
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
    iput-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$a;->a:Lcom/auraudio/music/Activity/PEQActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$a;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->b4(Lcom/auraudio/music/Activity/PEQActivity;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$a;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->c4(Lcom/auraudio/music/Activity/PEQActivity;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$a;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->n4(Lcom/auraudio/music/Activity/PEQActivity;)Landroid/widget/SeekBar;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, Lcom/auraudio/music/Activity/q2;->a(Landroid/widget/SeekBar;)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    int-to-double p1, p1

    .line 29
    :goto_0
    move-wide v4, p1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const-wide/16 p1, 0x0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :goto_1
    invoke-static {}, Lcom/auraudio/music/Activity/PEQActivity;->u4()D

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    invoke-static {}, Lcom/auraudio/music/Activity/PEQActivity;->v4()D

    .line 39
    .line 40
    .line 41
    move-result-wide v2

    .line 42
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$a;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->n4(Lcom/auraudio/music/Activity/PEQActivity;)Landroid/widget/SeekBar;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getMax()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    int-to-double v6, p1

    .line 53
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$a;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 54
    .line 55
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->w4(Lcom/auraudio/music/Activity/PEQActivity;)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    int-to-double v8, p1

    .line 60
    invoke-static/range {v0 .. v9}, Lq6/e;->l(DDDDD)D

    .line 61
    .line 62
    .line 63
    move-result-wide p1

    .line 64
    iget-object p3, p0, Lcom/auraudio/music/Activity/PEQActivity$a;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 65
    .line 66
    invoke-static {p3}, Lcom/auraudio/music/Activity/PEQActivity;->x4(Lcom/auraudio/music/Activity/PEQActivity;)Lq6/a;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    double-to-int v0, p1

    .line 71
    iput v0, p3, Lq6/a;->e:I

    .line 72
    .line 73
    iget-object p3, p0, Lcom/auraudio/music/Activity/PEQActivity$a;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 74
    .line 75
    invoke-virtual {p3}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 76
    .line 77
    .line 78
    move-result-wide v0

    .line 79
    invoke-static {p3, v0, v1}, Lcom/auraudio/music/Activity/PEQActivity;->y4(Lcom/auraudio/music/Activity/PEQActivity;D)V

    .line 80
    .line 81
    .line 82
    iget-object p3, p0, Lcom/auraudio/music/Activity/PEQActivity$a;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 83
    .line 84
    invoke-static {p3}, Lcom/auraudio/music/Activity/PEQActivity;->z4(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 85
    .line 86
    .line 87
    iget-object p3, p0, Lcom/auraudio/music/Activity/PEQActivity$a;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 88
    .line 89
    invoke-static {p3}, Lcom/auraudio/music/Activity/PEQActivity;->A4(Lcom/auraudio/music/Activity/PEQActivity;)Landroid/widget/TextView;

    .line 90
    .line 91
    .line 92
    move-result-object p3

    .line 93
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity$a;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 94
    .line 95
    const v1, 0x7f1304e9

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    const-wide/high16 v1, 0x4059000000000000L    # 100.0

    .line 103
    .line 104
    div-double/2addr p1, v1

    .line 105
    div-double/2addr p1, v1

    .line 106
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    const/4 p2, 0x1

    .line 111
    new-array p2, p2, [Ljava/lang/Object;

    .line 112
    .line 113
    const/4 v1, 0x0

    .line 114
    aput-object p1, p2, v1

    .line 115
    .line 116
    invoke-static {v0, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method
