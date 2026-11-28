.class public final Lcom/auris/audioplayer/preference/SettingsSearchLayout;
.super Lcom/auris/widget/base/SceneFastLayout;
.source "_"

# interfaces
.implements Lׅ/lh0;
.implements Landroid/text/TextWatcher;
.implements Lcom/auris/widget/MsgBusSubscriber;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "CustomViewStyleable"
    }
.end annotation


# static fields
.field public static final J:[Ljava/lang/String;


# instance fields
.field public D:Lcom/auris/widget/list/PowerList;

.field public E:Lׅ/fu1;

.field public F:Ljava/lang/String;

.field public G:Lcom/auris/widget/base/EditText;

.field public final I:Lcom/auris/widget/MsgBus;

.field public final v:I

.field public final w:I

.field public final z:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    const-string v6, "pref_uri"

    .line 2
    .line 3
    const-string v7, "type"

    .line 4
    .line 5
    const-string v0, "pref_search._id"

    .line 6
    .line 7
    const-string v1, "title"

    .line 8
    .line 9
    const-string v2, "summary"

    .line 10
    .line 11
    const-string v3, "breadcrumb"

    .line 12
    .line 13
    const-string v4, "icon"

    .line 14
    .line 15
    const-string v5, "pref_key"

    .line 16
    .line 17
    filled-new-array/range {v0 .. v7}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->J:[Ljava/lang/String;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auris/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lׅ/wa1;->u:[I

    .line 5
    .line 6
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    const/4 v0, 0x0

    .line 11
    const/16 v1, 0x64

    .line 12
    .line 13
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->w:I

    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->z:I

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->v:I

    .line 32
    .line 33
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 34
    .line 35
    .line 36
    const p2, 0x7f0d015b

    .line 37
    .line 38
    .line 39
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->I:Lcom/auris/widget/MsgBus;

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final synthetic N0(Lׅ/x61;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final O(Lׅ/x61;Landroid/view/View;)Z
    .locals 12

    .line 1
    iget v2, p1, Lׅ/x61;->В:I

    .line 2
    .line 3
    iget-object v3, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->E:Lׅ/fu1;

    .line 4
    .line 5
    const/4 v4, 0x0

    .line 6
    if-nez v3, :cond_0

    .line 7
    .line 8
    goto/16 :goto_2

    .line 9
    .line 10
    :cond_0
    iget-object v5, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->D:Lcom/auris/widget/list/PowerList;

    .line 11
    .line 12
    if-nez v5, :cond_1

    .line 13
    .line 14
    goto/16 :goto_2

    .line 15
    .line 16
    :cond_1
    invoke-virtual {v3, v2}, Lׅ/fu1;->o(I)I

    .line 17
    .line 18
    .line 19
    move-result v6

    .line 20
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 21
    .line 22
    .line 23
    move-result v7

    .line 24
    const v8, 0x7f0d001e

    .line 25
    .line 26
    .line 27
    if-ne v7, v8, :cond_8

    .line 28
    .line 29
    iget-object v7, v5, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    instance-of v9, v8, Landroid/app/Application;

    .line 36
    .line 37
    if-nez v9, :cond_2

    .line 38
    .line 39
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    :cond_2
    const-string v9, "RestLibrary"

    .line 44
    .line 45
    invoke-virtual {v8, v9}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    check-cast v8, Lׅ/mg1;

    .line 50
    .line 51
    if-eqz v8, :cond_7

    .line 52
    .line 53
    const v9, 0x7f0400cf

    .line 54
    .line 55
    .line 56
    const v10, 0x7f0d0037

    .line 57
    .line 58
    .line 59
    const/4 v11, 0x1

    .line 60
    if-ne v6, v9, :cond_3

    .line 61
    .line 62
    invoke-virtual {v7, v11, v11}, Lׅ/jp1;->В(ZZ)Z

    .line 63
    .line 64
    .line 65
    invoke-virtual {v7, v11, v4}, Lׅ/jp1;->у(ZZ)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v7}, Lׅ/jp1;->Х()Z

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-static {v0, v10}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    new-instance v5, Lׅ/vl;

    .line 80
    .line 81
    invoke-virtual {v8}, Lׅ/mg1;->getSettings()Lׅ/mj1;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    const/4 v3, 0x0

    .line 86
    invoke-direct {v5, v2, v3, v11}, Lׅ/vl;-><init>(Lׅ/ge;Ljava/lang/String;Z)V

    .line 87
    .line 88
    .line 89
    const v2, 0x7f0d046a

    .line 90
    .line 91
    .line 92
    const/4 v3, 0x0

    .line 93
    const/4 v4, 0x0

    .line 94
    move-object v1, p0

    .line 95
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    return v11

    .line 99
    :cond_3
    const v1, 0x7f0400d6

    .line 100
    .line 101
    .line 102
    if-ne v6, v1, :cond_6

    .line 103
    .line 104
    invoke-virtual {v7, v11, v11}, Lׅ/jp1;->В(ZZ)Z

    .line 105
    .line 106
    .line 107
    iget-object v1, v5, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 108
    .line 109
    invoke-virtual {v1}, Lׅ/vj0;->X()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    const/4 v5, 0x2

    .line 114
    if-ne v1, v5, :cond_4

    .line 115
    .line 116
    invoke-virtual {v7, v11, v4}, Lׅ/jp1;->у(ZZ)V

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_4
    invoke-virtual {v7, p1, v11, v4, v4}, Lׅ/jp1;->К(Lׅ/x61;ZZZ)Z

    .line 121
    .line 122
    .line 123
    :goto_0
    invoke-virtual {v7}, Lׅ/jp1;->Х()Z

    .line 124
    .line 125
    .line 126
    invoke-virtual {v3, v2}, Lׅ/fu1;->e(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    if-eqz v0, :cond_6

    .line 131
    .line 132
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-nez v1, :cond_5

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-static {v1, v10}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    new-instance v5, Lׅ/vl;

    .line 148
    .line 149
    invoke-virtual {v8}, Lׅ/mg1;->getSettings()Lׅ/mj1;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-direct {v5, v2, v0, v4}, Lׅ/vl;-><init>(Lׅ/ge;Ljava/lang/String;Z)V

    .line 154
    .line 155
    .line 156
    const v2, 0x7f0d046a

    .line 157
    .line 158
    .line 159
    const/4 v3, 0x0

    .line 160
    const/4 v4, 0x0

    .line 161
    move-object v0, v1

    .line 162
    move-object v1, p0

    .line 163
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :cond_6
    :goto_1
    return v11

    .line 167
    :cond_7
    new-instance v0, Ljava/lang/AssertionError;

    .line 168
    .line 169
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 170
    .line 171
    .line 172
    throw v0

    .line 173
    :cond_8
    :goto_2
    return v4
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

.method public final synthetic f(Lׅ/x61;Landroid/view/View;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auris/widget/base/FastLayout;->n:Landroid/view/WindowInsets;

    .line 2
    .line 3
    const/high16 v0, -0x80000000

    .line 4
    .line 5
    iput v0, p0, Lcom/auris/widget/base/FastLayout;->j:I

    .line 6
    .line 7
    invoke-super {p0, p1}, Lcom/auris/widget/base/FastLayout;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final onAttachedToWindow()V
    .locals 10

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->D:Lcom/auris/widget/list/PowerList;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const v1, 0x7f0d0585

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/auris/widget/list/PowerList;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    new-instance v2, Lׅ/e72;

    .line 24
    .line 25
    invoke-direct {v2}, Lׅ/e72;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v4, Lׅ/fu1;

    .line 29
    .line 30
    invoke-direct {v4, p0, v0, v2, v1}, Lׅ/fu1;-><init>(Lcom/auris/audioplayer/preference/SettingsSearchLayout;Landroid/content/Context;Lׅ/e72;Lcom/auris/widget/list/PowerList;)V

    .line 31
    .line 32
    .line 33
    iput-object v4, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->E:Lׅ/fu1;

    .line 34
    .line 35
    iput-object p0, v1, Lcom/auris/widget/list/PowerList;->P:Lׅ/lh0;

    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iget v7, v2, Landroid/util/DisplayMetrics;->density:F

    .line 46
    .line 47
    new-instance v3, Lׅ/gu1;

    .line 48
    .line 49
    iget v6, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->w:I

    .line 50
    .line 51
    iget v8, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->z:I

    .line 52
    .line 53
    move v9, v8

    .line 54
    move-object v5, p0

    .line 55
    invoke-direct/range {v3 .. v9}, Lׅ/gu1;-><init>(Lׅ/fu1;Lcom/auris/audioplayer/preference/SettingsSearchLayout;IFII)V

    .line 56
    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    iput v2, v3, Lׅ/h0;->с:I

    .line 60
    .line 61
    new-instance v6, Lׅ/m22;

    .line 62
    .line 63
    new-instance v7, Lׅ/sa0;

    .line 64
    .line 65
    new-instance v8, Lׅ/xp;

    .line 66
    .line 67
    invoke-direct {v8, v0}, Lׅ/xp;-><init>(Landroid/content/Context;)V

    .line 68
    .line 69
    .line 70
    invoke-direct {v7, v8, v2}, Lׅ/sa0;-><init>(Lׅ/xp;Z)V

    .line 71
    .line 72
    .line 73
    invoke-direct {v6, v7}, Lׅ/m22;-><init>(Lׅ/hc;)V

    .line 74
    .line 75
    .line 76
    iget-object v2, v1, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 77
    .line 78
    invoke-virtual {v2, v3, v4, v6}, Lׅ/x32;->Х(Lׅ/rj0;Lׅ/f71;Lׅ/c81;)V

    .line 79
    .line 80
    .line 81
    iput-object v1, v5, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->D:Lcom/auris/widget/list/PowerList;

    .line 82
    .line 83
    new-instance v2, Lׅ/we;

    .line 84
    .line 85
    const/4 v3, 0x3

    .line 86
    invoke-direct {v2, v3, v0}, Lׅ/we;-><init>(ILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4}, Lׅ/cd;->С()V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_0
    move-object v5, p0

    .line 97
    :goto_0
    const v0, 0x7f0d0216

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Lcom/auris/widget/base/EditText;

    .line 105
    .line 106
    iput-object v0, v5, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->G:Lcom/auris/widget/base/EditText;

    .line 107
    .line 108
    if-eqz v0, :cond_1

    .line 109
    .line 110
    invoke-virtual {v0, p0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 111
    .line 112
    .line 113
    :cond_1
    iget-object v0, v5, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->I:Lcom/auris/widget/MsgBus;

    .line 114
    .line 115
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 116
    .line 117
    .line 118
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 119
    .line 120
    const/16 v1, 0x17

    .line 121
    .line 122
    if-lt v0, v1, :cond_2

    .line 123
    .line 124
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getRootWindowInsets()Landroid/view/WindowInsets;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iput-object v0, v5, Lcom/auris/widget/base/FastLayout;->n:Landroid/view/WindowInsets;

    .line 129
    .line 130
    const/high16 v1, -0x80000000

    .line 131
    .line 132
    iput v1, v5, Lcom/auris/widget/base/FastLayout;->j:I

    .line 133
    .line 134
    invoke-virtual {p0, v0}, Landroid/view/View;->dispatchApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 135
    .line 136
    .line 137
    :cond_2
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d03c9

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_1

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->G:Lcom/auris/widget/base/EditText;

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/widget/TextView;->length()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    const/4 p2, 0x1

    .line 18
    :cond_0
    if-nez p2, :cond_2

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->E:Lׅ/fu1;

    .line 21
    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    invoke-virtual {p1}, Lׅ/cd;->С()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    const p1, 0x7f0d0049

    .line 29
    .line 30
    .line 31
    if-ne p2, p1, :cond_2

    .line 32
    .line 33
    instance-of p1, p5, Lׅ/mj1;

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->E:Lׅ/fu1;

    .line 38
    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1}, Lׅ/cd;->С()V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->I:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->D:Lcom/auris/widget/list/PowerList;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auris/widget/list/PowerList;->b()V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-super {p0}, Lcom/auris/widget/base/SceneFastLayout;->onDetachedFromWindow()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onItemClick(Lׅ/x61;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->E:Lׅ/fu1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_4

    .line 6
    .line 7
    :cond_0
    iget v2, p1, Lׅ/x61;->В:I

    .line 8
    .line 9
    iget-object v3, v0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v4, 0x1

    .line 13
    if-ltz v2, :cond_4

    .line 14
    .line 15
    iget v5, v0, Lׅ/f71;->x:I

    .line 16
    .line 17
    if-ge v2, v5, :cond_4

    .line 18
    .line 19
    if-eqz v3, :cond_4

    .line 20
    .line 21
    invoke-interface {v3}, Landroid/database/Cursor;->isClosed()Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-nez v5, :cond_4

    .line 26
    .line 27
    invoke-interface {v3, v2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_4

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 35
    .line 36
    .line 37
    move-result-wide v7

    .line 38
    const-wide/16 v9, -0x3

    .line 39
    .line 40
    cmp-long v2, v7, v9

    .line 41
    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    const/4 v2, 0x6

    .line 45
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const/4 v5, 0x5

    .line 50
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    const/4 v7, 0x7

    .line 55
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eq v3, v4, :cond_1

    .line 60
    .line 61
    const/16 v7, 0xb

    .line 62
    .line 63
    if-eq v3, v7, :cond_1

    .line 64
    .line 65
    const-string v3, "#"

    .line 66
    .line 67
    invoke-static {v3, v5}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    goto :goto_0

    .line 72
    :cond_1
    const-string v3, ""

    .line 73
    .line 74
    :goto_0
    new-instance v5, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    const-string v7, "settings/"

    .line 77
    .line 78
    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    :goto_1
    move-object v7, v2

    .line 96
    goto :goto_3

    .line 97
    :cond_2
    invoke-interface {v3}, Landroid/database/Cursor;->getColumnCount()I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    const/4 v5, 0x2

    .line 102
    if-le v2, v5, :cond_4

    .line 103
    .line 104
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    if-eqz v2, :cond_4

    .line 109
    .line 110
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    if-nez v3, :cond_3

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_3
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    goto :goto_1

    .line 122
    :cond_4
    :goto_2
    move-object v7, v6

    .line 123
    :goto_3
    if-eqz v7, :cond_9

    .line 124
    .line 125
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-static {v0, v7}, Lcom/auris/widget/app/В;->Х(Landroid/content/Context;Landroid/net/Uri;)Landroid/os/Bundle;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    if-eqz v5, :cond_c

    .line 134
    .line 135
    const-string v0, "no_backstack"

    .line 136
    .line 137
    invoke-virtual {v5, v0, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    const v2, 0x7f0d015c

    .line 145
    .line 146
    .line 147
    invoke-static {v0, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    const/4 v3, 0x0

    .line 152
    const/4 v4, 0x0

    .line 153
    const v2, 0x7f0d003e

    .line 154
    .line 155
    .line 156
    move-object v1, p0

    .line 157
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->E:Lׅ/fu1;

    .line 161
    .line 162
    if-eqz v0, :cond_5

    .line 163
    .line 164
    iget v2, p1, Lׅ/x61;->В:I

    .line 165
    .line 166
    invoke-virtual {v0, v2}, Lׅ/fu1;->e(I)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    :cond_5
    if-eqz v6, :cond_c

    .line 171
    .line 172
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-nez v0, :cond_6

    .line 177
    .line 178
    goto :goto_4

    .line 179
    :cond_6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    instance-of v2, v0, Landroid/app/Application;

    .line 184
    .line 185
    if-nez v2, :cond_7

    .line 186
    .line 187
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    :cond_7
    const-string v2, "RestLibrary"

    .line 192
    .line 193
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    check-cast v0, Lׅ/mg1;

    .line 198
    .line 199
    if-eqz v0, :cond_8

    .line 200
    .line 201
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    const v3, 0x7f0d0037

    .line 206
    .line 207
    .line 208
    invoke-static {v2, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    new-instance v5, Lׅ/i52;

    .line 213
    .line 214
    invoke-virtual {v0}, Lׅ/mg1;->getSettings()Lׅ/mj1;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-virtual {v7}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    invoke-direct {v5, v0, v6, v3}, Lׅ/i52;-><init>(Lׅ/ge;Ljava/lang/String;Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    move-object v0, v2

    .line 226
    const v2, 0x7f0d0469

    .line 227
    .line 228
    .line 229
    const/4 v3, 0x0

    .line 230
    const/4 v4, 0x0

    .line 231
    move-object v1, p0

    .line 232
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    return-void

    .line 236
    :cond_8
    new-instance v0, Ljava/lang/AssertionError;

    .line 237
    .line 238
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 239
    .line 240
    .line 241
    throw v0

    .line 242
    :cond_9
    iget v2, p1, Lׅ/x61;->В:I

    .line 243
    .line 244
    invoke-virtual {v0, v2}, Lׅ/fu1;->e(I)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    if-eqz v0, :cond_c

    .line 249
    .line 250
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    if-nez v2, :cond_a

    .line 255
    .line 256
    goto :goto_4

    .line 257
    :cond_a
    iget-object v2, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->G:Lcom/auris/widget/base/EditText;

    .line 258
    .line 259
    if-eqz v2, :cond_b

    .line 260
    .line 261
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 262
    .line 263
    .line 264
    :cond_b
    iget-object v0, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->G:Lcom/auris/widget/base/EditText;

    .line 265
    .line 266
    if-eqz v0, :cond_c

    .line 267
    .line 268
    invoke-virtual {v0}, Landroid/widget/EditText;->selectAll()V

    .line 269
    .line 270
    .line 271
    :cond_c
    :goto_4
    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 p3, 0x1

    .line 10
    sub-int/2addr p2, p3

    .line 11
    const/4 p4, 0x0

    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-gt v0, p2, :cond_5

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    move v2, v0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    move v2, p2

    .line 21
    :goto_1
    invoke-interface {p1, v2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/16 v3, 0x20

    .line 26
    .line 27
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-gtz v2, :cond_1

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    goto :goto_2

    .line 35
    :cond_1
    const/4 v2, 0x0

    .line 36
    :goto_2
    if-nez v1, :cond_3

    .line 37
    .line 38
    if-nez v2, :cond_2

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    if-nez v2, :cond_4

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_4
    add-int/lit8 p2, p2, -0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_5
    :goto_3
    add-int/2addr p2, p3

    .line 52
    invoke-interface {p1, v0, p2}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget-object p2, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->F:Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    if-nez p2, :cond_6

    .line 67
    .line 68
    iput-object p1, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->F:Ljava/lang/String;

    .line 69
    .line 70
    iget-object p1, p0, Lcom/auris/audioplayer/preference/SettingsSearchLayout;->E:Lׅ/fu1;

    .line 71
    .line 72
    if-eqz p1, :cond_6

    .line 73
    .line 74
    invoke-virtual {p1}, Lׅ/cd;->С()V

    .line 75
    .line 76
    .line 77
    :cond_6
    return-void
.end method
