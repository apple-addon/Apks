.class public LO6/c;
.super LO6/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO6/c$a;
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/widget/CheckBox;

.field public c:LE4/a;

.field public d:I

.field public e:Z

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;LE4/a;I)V
    .locals 3

    .line 1
    invoke-direct {p0}, LO6/w;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LO6/c;->e:Z

    .line 6
    .line 7
    iput-object p1, p0, LO6/c;->a:Landroid/content/Context;

    .line 8
    .line 9
    iput-object p2, p0, LO6/c;->c:LE4/a;

    .line 10
    .line 11
    iput p3, p0, LO6/c;->d:I

    .line 12
    .line 13
    const v1, 0x7f0d008c

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {p1, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Landroid/widget/CheckBox;

    .line 22
    .line 23
    iput-object p1, p0, LO6/c;->b:Landroid/widget/CheckBox;

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v1, p0, LO6/c;->b:Landroid/widget/CheckBox;

    .line 30
    .line 31
    const v2, 0x7f0804c4

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->Y(Landroid/view/View;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2}, LE4/a;->c()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p2}, LE4/a;->g()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    const/4 v2, 0x0

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    check-cast p2, LE4/e;

    .line 49
    .line 50
    invoke-virtual {p2}, LE4/e;->u()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const-string p2, "0"

    .line 59
    .line 60
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-eqz p2, :cond_0

    .line 65
    .line 66
    iget-object p1, p0, LO6/c;->b:Landroid/widget/CheckBox;

    .line 67
    .line 68
    invoke-virtual {p1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    const-string p2, "1"

    .line 73
    .line 74
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_3

    .line 79
    .line 80
    iget-object p1, p0, LO6/c;->b:Landroid/widget/CheckBox;

    .line 81
    .line 82
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-nez p2, :cond_3

    .line 91
    .line 92
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-virtual {p2, p3, p1}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoInt(ILjava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-lt p1, v0, :cond_2

    .line 101
    .line 102
    iget-object p1, p0, LO6/c;->b:Landroid/widget/CheckBox;

    .line 103
    .line 104
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_2
    iget-object p1, p0, LO6/c;->b:Landroid/widget/CheckBox;

    .line 109
    .line 110
    invoke-virtual {p1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 111
    .line 112
    .line 113
    :cond_3
    :goto_0
    iget-object p1, p0, LO6/c;->b:Landroid/widget/CheckBox;

    .line 114
    .line 115
    new-instance p2, LO6/c$a;

    .line 116
    .line 117
    invoke-direct {p2, p0}, LO6/c$a;-><init>(LO6/c;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1, p2}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method public static synthetic j(LO6/c;)LE4/a;
    .locals 0

    .line 1
    iget-object p0, p0, LO6/c;->c:LE4/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(LO6/c;)I
    .locals 0

    .line 1
    iget p0, p0, LO6/c;->d:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public c()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LO6/c;->e:Z

    .line 3
    .line 4
    iget-object v1, p0, LO6/c;->b:Landroid/widget/CheckBox;

    .line 5
    .line 6
    invoke-virtual {v1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public d()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LO6/c;->e:Z

    .line 3
    .line 4
    iget-object v0, p0, LO6/c;->b:Landroid/widget/CheckBox;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public l()Landroid/widget/CheckBox;
    .locals 1

    .line 1
    iget-object v0, p0, LO6/c;->b:Landroid/widget/CheckBox;

    .line 2
    .line 3
    return-object v0
.end method

.method public m(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LO6/c;->b:Landroid/widget/CheckBox;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
