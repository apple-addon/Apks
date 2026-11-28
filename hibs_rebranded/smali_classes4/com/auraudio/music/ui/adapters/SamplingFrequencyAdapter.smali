.class public Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;
    }
.end annotation


# instance fields
.field private context:Landroid/content/Context;

.field public defaultSampling:[Ljava/lang/String;

.field private mRateList:[I

.field private stringShareprefence:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->mRateList:[I

    .line 6
    .line 7
    const-string v5, "176400"

    .line 8
    .line 9
    const-string v6, "192000"

    .line 10
    .line 11
    const-string v1, "44100"

    .line 12
    .line 13
    const-string v2, "48000"

    .line 14
    .line 15
    const-string v3, "88200"

    .line 16
    .line 17
    const-string v4, "96000"

    .line 18
    .line 19
    filled-new-array/range {v1 .. v6}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->defaultSampling:[Ljava/lang/String;

    .line 24
    .line 25
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->context:Landroid/content/Context;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->defaultSampling:[Ljava/lang/String;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->defaultSampling:[Ljava/lang/String;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 8

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    check-cast p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;

    .line 11
    .line 12
    invoke-direct {p3}, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->context:Landroid/content/Context;

    .line 16
    .line 17
    const v0, 0x7f0d01c7

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-static {p2, v0, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const v0, 0x7f0a05d8

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroid/widget/TextView;

    .line 33
    .line 34
    iput-object v0, p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->nonsupport_sampling:Landroid/widget/TextView;

    .line 35
    .line 36
    const v0, 0x7f0a0758

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroid/widget/TextView;

    .line 44
    .line 45
    iput-object v0, p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->sampling_item_text:Landroid/widget/TextView;

    .line 46
    .line 47
    const v0, 0x7f0a016a

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Landroid/widget/CheckBox;

    .line 55
    .line 56
    iput-object v0, p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->check_sampling:Landroid/widget/CheckBox;

    .line 57
    .line 58
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    const v0, 0x7f0a074d

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 72
    .line 73
    iput-object v0, p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->Samping_Frequency_F:Landroid/widget/RelativeLayout;

    .line 74
    .line 75
    new-instance v0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$1;

    .line 76
    .line 77
    invoke-direct {v0, p0, p3}, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 81
    .line 82
    .line 83
    :cond_1
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :goto_0
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->sampling_item_text:Landroid/widget/TextView;

    .line 87
    .line 88
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->defaultSampling:[Ljava/lang/String;

    .line 89
    .line 90
    aget-object v1, v1, p1

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 93
    .line 94
    .line 95
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iget-object v1, p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->check_sampling:Landroid/widget/CheckBox;

    .line 100
    .line 101
    const v2, 0x7f0804c5

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 105
    .line 106
    .line 107
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iget-object v1, p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->sampling_item_text:Landroid/widget/TextView;

    .line 112
    .line 113
    const v2, 0x7f0603e2

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 117
    .line 118
    .line 119
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->nonsupport_sampling:Landroid/widget/TextView;

    .line 120
    .line 121
    const/4 v1, 0x0

    .line 122
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->mRateList:[I

    .line 126
    .line 127
    if-eqz v0, :cond_4

    .line 128
    .line 129
    array-length v3, v0

    .line 130
    const/4 v4, 0x0

    .line 131
    :goto_1
    if-ge v4, v3, :cond_5

    .line 132
    .line 133
    aget v5, v0, v4

    .line 134
    .line 135
    iget-object v6, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->defaultSampling:[Ljava/lang/String;

    .line 136
    .line 137
    aget-object v6, v6, p1

    .line 138
    .line 139
    new-instance v7, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v5, ""

    .line 148
    .line 149
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v6

    .line 160
    if-eqz v6, :cond_3

    .line 161
    .line 162
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    iget-object v3, p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->sampling_item_text:Landroid/widget/TextView;

    .line 167
    .line 168
    invoke-virtual {v0, v3, v2}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 169
    .line 170
    .line 171
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->nonsupport_sampling:Landroid/widget/TextView;

    .line 172
    .line 173
    const/16 v2, 0x8

    .line 174
    .line 175
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 176
    .line 177
    .line 178
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->stringShareprefence:Ljava/lang/String;

    .line 179
    .line 180
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    if-nez v0, :cond_5

    .line 185
    .line 186
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->defaultSampling:[Ljava/lang/String;

    .line 187
    .line 188
    aget-object p1, v0, p1

    .line 189
    .line 190
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->stringShareprefence:Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    if-eqz p1, :cond_2

    .line 197
    .line 198
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->check_sampling:Landroid/widget/CheckBox;

    .line 199
    .line 200
    const/4 p3, 0x1

    .line 201
    invoke-virtual {p1, p3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 202
    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_2
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->check_sampling:Landroid/widget/CheckBox;

    .line 206
    .line 207
    invoke-virtual {p1, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 208
    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_4
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->check_sampling:Landroid/widget/CheckBox;

    .line 215
    .line 216
    invoke-virtual {p1, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 217
    .line 218
    .line 219
    :cond_5
    :goto_2
    return-object p2
.end method

.method public setSelect(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->stringShareprefence:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setUseSampling([I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->mRateList:[I

    .line 2
    .line 3
    return-void
.end method
