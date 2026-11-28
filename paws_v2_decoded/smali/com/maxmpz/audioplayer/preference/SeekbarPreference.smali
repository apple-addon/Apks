.class public Lcom/maxmpz/audioplayer/preference/SeekbarPreference;
.super Landroid/preference/Preference;
.source "_"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;
.implements Landroid/view/View$OnClickListener;
.implements Lׅ/h71;


# instance fields
.field public A:I

.field public B:Z

.field public final C:Ljava/lang/String;

.field public H:Ljava/lang/String;

.field public K:I

.field public O:Z

.field public P:Ljava/lang/String;

.field public X:I

.field public final a:Z

.field public final b:[Ljava/lang/CharSequence;

.field public final c:[F

.field public d:Z

.field public e:I

.field public final f:I

.field public final g:Ljava/lang/String;

.field public final h:Z

.field public o:Ljava/lang/String;

.field public p:F

.field public x:I

.field public y:F

.field public О:Ljava/lang/String;

.field public Р:Ljava/lang/String;

.field public final С:[I

.field public о:I

.field public р:Landroid/graphics/drawable/Drawable;

.field public final с:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1, v1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 11

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/high16 v0, -0x80000000

    .line 4
    iput v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->e:I

    .line 5
    sget-object v1, Lׅ/m91;->y0:[I

    invoke-virtual {p1, p2, v1, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p2

    const p3, 0x7f04012e

    const/4 p4, 0x0

    .line 6
    invoke-virtual {p2, p4, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    const/4 v1, 0x5

    const/16 v2, 0x64

    .line 7
    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    iput v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->A:I

    const/4 v1, 0x6

    .line 8
    invoke-virtual {p2, v1, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    iput v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->X:I

    const/4 v1, 0x7

    const/4 v2, 0x1

    .line 9
    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    iput v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->x:I

    if-nez v1, :cond_0

    .line 10
    iput v2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->x:I

    :cond_0
    const/4 v1, 0x2

    const/high16 v3, -0x40800000    # -1.0f

    .line 11
    invoke-virtual {p2, v1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v4

    iput v4, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->y:F

    const/high16 v4, 0x7fc00000    # Float.NaN

    .line 12
    invoke-virtual {p2, v2, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v4

    .line 13
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-eqz v5, :cond_1

    const/high16 v4, -0x80000000

    goto :goto_0

    :cond_1
    float-to-int v4, v4

    :goto_0
    iput v4, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->K:I

    const/16 v4, 0x9

    .line 14
    invoke-virtual {p2, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->H:Ljava/lang/String;

    const/16 v4, 0xe

    .line 15
    invoke-virtual {p2, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->Р:Ljava/lang/String;

    const/16 v4, 0xa

    .line 16
    invoke-virtual {p2, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->P:Ljava/lang/String;

    const/16 v4, 0xb

    .line 17
    invoke-virtual {p2, v4}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v4

    iput-object v4, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->р:Landroid/graphics/drawable/Drawable;

    const/16 v4, 0xc

    const/4 v5, 0x0

    .line 18
    invoke-virtual {p2, v4, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v4

    iput v4, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    const/16 v4, 0xd

    .line 19
    invoke-virtual {p2, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->О:Ljava/lang/String;

    .line 20
    invoke-static {v4}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->х(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_2

    .line 21
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->O:Z

    .line 22
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->getSummary()Ljava/lang/CharSequence;

    move-result-object v4

    const/16 v6, 0xf

    .line 23
    invoke-virtual {p2, v6}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v6

    iput-object v6, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->o:Ljava/lang/String;

    const/16 v6, 0x10

    .line 24
    invoke-virtual {p2, v6}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v7

    iput-object v7, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->C:Ljava/lang/String;

    const/4 v7, 0x4

    .line 25
    invoke-virtual {p2, v7, p4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v8

    const/4 v9, 0x3

    if-eqz v8, :cond_8

    .line 26
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v10

    invoke-virtual {v10, v8}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    move-result-object v8

    .line 27
    invoke-virtual {v8}, Landroid/content/res/TypedArray;->length()I

    move-result v10

    if-lt v10, v1, :cond_7

    .line 28
    invoke-virtual {v8, p4}, Landroid/content/res/TypedArray;->getType(I)I

    move-result v1

    if-lt v1, v6, :cond_3

    const/16 v6, 0x1f

    if-gt v1, v6, :cond_3

    .line 29
    invoke-virtual {v8}, Landroid/content/res/TypedArray;->length()I

    move-result v1

    new-array v6, v1, [I

    iput-object v6, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->С:[I

    const/4 v7, 0x0

    :goto_1
    if-ge v7, v1, :cond_5

    .line 30
    invoke-virtual {v8, v7, p4}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v10

    aput v10, v6, v7

    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_3
    if-ne v1, v7, :cond_4

    .line 31
    invoke-virtual {v8}, Landroid/content/res/TypedArray;->length()I

    move-result v1

    new-array v6, v1, [F

    iput-object v6, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->c:[F

    const/4 v7, 0x0

    :goto_2
    if-ge v7, v1, :cond_5

    .line 32
    invoke-virtual {v8, v7, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v10

    aput v10, v6, v7

    add-int/lit8 v7, v7, 0x1

    goto :goto_2

    :cond_4
    if-ne v1, v9, :cond_6

    .line 33
    invoke-virtual {v8}, Landroid/content/res/TypedArray;->length()I

    move-result v1

    new-array v6, v1, [Ljava/lang/String;

    iput-object v6, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->с:[Ljava/lang/String;

    const/4 v7, 0x0

    :goto_3
    if-ge v7, v1, :cond_5

    .line 34
    invoke-virtual {v8, v7}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v10

    aput-object v10, v6, v7

    add-int/lit8 v7, v7, 0x1

    goto :goto_3

    .line 35
    :cond_5
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->a:Z

    .line 36
    iput p4, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->X:I

    .line 37
    invoke-virtual {v8}, Landroid/content/res/TypedArray;->length()I

    move-result v1

    sub-int/2addr v1, v2

    iput v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->A:I

    .line 38
    iput v2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->x:I

    .line 39
    iput v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->y:F

    .line 40
    iput v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->K:I

    .line 41
    iput v5, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    goto :goto_4

    .line 42
    :cond_6
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1, v1}, Ljava/lang/AssertionError;-><init>(I)V

    throw p1

    .line 43
    :cond_7
    :goto_4
    invoke-virtual {v8}, Landroid/content/res/TypedArray;->recycle()V

    .line 44
    :cond_8
    invoke-virtual {p2, v9}, Landroid/content/res/TypedArray;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->b:[Ljava/lang/CharSequence;

    const/16 v0, 0x11

    .line 45
    invoke-virtual {p2, v0, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v0

    .line 46
    iput v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->f:I

    if-lez v0, :cond_a

    if-ne v0, v2, :cond_9

    const v1, 0x7f08027b

    goto :goto_5

    :cond_9
    const/4 v1, 0x0

    .line 47
    :goto_5
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_6

    :cond_a
    const/4 p1, 0x0

    .line 48
    :goto_6
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->g:Ljava/lang/String;

    .line 49
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 50
    invoke-static {v0, p0}, Lׅ/s21;->K(ILandroid/preference/Preference;)Z

    move-result p1

    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->h:Z

    if-lez v0, :cond_b

    .line 51
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x1a

    if-lt p1, p2, :cond_b

    .line 52
    invoke-virtual {p0, p4}, Landroid/preference/Preference;->setSingleLineTitle(Z)V

    .line 53
    :cond_b
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->O:Z

    if-nez p1, :cond_d

    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->o:Ljava/lang/String;

    if-nez p1, :cond_c

    invoke-static {v4}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->х(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_d

    .line 54
    :cond_c
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->O:Z

    .line 55
    :cond_d
    invoke-virtual {p0, p3}, Landroid/preference/Preference;->setLayoutResource(I)V

    .line 56
    invoke-static {p0, v2}, Lׅ/qf0;->H(Landroid/preference/Preference;Z)V

    return-void
.end method

.method public static х(Ljava/lang/CharSequence;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/16 v0, 0x3c

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/4 v0, -0x1

    .line 14
    if-eq p0, v0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method


# virtual methods
.method public final A(I)Ljava/lang/CharSequence;
    .locals 5

    .line 1
    invoke-super {p0}, Landroid/preference/Preference;->getSummary()Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_9

    .line 7
    .line 8
    iget-object v2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->О:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v2, :cond_2

    .line 11
    .line 12
    iget v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->e:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    if-eq v3, v4, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v3, p1

    .line 20
    :goto_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->В(ILjava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->O:Z

    .line 37
    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    const-string p1, "<br><br>"

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const-string p1, "\n\n"

    .line 44
    .line 45
    :goto_1
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p0, v3, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->В(ILjava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->В(ILjava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    :goto_2
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->o:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz v0, :cond_4

    .line 75
    .line 76
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->C:Ljava/lang/String;

    .line 77
    .line 78
    if-eqz v0, :cond_3

    .line 79
    .line 80
    const-string v1, "<a href=\'"

    .line 81
    .line 82
    const-string v2, "\'><sup><small>"

    .line 83
    .line 84
    invoke-static {v1, v0, v2}, Lׅ/hw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->o:Ljava/lang/String;

    .line 89
    .line 90
    const-string v2, "</small></sup></a>"

    .line 91
    .line 92
    invoke-static {v0, v1, v2}, Lׅ/hw1;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    goto :goto_3

    .line 97
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    const-string v1, "<sup><small>"

    .line 100
    .line 101
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->o:Ljava/lang/String;

    .line 105
    .line 106
    const-string v2, "</small></sup>"

    .line 107
    .line 108
    invoke-static {v0, v1, v2}, Lׅ/hw1;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    :cond_4
    :goto_3
    if-eqz v1, :cond_6

    .line 113
    .line 114
    if-eqz p1, :cond_5

    .line 115
    .line 116
    new-instance v0, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string v1, "<br>"

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    goto :goto_4

    .line 137
    :cond_5
    move-object p1, v1

    .line 138
    :cond_6
    :goto_4
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->O:Z

    .line 139
    .line 140
    if-eqz v0, :cond_8

    .line 141
    .line 142
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 147
    .line 148
    const/16 v1, 0x18

    .line 149
    .line 150
    if-lt v0, v1, :cond_7

    .line 151
    .line 152
    invoke-static {p1}, Lׅ/kg;->x(Ljava/lang/String;)Landroid/text/Spanned;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    return-object p1

    .line 157
    :cond_7
    invoke-static {p1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    :cond_8
    return-object p1

    .line 162
    :cond_9
    return-object v1
.end method

.method public final B(I)I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->С:[I

    .line 3
    .line 4
    if-eqz v1, :cond_2

    .line 5
    .line 6
    array-length v2, v1

    .line 7
    add-int/lit8 v2, v2, -0x1

    .line 8
    .line 9
    invoke-static {p1, v0, v2}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget v2, v1, p1

    .line 14
    .line 15
    invoke-virtual {p0, v2}, Landroid/preference/Preference;->getPersistedInt(I)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    :goto_0
    array-length v3, v1

    .line 20
    if-ge v0, v3, :cond_1

    .line 21
    .line 22
    aget v3, v1, v0

    .line 23
    .line 24
    if-ne v2, v3, :cond_0

    .line 25
    .line 26
    return v0

    .line 27
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return p1

    .line 31
    :cond_2
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->c:[F

    .line 32
    .line 33
    if-eqz v1, :cond_5

    .line 34
    .line 35
    array-length v2, v1

    .line 36
    add-int/lit8 v2, v2, -0x1

    .line 37
    .line 38
    invoke-static {p1, v0, v2}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    aget v2, v1, p1

    .line 43
    .line 44
    invoke-virtual {p0, v2}, Landroid/preference/Preference;->getPersistedFloat(F)F

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    :goto_1
    array-length v3, v1

    .line 49
    if-ge v0, v3, :cond_4

    .line 50
    .line 51
    aget v3, v1, v0

    .line 52
    .line 53
    cmpl-float v3, v2, v3

    .line 54
    .line 55
    if-nez v3, :cond_3

    .line 56
    .line 57
    return v0

    .line 58
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_4
    return p1

    .line 62
    :cond_5
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->с:[Ljava/lang/String;

    .line 63
    .line 64
    if-eqz v1, :cond_8

    .line 65
    .line 66
    array-length v2, v1

    .line 67
    add-int/lit8 v2, v2, -0x1

    .line 68
    .line 69
    invoke-static {p1, v0, v2}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    aget-object v2, v1, p1

    .line 74
    .line 75
    invoke-virtual {p0, v2}, Landroid/preference/Preference;->getPersistedString(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    :goto_2
    array-length v3, v1

    .line 80
    if-ge v0, v3, :cond_7

    .line 81
    .line 82
    aget-object v3, v1, v0

    .line 83
    .line 84
    invoke-static {v2, v3}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_6

    .line 89
    .line 90
    return v0

    .line 91
    :cond_6
    add-int/lit8 v0, v0, 0x1

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_7
    return p1

    .line 95
    :cond_8
    new-instance p1, Ljava/lang/AssertionError;

    .line 96
    .line 97
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 98
    .line 99
    .line 100
    throw p1
.end method

.method public getSummary()Ljava/lang/CharSequence;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->B(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->A(I)Ljava/lang/CharSequence;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    cmpl-float v0, v0, v1

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->А(I)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    int-to-float v0, v0

    .line 30
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->getPersistedFloat(F)F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 35
    .line 36
    mul-float v0, v0, v1

    .line 37
    .line 38
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->A(I)Ljava/lang/CharSequence;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 48
    .line 49
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->А(I)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->getPersistedInt(I)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->A(I)Ljava/lang/CharSequence;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    return-object v0
.end method

.method public getTitle()Ljava/lang/CharSequence;
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/preference/Preference;->getTitle()Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->f:I

    .line 6
    .line 7
    if-lez v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->g:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v1, v0}, Lׅ/s21;->O(Ljava/lang/String;Ljava/lang/CharSequence;)Lׅ/dw1;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public notifyChanged()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/preference/Preference;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onBindView(Landroid/view/View;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->onBindView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x1020016

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/widget/TextView;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->f:I

    .line 18
    .line 19
    if-lez v3, :cond_0

    .line 20
    .line 21
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    .line 23
    const/16 v5, 0x1a

    .line 24
    .line 25
    if-ge v4, v5, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 28
    .line 29
    .line 30
    :cond_0
    if-lez v3, :cond_1

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v3, 0x0

    .line 35
    :goto_0
    iget-boolean v4, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->h:Z

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-static {v0, v3, v4, v5, p0}, Lׅ/s21;->A(Landroid/widget/TextView;ZZLׅ/n71;Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->o:Ljava/lang/String;

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->C:Ljava/lang/String;

    .line 46
    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    const v0, 0x1020010

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Landroid/widget/TextView;

    .line 57
    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 68
    .line 69
    .line 70
    :cond_3
    const v0, 0x7f0d02e2

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Lcom/maxmpz/audioplayer/widget/TickSeekBar;

    .line 78
    .line 79
    invoke-virtual {v0, p0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 80
    .line 81
    .line 82
    iget-boolean v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->B:Z

    .line 83
    .line 84
    if-eqz v3, :cond_4

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    iget-boolean v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->a:Z

    .line 88
    .line 89
    if-eqz v3, :cond_5

    .line 90
    .line 91
    iget v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 92
    .line 93
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->B(I)I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->Х(I)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_5
    iget v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 102
    .line 103
    const/4 v4, 0x0

    .line 104
    cmpl-float v3, v3, v4

    .line 105
    .line 106
    if-eqz v3, :cond_6

    .line 107
    .line 108
    iget v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 109
    .line 110
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->А(I)I

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    int-to-float v3, v3

    .line 115
    iget v4, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 116
    .line 117
    div-float/2addr v3, v4

    .line 118
    invoke-virtual {p0, v3}, Landroid/preference/Preference;->getPersistedFloat(F)F

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    iget v4, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 123
    .line 124
    mul-float v3, v3, v4

    .line 125
    .line 126
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->Х(I)V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_6
    iget v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 135
    .line 136
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->А(I)I

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    invoke-virtual {p0, v3}, Landroid/preference/Preference;->getPersistedInt(I)I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->Х(I)V

    .line 145
    .line 146
    .line 147
    :goto_1
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->d:Z

    .line 148
    .line 149
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->A:I

    .line 150
    .line 151
    iget v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->X:I

    .line 152
    .line 153
    sub-int/2addr v1, v3

    .line 154
    iget v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->x:I

    .line 155
    .line 156
    div-int/2addr v1, v3

    .line 157
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 158
    .line 159
    .line 160
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->d:Z

    .line 161
    .line 162
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 163
    .line 164
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0}, Landroid/preference/Preference;->isEnabled()Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 172
    .line 173
    .line 174
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->р:Landroid/graphics/drawable/Drawable;

    .line 175
    .line 176
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/widget/TickSeekBar;->setTickMark(Landroid/graphics/drawable/Drawable;)V

    .line 177
    .line 178
    .line 179
    const v0, 0x7f0d02fb

    .line 180
    .line 181
    .line 182
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    check-cast v0, Landroid/widget/TextView;

    .line 187
    .line 188
    const/16 v1, 0x8

    .line 189
    .line 190
    if-eqz v0, :cond_8

    .line 191
    .line 192
    iget-object v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->H:Ljava/lang/String;

    .line 193
    .line 194
    if-eqz v3, :cond_7

    .line 195
    .line 196
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 197
    .line 198
    .line 199
    iget-object v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->H:Ljava/lang/String;

    .line 200
    .line 201
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 202
    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 206
    .line 207
    .line 208
    :cond_8
    :goto_2
    const v0, 0x7f0d045e

    .line 209
    .line 210
    .line 211
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    check-cast v0, Landroid/widget/TextView;

    .line 216
    .line 217
    if-eqz v0, :cond_a

    .line 218
    .line 219
    iget-object v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->Р:Ljava/lang/String;

    .line 220
    .line 221
    if-eqz v3, :cond_9

    .line 222
    .line 223
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 224
    .line 225
    .line 226
    iget-object v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->Р:Ljava/lang/String;

    .line 227
    .line 228
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 229
    .line 230
    .line 231
    goto :goto_3

    .line 232
    :cond_9
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 233
    .line 234
    .line 235
    :cond_a
    :goto_3
    const v0, 0x7f0d02fc

    .line 236
    .line 237
    .line 238
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    check-cast p1, Landroid/widget/TextView;

    .line 243
    .line 244
    if-eqz p1, :cond_c

    .line 245
    .line 246
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->P:Ljava/lang/String;

    .line 247
    .line 248
    if-eqz v0, :cond_b

    .line 249
    .line 250
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 251
    .line 252
    .line 253
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->P:Ljava/lang/String;

    .line 254
    .line 255
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 256
    .line 257
    .line 258
    return-void

    .line 259
    :cond_b
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 260
    .line 261
    .line 262
    :cond_c
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->onClick()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onGetDefaultValue(Landroid/content/res/TypedArray;I)Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->А(I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz p3, :cond_1

    .line 11
    .line 12
    iget p3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->K:I

    .line 13
    .line 14
    const/high16 v1, -0x80000000

    .line 15
    .line 16
    if-eq p3, v1, :cond_1

    .line 17
    .line 18
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->x:I

    .line 19
    .line 20
    sub-int v2, p3, v1

    .line 21
    .line 22
    if-lt v0, v2, :cond_1

    .line 23
    .line 24
    add-int/2addr v1, p3

    .line 25
    if-gt v0, v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0, p3}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->Х(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iput p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 32
    .line 33
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroid/view/ViewGroup;

    .line 38
    .line 39
    const p2, 0x1020010

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Landroid/widget/TextView;

    .line 47
    .line 48
    iget p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 49
    .line 50
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->А(I)I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->A(I)Ljava/lang/CharSequence;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final onSetInitialValue(ZLjava/lang/Object;)V
    .locals 4

    .line 1
    :try_start_0
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->С:[I

    .line 6
    .line 7
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->c:[F

    .line 8
    .line 9
    iget-object v2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->с:[Ljava/lang/String;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->B(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->Х(I)V
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto/16 :goto_6

    .line 23
    .line 24
    :catch_0
    move-exception p1

    .line 25
    goto/16 :goto_5

    .line 26
    .line 27
    :cond_0
    const-string p1, "SeekbarPreference"

    .line 28
    .line 29
    const-string v3, ""

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    :try_start_1
    instance-of v0, p2, Ljava/lang/Integer;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    move-object v0, p2

    .line 38
    check-cast v0, Ljava/lang/Integer;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move-object v0, p2

    .line 48
    check-cast v0, Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    :goto_0
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->persistInt(I)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    .line 56
    .line 57
    goto/16 :goto_6

    .line 58
    .line 59
    :goto_1
    :try_start_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-static {p1, p2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catch Ljava/lang/ClassCastException; {:try_start_2 .. :try_end_2} :catch_0

    .line 72
    .line 73
    .line 74
    goto/16 :goto_6

    .line 75
    .line 76
    :cond_2
    if-eqz v1, :cond_4

    .line 77
    .line 78
    :try_start_3
    instance-of v0, p2, Ljava/lang/Float;

    .line 79
    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    move-object v0, p2

    .line 83
    check-cast v0, Ljava/lang/Float;

    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    goto :goto_2

    .line 90
    :catchall_1
    move-exception v0

    .line 91
    goto :goto_3

    .line 92
    :cond_3
    move-object v0, p2

    .line 93
    check-cast v0, Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    :goto_2
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->persistFloat(F)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 100
    .line 101
    .line 102
    goto/16 :goto_6

    .line 103
    .line 104
    :goto_3
    :try_start_4
    new-instance v1, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-static {p1, p2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catch Ljava/lang/ClassCastException; {:try_start_4 .. :try_end_4} :catch_0

    .line 117
    .line 118
    .line 119
    goto/16 :goto_6

    .line 120
    .line 121
    :cond_4
    if-eqz v2, :cond_5

    .line 122
    .line 123
    :try_start_5
    move-object v0, p2

    .line 124
    check-cast v0, Ljava/lang/String;

    .line 125
    .line 126
    invoke-super {p0, v0}, Landroid/preference/Preference;->persistString(Ljava/lang/String;)Z
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 127
    .line 128
    .line 129
    goto/16 :goto_6

    .line 130
    .line 131
    :catch_1
    move-exception v0

    .line 132
    :try_start_6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    invoke-static {p1, p2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 145
    .line 146
    .line 147
    goto/16 :goto_6

    .line 148
    .line 149
    :cond_5
    new-instance p1, Ljava/lang/AssertionError;

    .line 150
    .line 151
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 152
    .line 153
    .line 154
    throw p1

    .line 155
    :cond_6
    const/4 v0, 0x0

    .line 156
    if-eqz p1, :cond_8

    .line 157
    .line 158
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 159
    .line 160
    cmpl-float p1, p1, v0

    .line 161
    .line 162
    if-eqz p1, :cond_7

    .line 163
    .line 164
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 165
    .line 166
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->А(I)I

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    int-to-float p1, p1

    .line 171
    iget p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 172
    .line 173
    div-float/2addr p1, p2

    .line 174
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->getPersistedFloat(F)F

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    iget p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 179
    .line 180
    mul-float p1, p1, p2

    .line 181
    .line 182
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 183
    .line 184
    .line 185
    move-result p1

    .line 186
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->Х(I)V

    .line 187
    .line 188
    .line 189
    goto :goto_6

    .line 190
    :cond_7
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 191
    .line 192
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->А(I)I

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->getPersistedInt(I)I

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->Х(I)V

    .line 201
    .line 202
    .line 203
    goto :goto_6

    .line 204
    :cond_8
    instance-of p1, p2, Ljava/lang/Integer;

    .line 205
    .line 206
    if-eqz p1, :cond_9

    .line 207
    .line 208
    check-cast p2, Ljava/lang/Integer;

    .line 209
    .line 210
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->setValue(I)V

    .line 215
    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_9
    instance-of p1, p2, Ljava/lang/Float;

    .line 219
    .line 220
    if-eqz p1, :cond_a

    .line 221
    .line 222
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 223
    .line 224
    cmpl-float p1, p1, v0

    .line 225
    .line 226
    if-eqz p1, :cond_a

    .line 227
    .line 228
    check-cast p2, Ljava/lang/Float;

    .line 229
    .line 230
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 231
    .line 232
    .line 233
    move-result p1

    .line 234
    iget p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 235
    .line 236
    mul-float p1, p1, p2

    .line 237
    .line 238
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->setValue(I)V

    .line 243
    .line 244
    .line 245
    goto :goto_6

    .line 246
    :cond_a
    instance-of p1, p2, Ljava/lang/String;
    :try_end_6
    .catch Ljava/lang/ClassCastException; {:try_start_6 .. :try_end_6} :catch_0

    .line 247
    .line 248
    if-eqz p1, :cond_c

    .line 249
    .line 250
    :try_start_7
    iget p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 251
    .line 252
    cmpl-float p1, p1, v0

    .line 253
    .line 254
    if-eqz p1, :cond_b

    .line 255
    .line 256
    check-cast p2, Ljava/lang/String;

    .line 257
    .line 258
    invoke-static {p2}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 259
    .line 260
    .line 261
    move-result p1

    .line 262
    iget p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 263
    .line 264
    mul-float p1, p1, p2

    .line 265
    .line 266
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 267
    .line 268
    .line 269
    move-result p1

    .line 270
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->setValue(I)V

    .line 271
    .line 272
    .line 273
    goto :goto_6

    .line 274
    :catch_2
    move-exception p1

    .line 275
    goto :goto_4

    .line 276
    :cond_b
    check-cast p2, Ljava/lang/String;

    .line 277
    .line 278
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 279
    .line 280
    .line 281
    move-result p1

    .line 282
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->setValue(I)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2

    .line 283
    .line 284
    .line 285
    goto :goto_6

    .line 286
    :goto_4
    :try_start_8
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_8
    .catch Ljava/lang/ClassCastException; {:try_start_8 .. :try_end_8} :catch_0

    .line 287
    .line 288
    .line 289
    goto :goto_6

    .line 290
    :goto_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 291
    .line 292
    .line 293
    :cond_c
    :goto_6
    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->B:Z

    .line 3
    .line 4
    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->B:Z

    .line 3
    .line 4
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->А(I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->a:Z

    .line 11
    .line 12
    if-eqz v1, :cond_7

    .line 13
    .line 14
    if-ltz v0, :cond_6

    .line 15
    .line 16
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->С:[I

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    array-length v2, v1

    .line 21
    if-ge v0, v2, :cond_0

    .line 22
    .line 23
    aget v0, v1, v0

    .line 24
    .line 25
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p0, v1}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_9

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->persistInt(I)Z

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 40
    .line 41
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(I)V

    .line 42
    .line 43
    .line 44
    throw p1

    .line 45
    :cond_1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->c:[F

    .line 46
    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    array-length v2, v1

    .line 50
    if-ge v0, v2, :cond_2

    .line 51
    .line 52
    aget v0, v1, v0

    .line 53
    .line 54
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {p0, v1}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_9

    .line 63
    .line 64
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->persistFloat(F)Z

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    .line 69
    .line 70
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(I)V

    .line 71
    .line 72
    .line 73
    throw p1

    .line 74
    :cond_3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->с:[Ljava/lang/String;

    .line 75
    .line 76
    if-eqz v1, :cond_5

    .line 77
    .line 78
    array-length v2, v1

    .line 79
    if-ge v0, v2, :cond_4

    .line 80
    .line 81
    aget-object v0, v1, v0

    .line 82
    .line 83
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_9

    .line 88
    .line 89
    invoke-super {p0, v0}, Landroid/preference/Preference;->persistString(Ljava/lang/String;)Z

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    new-instance p1, Ljava/lang/AssertionError;

    .line 94
    .line 95
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(I)V

    .line 96
    .line 97
    .line 98
    throw p1

    .line 99
    :cond_5
    new-instance p1, Ljava/lang/AssertionError;

    .line 100
    .line 101
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 102
    .line 103
    .line 104
    throw p1

    .line 105
    :cond_6
    new-instance p1, Ljava/lang/AssertionError;

    .line 106
    .line 107
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(I)V

    .line 108
    .line 109
    .line 110
    throw p1

    .line 111
    :cond_7
    iget v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 112
    .line 113
    const/4 v2, 0x0

    .line 114
    cmpl-float v2, v1, v2

    .line 115
    .line 116
    if-eqz v2, :cond_8

    .line 117
    .line 118
    int-to-float v0, v0

    .line 119
    div-float/2addr v0, v1

    .line 120
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {p0, v1}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_9

    .line 129
    .line 130
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->persistFloat(F)Z

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_8
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {p0, v1}, Landroid/preference/Preference;->callChangeListener(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-eqz v1, :cond_9

    .line 143
    .line 144
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->persistInt(I)Z

    .line 145
    .line 146
    .line 147
    :cond_9
    :goto_0
    if-eqz v1, :cond_a

    .line 148
    .line 149
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->notifyChanged()V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_a
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 154
    .line 155
    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 156
    .line 157
    .line 158
    return-void
.end method

.method public persistFloat(F)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->persistFloat(F)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public persistInt(I)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->persistInt(I)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final persistString(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->persistString(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public setMax(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->A:I

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->A:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->notifyChanged()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setOnProgressChangedListener(Lׅ/ln1;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setSummary(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->O:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->х(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->O:Z

    .line 13
    .line 14
    :cond_0
    invoke-super {p0, p1}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public setSummary2(I)V
    .locals 1

    .line 4
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->О:Ljava/lang/String;

    .line 5
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->O:Z

    if-nez v0, :cond_0

    invoke-static {p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->х(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->O:Z

    :cond_0
    return-void
.end method

.method public setSummary2(Ljava/lang/String;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->О:Ljava/lang/String;

    .line 2
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->O:Z

    if-nez v0, :cond_0

    invoke-static {p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->х(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->O:Z

    :cond_0
    return-void
.end method

.method public setSummary2Value(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->e:I

    .line 2
    .line 3
    return-void
.end method

.method public setSup(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setValue(I)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->Х(I)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->a:Z

    .line 5
    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    if-ltz p1, :cond_4

    .line 9
    .line 10
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->С:[I

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    array-length v1, v0

    .line 15
    if-ge p1, v1, :cond_2

    .line 16
    .line 17
    aget p1, v0, p1

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->persistInt(I)Z

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->c:[F

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    array-length v1, v0

    .line 28
    if-ge p1, v1, :cond_2

    .line 29
    .line 30
    aget p1, v0, p1

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->persistFloat(F)Z

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->с:[Ljava/lang/String;

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    array-length v1, v0

    .line 41
    if-ge p1, v1, :cond_2

    .line 42
    .line 43
    aget-object p1, v0, p1

    .line 44
    .line 45
    invoke-super {p0, p1}, Landroid/preference/Preference;->persistString(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    :cond_2
    return-void

    .line 49
    :cond_3
    new-instance p1, Ljava/lang/AssertionError;

    .line 50
    .line 51
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 52
    .line 53
    .line 54
    throw p1

    .line 55
    :cond_4
    const-string v0, ""

    .line 56
    .line 57
    invoke-static {p1, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const-string v0, "SeekbarPreference"

    .line 62
    .line 63
    invoke-static {v0, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_5
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 68
    .line 69
    const/4 v1, 0x0

    .line 70
    cmpl-float v1, v0, v1

    .line 71
    .line 72
    if-eqz v1, :cond_6

    .line 73
    .line 74
    int-to-float p1, p1

    .line 75
    div-float/2addr p1, v0

    .line 76
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->persistFloat(F)Z

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_6
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->persistInt(I)Z

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "SeekbarPreference@"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v1, " "

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->getTitle()Ljava/lang/CharSequence;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method public final А(I)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->x:I

    .line 2
    .line 3
    mul-int p1, p1, v0

    .line 4
    .line 5
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->X:I

    .line 6
    .line 7
    add-int/2addr p1, v0

    .line 8
    return p1
.end method

.method public В(ILjava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    const/16 v0, 0x25

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, -0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    return-object p2

    .line 11
    :cond_0
    :try_start_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->b:[Ljava/lang/CharSequence;

    .line 12
    .line 13
    iget-boolean v3, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->a:Z

    .line 14
    .line 15
    if-eqz v3, :cond_7

    .line 16
    .line 17
    if-gez p1, :cond_1

    .line 18
    .line 19
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->с:[Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v1, :cond_3

    .line 27
    .line 28
    array-length v2, v1

    .line 29
    if-ge p1, v2, :cond_3

    .line 30
    .line 31
    aget-object v0, v1, p1

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const-string v0, ""

    .line 37
    .line 38
    :goto_0
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0, p2}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    return-object p1

    .line 47
    :cond_3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->С:[I

    .line 48
    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    array-length v2, v1

    .line 52
    if-ge p1, v2, :cond_4

    .line 53
    .line 54
    aget v0, v1, p1

    .line 55
    .line 56
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-static {v0, p2}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    return-object p1

    .line 65
    :cond_4
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->c:[F

    .line 66
    .line 67
    if-eqz v1, :cond_5

    .line 68
    .line 69
    array-length v2, v1

    .line 70
    if-ge p1, v2, :cond_5

    .line 71
    .line 72
    aget v0, v1, p1

    .line 73
    .line 74
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-static {v0, p2}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    return-object p1

    .line 83
    :cond_5
    if-eqz v0, :cond_6

    .line 84
    .line 85
    array-length v1, v0

    .line 86
    if-ge p1, v1, :cond_6

    .line 87
    .line 88
    aget-object v0, v0, p1

    .line 89
    .line 90
    invoke-static {v0, p2}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    return-object p1

    .line 95
    :cond_6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {v0, p2}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    return-object p1

    .line 104
    :cond_7
    if-eqz v1, :cond_9

    .line 105
    .line 106
    if-ltz p1, :cond_9

    .line 107
    .line 108
    array-length v3, v1

    .line 109
    if-ge p1, v3, :cond_9

    .line 110
    .line 111
    aget-object v3, v1, p1

    .line 112
    .line 113
    const/4 v4, 0x0

    .line 114
    invoke-static {v3, v4, v0}, Lcom/maxmpz/utils/TUtils;->х(Ljava/lang/CharSequence;IC)I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eq v0, v2, :cond_8

    .line 119
    .line 120
    aget-object v0, v1, p1

    .line 121
    .line 122
    invoke-static {v0, p2}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    return-object p1

    .line 127
    :cond_8
    aget-object v0, v1, p1

    .line 128
    .line 129
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    return-object p1

    .line 134
    :cond_9
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->y:F

    .line 135
    .line 136
    const/4 v1, 0x0

    .line 137
    cmpg-float v1, v0, v1

    .line 138
    .line 139
    if-gez v1, :cond_a

    .line 140
    .line 141
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-static {v0, p2}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    return-object p1

    .line 150
    :cond_a
    int-to-float v1, p1

    .line 151
    div-float/2addr v1, v0

    .line 152
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-static {v0, p2}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 160
    return-object p1

    .line 161
    :catchall_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    const-string v1, "BAD msg="

    .line 164
    .line 165
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    const-string p2, " val="

    .line 172
    .line 173
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    return-object p1
.end method

.method public final Х(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->X:I

    .line 2
    .line 3
    sub-int/2addr p1, v0

    .line 4
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->x:I

    .line 5
    .line 6
    div-int/2addr p1, v0

    .line 7
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->о:I

    .line 8
    .line 9
    return-void
.end method
