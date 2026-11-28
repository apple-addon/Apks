.class public LO6/f;
.super LO6/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO6/f$a;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/Spinner;

.field public b:[Ljava/lang/String;

.field public c:LE4/a;

.field public d:I

.field public e:Z

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;[Ljava/lang/String;LE4/a;I)V
    .locals 3

    .line 1
    invoke-direct {p0}, LO6/w;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LO6/f;->e:Z

    .line 6
    .line 7
    const v1, 0x7f0d02c9

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {p1, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Landroid/widget/Spinner;

    .line 16
    .line 17
    iput-object v1, p0, LO6/f;->a:Landroid/widget/Spinner;

    .line 18
    .line 19
    iput-object p2, p0, LO6/f;->b:[Ljava/lang/String;

    .line 20
    .line 21
    iput p4, p0, LO6/f;->d:I

    .line 22
    .line 23
    iput-object p3, p0, LO6/f;->c:LE4/a;

    .line 24
    .line 25
    new-instance v1, Landroid/widget/ArrayAdapter;

    .line 26
    .line 27
    const v2, 0x7f0d0234

    .line 28
    .line 29
    .line 30
    invoke-direct {v1, p1, v2, p2}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;I[Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    const p1, 0x7f0d0233

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p1}, Landroid/widget/ArrayAdapter;->setDropDownViewResource(I)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, LO6/f;->a:Landroid/widget/Spinner;

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p3}, LE4/a;->g()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    move-object p1, p3

    .line 51
    check-cast p1, LE4/f;

    .line 52
    .line 53
    invoke-virtual {p1}, LE4/e;->u()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    :try_start_0
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    goto :goto_0

    .line 62
    :catch_0
    move-exception p1

    .line 63
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    const/4 p1, 0x0

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p3}, LE4/a;->c()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-virtual {p1, p4, p2}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoInt(ILjava/lang/String;)I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    :goto_0
    check-cast p3, LE4/f;

    .line 81
    .line 82
    invoke-virtual {p3}, LE4/f;->y()Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-ltz p1, :cond_1

    .line 91
    .line 92
    sub-int/2addr p2, v0

    .line 93
    if-gt p1, p2, :cond_1

    .line 94
    .line 95
    iget-object p2, p0, LO6/f;->a:Landroid/widget/Spinner;

    .line 96
    .line 97
    invoke-virtual {p2, p1}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 98
    .line 99
    .line 100
    :cond_1
    iget-object p1, p0, LO6/f;->a:Landroid/widget/Spinner;

    .line 101
    .line 102
    new-instance p2, LO6/f$a;

    .line 103
    .line 104
    invoke-direct {p2, p0}, LO6/f$a;-><init>(LO6/f;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public static synthetic j(LO6/f;)LE4/a;
    .locals 0

    .line 1
    iget-object p0, p0, LO6/f;->c:LE4/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(LO6/f;)[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LO6/f;->b:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public l()Landroid/widget/Spinner;
    .locals 1

    .line 1
    iget-object v0, p0, LO6/f;->a:Landroid/widget/Spinner;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO6/f;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public n(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO6/f;->e:Z

    .line 2
    .line 3
    return-void
.end method
