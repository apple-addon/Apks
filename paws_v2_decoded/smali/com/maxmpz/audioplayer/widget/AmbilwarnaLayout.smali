.class public final Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;
.super Lcom/maxmpz/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lׅ/km;
.implements Landroid/text/TextWatcher;


# static fields
.field public static final L:Lׅ/у;


# instance fields
.field public D:Lcom/maxmpz/widget/base/EditText;

.field public E:Z

.field public final F:[F

.field public final G:[F

.field public I:Lcom/maxmpz/widget/player/ColorCircleSelector;

.field public J:I

.field public t:Landroid/view/View;

.field public u:Lyuku/ambilwarna/AmbilWarnaKotak;

.field public v:Landroid/widget/ImageView;

.field public w:Landroid/view/View;

.field public z:Landroid/widget/ImageView;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/у;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lׅ/у;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->L:Lׅ/у;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    const/16 v5, 0xe

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 2
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 3
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p1, 0x3

    .line 5
    new-array p2, p1, [F

    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->F:[F

    .line 6
    new-array p1, p1, [F

    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->G:[F

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 7
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public static synthetic x1(Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;III)V
    .locals 1

    .line 1
    and-int/lit8 p3, p3, 0x4

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    const/4 p3, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p3, 0x0

    .line 9
    :goto_0
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->w1(IIZZ)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final D(Lcom/maxmpz/widget/player/ColorCircleSelector;II)V
    .locals 0

    .line 1
    const/16 p1, 0xc

    .line 2
    .line 3
    invoke-static {p0, p2, p3, p1}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->x1(Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;III)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Z0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->J:I

    .line 2
    .line 3
    return v0
.end method

.method public final afterTextChanged(Landroid/text/Editable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onFinishInflate()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d0364

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->t:Landroid/view/View;

    .line 12
    .line 13
    const v0, 0x7f0d0368

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lyuku/ambilwarna/AmbilWarnaKotak;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->u:Lyuku/ambilwarna/AmbilWarnaKotak;

    .line 23
    .line 24
    const v0, 0x7f0d034b

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/widget/ImageView;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->v:Landroid/widget/ImageView;

    .line 34
    .line 35
    const v0, 0x7f0d036f

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const/4 v1, 0x0

    .line 43
    const/4 v2, 0x1

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    sget-object v3, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->L:Lׅ/у;

    .line 47
    .line 48
    invoke-virtual {v0, v3}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move-object v0, v1

    .line 56
    :goto_0
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->w:Landroid/view/View;

    .line 57
    .line 58
    const v0, 0x7f0d0359

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Landroid/widget/ImageView;

    .line 66
    .line 67
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->z:Landroid/widget/ImageView;

    .line 68
    .line 69
    const v0, 0x7f0d053d

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Lcom/maxmpz/widget/player/ColorCircleSelector;

    .line 77
    .line 78
    if-eqz v0, :cond_1

    .line 79
    .line 80
    iput-object p0, v0, Lcom/maxmpz/widget/player/ColorCircleSelector;->с:Lׅ/km;

    .line 81
    .line 82
    invoke-virtual {v0, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 83
    .line 84
    .line 85
    move-object v1, v0

    .line 86
    :cond_1
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->I:Lcom/maxmpz/widget/player/ColorCircleSelector;

    .line 87
    .line 88
    const v0, 0x7f0d0235

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Lcom/maxmpz/widget/base/EditText;

    .line 96
    .line 97
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->D:Lcom/maxmpz/widget/base/EditText;

    .line 98
    .line 99
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->F:[F

    .line 100
    .line 101
    invoke-static {v0}, Landroid/graphics/Color;->HSVToColor([F)I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    iget v1, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->J:I

    .line 106
    .line 107
    invoke-virtual {p0, v0, v1, v2, v2}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->w1(IIZZ)V

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->D:Lcom/maxmpz/widget/base/EditText;

    .line 111
    .line 112
    if-eqz v0, :cond_2

    .line 113
    .line 114
    invoke-virtual {v0, p0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 115
    .line 116
    .line 117
    new-instance v1, Lׅ/j4;

    .line 118
    .line 119
    invoke-direct {v1, p0}, Lׅ/j4;-><init>(Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 123
    .line 124
    .line 125
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->t:Landroid/view/View;

    .line 126
    .line 127
    if-eqz v0, :cond_3

    .line 128
    .line 129
    invoke-virtual {v0, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v2}, Landroid/view/View;->setClickable(Z)V

    .line 133
    .line 134
    .line 135
    new-instance v1, Lׅ/k4;

    .line 136
    .line 137
    const/4 v3, 0x0

    .line 138
    invoke-direct {v1, p0, v3}, Lׅ/k4;-><init>(Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 142
    .line 143
    .line 144
    :cond_3
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->u:Lyuku/ambilwarna/AmbilWarnaKotak;

    .line 145
    .line 146
    if-eqz v0, :cond_4

    .line 147
    .line 148
    invoke-virtual {v0, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0, v2}, Landroid/view/View;->setClickable(Z)V

    .line 152
    .line 153
    .line 154
    new-instance v1, Lׅ/k4;

    .line 155
    .line 156
    invoke-direct {v1, p0, v2}, Lׅ/k4;-><init>(Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;I)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 160
    .line 161
    .line 162
    :cond_4
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/maxmpz/widget/base/FastLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->u1()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->v1()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->u1()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->v1()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 7

    .line 1
    iget-boolean p2, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->E:Z

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    const/4 p3, 0x6

    .line 11
    if-ne p2, p3, :cond_3

    .line 12
    .line 13
    const/4 p2, 0x0

    .line 14
    const/4 p3, 0x0

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 16
    .line 17
    .line 18
    move-result p4

    .line 19
    if-ge p3, p4, :cond_2

    .line 20
    .line 21
    invoke-interface {p1, p3}, Ljava/lang/CharSequence;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result p4

    .line 25
    invoke-static {p4}, Ljava/lang/Character;->toUpperCase(C)C

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/16 v1, 0x41

    .line 30
    .line 31
    if-gt v1, v0, :cond_1

    .line 32
    .line 33
    const/16 v1, 0x47

    .line 34
    .line 35
    if-ge v0, v1, :cond_1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v0, 0x30

    .line 39
    .line 40
    if-gt v0, p4, :cond_3

    .line 41
    .line 42
    const/16 v0, 0x3a

    .line 43
    .line 44
    if-ge p4, v0, :cond_3

    .line 45
    .line 46
    :goto_1
    add-int/lit8 p3, p3, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-wide/high16 v4, -0x8000000000000000L

    .line 54
    .line 55
    const/4 v6, 0x0

    .line 56
    const/4 v1, 0x0

    .line 57
    const/4 v2, -0x1

    .line 58
    const/16 v3, 0x10

    .line 59
    .line 60
    invoke-static/range {v0 .. v6}, Lcom/maxmpz/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 61
    .line 62
    .line 63
    move-result-wide p3

    .line 64
    const-wide/32 v0, -0x80000000

    .line 65
    .line 66
    .line 67
    cmp-long p1, p3, v0

    .line 68
    .line 69
    if-ltz p1, :cond_3

    .line 70
    .line 71
    const-wide/32 v0, 0x7fffffff

    .line 72
    .line 73
    .line 74
    cmp-long p1, p3, v0

    .line 75
    .line 76
    if-gtz p1, :cond_3

    .line 77
    .line 78
    const-wide/32 v0, 0xffffff

    .line 79
    .line 80
    .line 81
    and-long/2addr p3, v0

    .line 82
    const-wide v0, 0xff000000L

    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    or-long/2addr p3, v0

    .line 88
    long-to-int p1, p3

    .line 89
    const/16 p3, 0x8

    .line 90
    .line 91
    invoke-static {p0, p1, p2, p3}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->x1(Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;III)V

    .line 92
    .line 93
    .line 94
    :cond_3
    :goto_2
    return-void
.end method

.method public final q()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final u1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->t:Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->v:Landroid/widget/ImageView;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    :goto_0
    return-void

    .line 11
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    int-to-float v0, v0

    .line 16
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->F:[F

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    aget v2, v2, v3

    .line 20
    .line 21
    mul-float v2, v2, v0

    .line 22
    .line 23
    const/high16 v3, 0x43b40000    # 360.0f

    .line 24
    .line 25
    div-float/2addr v2, v3

    .line 26
    sub-float v2, v0, v2

    .line 27
    .line 28
    cmpg-float v0, v2, v0

    .line 29
    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    int-to-float v0, v0

    .line 38
    const/high16 v3, 0x40000000    # 2.0f

    .line 39
    .line 40
    div-float/2addr v0, v3

    .line 41
    sub-float/2addr v2, v0

    .line 42
    invoke-virtual {v1, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final v1()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->u:Lyuku/ambilwarna/AmbilWarnaKotak;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->z:Landroid/widget/ImageView;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    :goto_0
    return-void

    .line 11
    :cond_1
    const/4 v2, 0x1

    .line 12
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->F:[F

    .line 13
    .line 14
    aget v2, v3, v2

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    int-to-float v4, v4

    .line 21
    mul-float v2, v2, v4

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    aget v3, v3, v4

    .line 25
    .line 26
    const/high16 v4, 0x3f800000    # 1.0f

    .line 27
    .line 28
    sub-float/2addr v4, v3

    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    int-to-float v0, v0

    .line 34
    mul-float v4, v4, v0

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    int-to-float v0, v0

    .line 41
    const/high16 v3, 0x40000000    # 2.0f

    .line 42
    .line 43
    div-float/2addr v0, v3

    .line 44
    sub-float/2addr v2, v0

    .line 45
    invoke-virtual {v1, v2}, Landroid/view/View;->setTranslationX(F)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    int-to-float v0, v0

    .line 53
    div-float/2addr v0, v3

    .line 54
    sub-float/2addr v4, v0

    .line 55
    invoke-virtual {v1, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final w1(IIZZ)V
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, p2, v1}, Landroid/content/res/Resources;->getColor(ILandroid/content/res/Resources$Theme;)I

    .line 16
    .line 17
    .line 18
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    nop

    .line 21
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->G:[F

    .line 22
    .line 23
    invoke-static {p1, v0}, Landroid/graphics/Color;->colorToHSV(I[F)V

    .line 24
    .line 25
    .line 26
    iget p1, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->J:I

    .line 27
    .line 28
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->F:[F

    .line 29
    .line 30
    if-ne p1, p2, :cond_1

    .line 31
    .line 32
    invoke-static {v0, v1}, Ljava/util/Arrays;->equals([F[F)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    if-eqz p4, :cond_3

    .line 39
    .line 40
    :cond_1
    iput p2, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->J:I

    .line 41
    .line 42
    array-length p1, v0

    .line 43
    const-string p2, "destination"

    .line 44
    .line 45
    invoke-static {v1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const/4 p2, 0x0

    .line 49
    invoke-static {v0, p2, v1, p2, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->u:Lyuku/ambilwarna/AmbilWarnaKotak;

    .line 53
    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    aget p4, v1, p2

    .line 57
    .line 58
    iget-object v0, p1, Lyuku/ambilwarna/AmbilWarnaKotak;->x:[F

    .line 59
    .line 60
    aput p4, v0, p2

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 63
    .line 64
    .line 65
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->u1()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->v1()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, p3}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->y1(Z)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->I:Lcom/maxmpz/widget/player/ColorCircleSelector;

    .line 75
    .line 76
    if-eqz p1, :cond_3

    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 79
    .line 80
    .line 81
    :cond_3
    return-void
.end method

.method public final y1(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->F:[F

    .line 2
    .line 3
    invoke-static {v0}, Landroid/graphics/Color;->HSVToColor([F)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->w:Landroid/view/View;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    if-eqz p1, :cond_2

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->E:Z

    .line 18
    .line 19
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->D:Lcom/maxmpz/widget/base/EditText;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-static {v0}, Lׅ/qm;->B(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/View;->clearFocus()V

    .line 31
    .line 32
    .line 33
    :cond_1
    const/4 p1, 0x0

    .line 34
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->E:Z

    .line 35
    .line 36
    :cond_2
    return-void
.end method
