.class Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/MultiCardViewPager$OnPageChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->initViewPager()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onPageScrollStateChanged(I)V
    .locals 0

    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    cmpl-float p3, p2, p3

    .line 5
    .line 6
    if-nez p3, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 10
    .line 11
    invoke-static {p3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1600(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p3, v0}, Landroid/view/View;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1600(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    add-int/lit8 v1, p1, 0x1

    .line 30
    .line 31
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 40
    .line 41
    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1600(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    add-int/lit8 p1, p1, 0x2

    .line 46
    .line 47
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {v1, p1}, Landroid/view/View;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const/high16 v1, 0x3f800000    # 1.0f

    .line 56
    .line 57
    const v2, 0x3f4ccccd    # 0.8f

    .line 58
    .line 59
    .line 60
    if-eqz p3, :cond_2

    .line 61
    .line 62
    iget-object v3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 63
    .line 64
    invoke-static {v3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1700(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    cmpg-float v3, p2, v3

    .line 69
    .line 70
    if-gez v3, :cond_1

    .line 71
    .line 72
    iget-object v3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 73
    .line 74
    invoke-static {v3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1800(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    add-float/2addr v3, p2

    .line 79
    iget-object v4, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 80
    .line 81
    invoke-static {v4}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1900(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    mul-float v3, v3, v4

    .line 86
    .line 87
    sub-float v3, v1, v3

    .line 88
    .line 89
    iget-object v4, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 90
    .line 91
    invoke-static {v4, p3, v3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2000(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/view/View;F)V

    .line 92
    .line 93
    .line 94
    iget-object v4, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 95
    .line 96
    invoke-static {v4, p3, v3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/view/View;F)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 101
    .line 102
    invoke-static {v3, p3, v2}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2000(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/view/View;F)V

    .line 103
    .line 104
    .line 105
    iget-object v3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 106
    .line 107
    invoke-static {v3, p3, v2}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/view/View;F)V

    .line 108
    .line 109
    .line 110
    :cond_2
    :goto_0
    if-eqz v0, :cond_4

    .line 111
    .line 112
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 113
    .line 114
    invoke-static {p3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1700(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F

    .line 115
    .line 116
    .line 117
    move-result p3

    .line 118
    cmpg-float p3, p2, p3

    .line 119
    .line 120
    if-gez p3, :cond_3

    .line 121
    .line 122
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 123
    .line 124
    invoke-static {p3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1800(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F

    .line 125
    .line 126
    .line 127
    move-result p3

    .line 128
    add-float/2addr p3, p2

    .line 129
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 130
    .line 131
    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1900(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    mul-float p3, p3, v1

    .line 136
    .line 137
    add-float/2addr p3, v2

    .line 138
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 139
    .line 140
    invoke-static {v1, v0, p3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2000(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/view/View;F)V

    .line 141
    .line 142
    .line 143
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 144
    .line 145
    invoke-static {v1, v0, p3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/view/View;F)V

    .line 146
    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_3
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 150
    .line 151
    invoke-static {p3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1700(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F

    .line 152
    .line 153
    .line 154
    move-result p3

    .line 155
    sub-float p3, p2, p3

    .line 156
    .line 157
    iget-object v3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 158
    .line 159
    invoke-static {v3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1900(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    mul-float p3, p3, v3

    .line 164
    .line 165
    sub-float/2addr v1, p3

    .line 166
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 167
    .line 168
    invoke-static {p3, v0, v1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2000(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/view/View;F)V

    .line 169
    .line 170
    .line 171
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 172
    .line 173
    invoke-static {p3, v0, v1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/view/View;F)V

    .line 174
    .line 175
    .line 176
    :cond_4
    :goto_1
    if-eqz p1, :cond_6

    .line 177
    .line 178
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 179
    .line 180
    invoke-static {p3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1700(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F

    .line 181
    .line 182
    .line 183
    move-result p3

    .line 184
    cmpg-float p3, p2, p3

    .line 185
    .line 186
    if-gez p3, :cond_5

    .line 187
    .line 188
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 189
    .line 190
    invoke-static {p2, p1, v2}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2000(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/view/View;F)V

    .line 191
    .line 192
    .line 193
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 194
    .line 195
    invoke-static {p2, p1, v2}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/view/View;F)V

    .line 196
    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_5
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 200
    .line 201
    invoke-static {p3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1700(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F

    .line 202
    .line 203
    .line 204
    move-result p3

    .line 205
    sub-float/2addr p2, p3

    .line 206
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 207
    .line 208
    invoke-static {p3}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1900(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F

    .line 209
    .line 210
    .line 211
    move-result p3

    .line 212
    mul-float p2, p2, p3

    .line 213
    .line 214
    add-float/2addr p2, v2

    .line 215
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 216
    .line 217
    invoke-static {p3, p1, p2}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2000(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/view/View;F)V

    .line 218
    .line 219
    .line 220
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$8;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 221
    .line 222
    invoke-static {p3, p1, p2}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/view/View;F)V

    .line 223
    .line 224
    .line 225
    :cond_6
    :goto_2
    return-void
.end method

.method public onPageSelected(I)V
    .locals 0

    return-void
.end method
