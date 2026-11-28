.class public Lcom/auraudio/music/ui/view/D2pItemSampleRateView;
.super Landroid/widget/LinearLayout;
.source "SourceFile"


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/widget/TextView;

.field public c:Landroid/widget/Spinner;

.field public d:[I

.field public e:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lf/Q;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lf/Q;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const p3, 0x2b110

    const p4, 0x56220

    const v0, 0xac44

    const v1, 0x15888

    .line 5
    filled-new-array {v0, v1, p3, p4}, [I

    move-result-object p3

    iput-object p3, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->d:[I

    .line 6
    const-string p3, "176.4 kHz PCM"

    const-string p4, "352.8 kHz PCM"

    const-string v0, "44.1 kHz PCM"

    const-string v1, "88.2 kHz PCM"

    filled-new-array {v0, v1, p3, p4}, [Ljava/lang/String;

    move-result-object p3

    iput-object p3, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->e:[Ljava/lang/String;

    .line 7
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->d(Landroid/content/Context;)V

    .line 8
    sget-object p3, Lcom/auraudio/music/R$styleable;->D2pSampleRate:[I

    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    const/4 p3, 0x0

    .line 9
    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object p2

    if-eqz p2, :cond_0

    .line 10
    iget-object p3, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->b:Landroid/widget/TextView;

    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->e(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/view/D2pItemSampleRateView;)Landroid/widget/Spinner;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->c:Landroid/widget/Spinner;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/view/D2pItemSampleRateView;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->b:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/view/D2pItemSampleRateView;)[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->d:[I

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public d(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const v0, 0x7f0d0099

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const v0, 0x7f0d0098

    .line 12
    .line 13
    .line 14
    :goto_0
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v1, v0, p0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->a:Landroid/view/View;

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->a:Landroid/view/View;

    .line 30
    .line 31
    const v2, 0x7f0804d7

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->t0(Landroid/view/View;I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->a:Landroid/view/View;

    .line 38
    .line 39
    const v1, 0x7f0a0297

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Landroid/widget/TextView;

    .line 47
    .line 48
    iput-object v0, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->b:Landroid/widget/TextView;

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->a:Landroid/view/View;

    .line 51
    .line 52
    const v1, 0x7f0a081d

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Landroid/widget/Spinner;

    .line 60
    .line 61
    iput-object v0, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->c:Landroid/widget/Spinner;

    .line 62
    .line 63
    new-instance v0, Landroid/widget/ArrayAdapter;

    .line 64
    .line 65
    const v1, 0x7f0d009a

    .line 66
    .line 67
    .line 68
    iget-object v2, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->e:[Ljava/lang/String;

    .line 69
    .line 70
    invoke-direct {v0, p1, v1, v2}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;I[Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    const v1, 0x7f0d02c7

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v1}, Landroid/widget/ArrayAdapter;->setDropDownViewResource(I)V

    .line 77
    .line 78
    .line 79
    iget-object v1, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->c:Landroid/widget/Spinner;

    .line 80
    .line 81
    invoke-virtual {v1, v0}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->a:Landroid/view/View;

    .line 85
    .line 86
    new-instance v1, Lcom/auraudio/music/ui/view/D2pItemSampleRateView$a;

    .line 87
    .line 88
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/view/D2pItemSampleRateView$a;-><init>(Lcom/auraudio/music/ui/view/D2pItemSampleRateView;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->c:Landroid/widget/Spinner;

    .line 95
    .line 96
    new-instance v1, Lcom/auraudio/music/ui/view/D2pItemSampleRateView$b;

    .line 97
    .line 98
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/ui/view/D2pItemSampleRateView$b;-><init>(Lcom/auraudio/music/ui/view/D2pItemSampleRateView;Landroid/content/Context;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public final e(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->b:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const v2, 0x15888

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    new-instance v0, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    int-to-float p1, p1

    .line 28
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 29
    .line 30
    div-float/2addr p1, v1

    .line 31
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string p1, " kHz PCM"

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/4 v0, 0x0

    .line 44
    const/4 v1, 0x0

    .line 45
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->e:[Ljava/lang/String;

    .line 46
    .line 47
    array-length v3, v2

    .line 48
    if-ge v1, v3, :cond_1

    .line 49
    .line 50
    aget-object v2, v2, v1

    .line 51
    .line 52
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_0

    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->c:Landroid/widget/Spinner;

    .line 59
    .line 60
    invoke-virtual {p1, v1, v0}, Landroid/widget/AbsSpinner;->setSelection(IZ)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    return-void
.end method
