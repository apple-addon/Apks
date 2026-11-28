.class public Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# instance fields
.field public a:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public b:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->a:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    return-object p0
.end method

.method private C3()V
    .locals 3

    .line 1
    const v0, 0x7f0a0475

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->a:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isLandScreenSwitch()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/16 v1, 0x8

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->a:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDefaultLandScreen()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/utils/Util;->getLanShowValue(Landroid/content/Context;Z)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-virtual {v0, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->a:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$a;

    .line 44
    .line 45
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->a:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    :goto_0
    const v0, 0x7f0a036d

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->b:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasFloatOutput()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_1

    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->b:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->B3()Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    invoke-virtual {v0, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 85
    .line 86
    .line 87
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->b:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 88
    .line 89
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$b;

    .line 94
    .line 95
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->b:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 103
    .line 104
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 105
    .line 106
    .line 107
    :goto_1
    const v0, 0x7f0a07d2

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 115
    .line 116
    new-instance v2, LB4/L4;

    .line 117
    .line 118
    invoke-direct {v2, p0}, LB4/L4;-><init>(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 122
    .line 123
    .line 124
    const v0, 0x7f0a094a

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    check-cast v0, Landroid/widget/TextView;

    .line 132
    .line 133
    const v2, 0x7f1306b3

    .line 134
    .line 135
    .line 136
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 141
    .line 142
    .line 143
    const v0, 0x7f0a03e9

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Landroid/widget/ImageButton;

    .line 151
    .line 152
    const v2, 0x7f1300fa

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 160
    .line 161
    .line 162
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$c;

    .line 163
    .line 164
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 168
    .line 169
    .line 170
    const v0, 0x7f0a00be

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 178
    .line 179
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 180
    .line 181
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isPlayAllTime()Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    if-eqz v0, :cond_2

    .line 186
    .line 187
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    const-string v1, "audio_focus_other"

    .line 192
    .line 193
    const/4 v2, 0x0

    .line 194
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 199
    .line 200
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    invoke-virtual {v1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 205
    .line 206
    .line 207
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 208
    .line 209
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$d;

    .line 214
    .line 215
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 219
    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 223
    .line 224
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 225
    .line 226
    .line 227
    :goto_2
    return-void
.end method

.method private synthetic D3(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->D3(Z)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->F3(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;ZLP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->E3(ZLP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->G3(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->H3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final B3()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const-string v3, "android_float_output"

    .line 11
    .line 12
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method public final synthetic E3(ZLP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p1, p0}, Lcom/auraudio/music/smartplayer/utils/Util;->setLanShow(ZLandroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, LP6/A;->dismiss()V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->restartApp()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic F3(LP6/A;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const-string v0, "audio_focus_other"

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p2, v0, v1, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final G3(Z)V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x60

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    const v2, 0x7f1306da

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Landroid/widget/TextView;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    new-instance v2, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->isOpenMobileRotation(Landroid/content/Context;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_0

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    const v3, 0x7f13014b

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    :cond_0
    const v3, 0x7f130351

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 66
    .line 67
    .line 68
    const/high16 v2, 0x41200000    # 10.0f

    .line 69
    .line 70
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    invoke-virtual {v1, v2, v2, v2, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 75
    .line 76
    .line 77
    const/high16 v2, 0x41700000    # 15.0f

    .line 78
    .line 79
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 80
    .line 81
    .line 82
    const v2, -0x777778

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 89
    .line 90
    .line 91
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 92
    .line 93
    const v2, 0x7f130062

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 97
    .line 98
    .line 99
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 100
    .line 101
    new-instance v2, LB4/K4;

    .line 102
    .line 103
    invoke-direct {v2, p0, p1, v0}, LB4/K4;-><init>(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;ZLP6/A;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 107
    .line 108
    .line 109
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 110
    .line 111
    const v2, 0x7f130208

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 115
    .line 116
    .line 117
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 118
    .line 119
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$f;

    .line 120
    .line 121
    invoke-direct {v2, p0, v0, p1}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$f;-><init>(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;LP6/A;Z)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 125
    .line 126
    .line 127
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$g;

    .line 128
    .line 129
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$g;-><init>(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;Z)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v1}, LP6/A;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0}, LP6/A;->show()V

    .line 136
    .line 137
    .line 138
    return-void
.end method

.method public final H3()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x60

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    const v2, 0x7f1306da

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Landroid/widget/TextView;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    new-instance v2, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const v3, 0x7f1302cf

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    const/high16 v2, 0x41200000    # 10.0f

    .line 51
    .line 52
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    invoke-virtual {v1, v2, v2, v2, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 57
    .line 58
    .line 59
    const/high16 v2, 0x41700000    # 15.0f

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 62
    .line 63
    .line 64
    const v2, -0x777778

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 71
    .line 72
    .line 73
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 74
    .line 75
    const v2, 0x7f130062

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 79
    .line 80
    .line 81
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 82
    .line 83
    new-instance v2, LB4/J4;

    .line 84
    .line 85
    invoke-direct {v2, p0, v0}, LB4/J4;-><init>(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;LP6/A;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 89
    .line 90
    .line 91
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 92
    .line 93
    const v2, 0x7f130208

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 97
    .line 98
    .line 99
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 100
    .line 101
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$e;

    .line 102
    .line 103
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$e;-><init>(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;LP6/A;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0}, LP6/A;->show()V

    .line 110
    .line 111
    .line 112
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d02cf

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->C3()V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f0a01ec

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
