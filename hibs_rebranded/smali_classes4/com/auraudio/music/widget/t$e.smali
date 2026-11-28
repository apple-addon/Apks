.class public Lcom/auraudio/music/widget/t$e;
.super Landroid/widget/PopupWindow;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/widget/t;->r()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/t;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/t;Landroid/view/View;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/t$e;->a:Lcom/auraudio/music/widget/t;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, Landroid/widget/PopupWindow;-><init>(Landroid/view/View;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public showAsDropDown(Landroid/view/View;II)V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-lt v0, v1, :cond_4

    .line 6
    .line 7
    new-instance v0, Landroid/graphics/Rect;

    .line 8
    .line 9
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/widget/t$e;->a:Lcom/auraudio/music/widget/t;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v1}, Lcom/auraudio/music/tools/NotchScreenUtils;->isShowNavBar(Landroid/content/Context;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget v1, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 36
    .line 37
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 38
    .line 39
    sub-int/2addr v1, v0

    .line 40
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    :goto_0
    add-int/2addr v1, v0

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/widget/t$e;->a:Lcom/auraudio/music/widget/t;

    .line 47
    .line 48
    invoke-static {v1}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-static {v1}, Lcom/auraudio/music/tools/NotchScreenUtils;->getRealHeight(Landroid/content/Context;)I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 57
    .line 58
    sub-int/2addr v1, v0

    .line 59
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    goto :goto_0

    .line 64
    :goto_1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isM300()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_1

    .line 69
    .line 70
    iget-object v0, p0, Lcom/auraudio/music/widget/t$e;->a:Lcom/auraudio/music/widget/t;

    .line 71
    .line 72
    invoke-static {v0}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    .line 85
    .line 86
    const/4 v2, 0x1

    .line 87
    if-ne v0, v2, :cond_1

    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/widget/t$e;->a:Lcom/auraudio/music/widget/t;

    .line 90
    .line 91
    invoke-static {v0}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const/high16 v2, 0x41900000    # 18.0f

    .line 96
    .line 97
    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/Util;->dip2px(Landroid/content/Context;F)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    add-int/2addr v1, v0

    .line 102
    iget-object v0, p0, Lcom/auraudio/music/widget/t$e;->a:Lcom/auraudio/music/widget/t;

    .line 103
    .line 104
    iget-object v0, v0, Lcom/auraudio/music/widget/t;->b:Landroid/view/View;

    .line 105
    .line 106
    const v2, 0x7f0a028f

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-eqz v0, :cond_1

    .line 114
    .line 115
    const/4 v2, 0x0

    .line 116
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 117
    .line 118
    .line 119
    goto :goto_2

    .line 120
    :catchall_0
    move-exception v0

    .line 121
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 122
    .line 123
    .line 124
    :cond_1
    :goto_2
    :try_start_1
    const-string v0, "OnePlus"

    .line 125
    .line 126
    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    const/16 v3, 0x1b

    .line 133
    .line 134
    if-eqz v0, :cond_2

    .line 135
    .line 136
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 137
    .line 138
    if-le v0, v3, :cond_2

    .line 139
    .line 140
    iget-object v0, p0, Lcom/auraudio/music/widget/t$e;->a:Lcom/auraudio/music/widget/t;

    .line 141
    .line 142
    invoke-static {v0}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-static {v0}, Lcom/auraudio/music/tools/NotchScreenUtils;->getStatusBarHeight(Landroid/content/Context;)I

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    sub-int/2addr v1, v0

    .line 151
    :cond_2
    const-string v0, "Xiaomi"

    .line 152
    .line 153
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_3

    .line 158
    .line 159
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 160
    .line 161
    if-le v0, v3, :cond_3

    .line 162
    .line 163
    iget-object v0, p0, Lcom/auraudio/music/widget/t$e;->a:Lcom/auraudio/music/widget/t;

    .line 164
    .line 165
    invoke-static {v0}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-static {v0}, Lcom/auraudio/music/tools/NotchScreenUtils;->getStatusBarHeight(Landroid/content/Context;)I

    .line 170
    .line 171
    .line 172
    move-result v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 173
    sub-int/2addr v1, v0

    .line 174
    :catch_0
    :cond_3
    invoke-virtual {p0, v1}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 175
    .line 176
    .line 177
    :cond_4
    invoke-super {p0, p1, p2, p3}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;II)V

    .line 178
    .line 179
    .line 180
    return-void
.end method
