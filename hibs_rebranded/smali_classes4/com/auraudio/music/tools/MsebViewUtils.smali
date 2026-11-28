.class public Lcom/auraudio/music/tools/MsebViewUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "MsebViewUtils"

.field private static volatile utils:Lcom/auraudio/music/tools/MsebViewUtils;


# instance fields
.field private currentDownEvent:Landroid/view/MotionEvent;

.field private mLisenter:Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;

.field private preUpEvent:Landroid/view/MotionEvent;

.field private x1:F

.field private x2:F

.field private y1:F

.field private y2:F


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/MsebViewUtils;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/MsebViewUtils;->utils:Lcom/auraudio/music/tools/MsebViewUtils;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/tools/MsebViewUtils;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/tools/MsebViewUtils;->utils:Lcom/auraudio/music/tools/MsebViewUtils;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/tools/MsebViewUtils;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/tools/MsebViewUtils;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/tools/MsebViewUtils;->utils:Lcom/auraudio/music/tools/MsebViewUtils;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/tools/MsebViewUtils;->utils:Lcom/auraudio/music/tools/MsebViewUtils;

    .line 27
    .line 28
    return-object v0
.end method

.method private isClick(Z)Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/MsebViewUtils;->x1:F

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/tools/MsebViewUtils;->x2:F

    .line 4
    .line 5
    sub-float/2addr v0, v1

    .line 6
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/high16 v1, 0x42480000    # 50.0f

    .line 11
    .line 12
    cmpg-float v0, v0, v1

    .line 13
    .line 14
    if-gez v0, :cond_0

    .line 15
    .line 16
    iget v0, p0, Lcom/auraudio/music/tools/MsebViewUtils;->y1:F

    .line 17
    .line 18
    iget v2, p0, Lcom/auraudio/music/tools/MsebViewUtils;->y2:F

    .line 19
    .line 20
    sub-float/2addr v0, v2

    .line 21
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    cmpg-float v0, v0, v1

    .line 26
    .line 27
    if-gez v0, :cond_0

    .line 28
    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    :goto_0
    return p1
.end method

.method private isDoubleClick(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getEventTime()J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v3, "isDoubleClick: currentDownEventTime-preUpEventTime: "

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    sub-long/2addr p1, v0

    .line 20
    invoke-virtual {v2, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "MsebViewUtils"

    .line 28
    .line 29
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    const-wide/16 v0, 0x12c

    .line 33
    .line 34
    cmp-long v2, p1, v0

    .line 35
    .line 36
    if-ltz v2, :cond_1

    .line 37
    .line 38
    sget-object p1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 39
    .line 40
    const-string p2, "R5"

    .line 41
    .line 42
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 p1, 0x0

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 52
    :goto_1
    return p1
.end method

.method private notifyCenterClick(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/MsebViewUtils;->mLisenter:Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;->onCenterClick(II)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private notifyLightClick(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/MsebViewUtils;->mLisenter:Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;->onLightClick(II)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private notifyRightClick(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/MsebViewUtils;->mLisenter:Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;->onRightClick(II)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method


# virtual methods
.method public onTouchEventPase(Landroid/view/View;Landroid/view/MotionEvent;ZLjava/util/List;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Landroid/view/MotionEvent;",
            "Z",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/auraudio/music/tools/MsebViewUtils;->x1:F

    .line 16
    .line 17
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput p1, p0, Lcom/auraudio/music/tools/MsebViewUtils;->y1:F

    .line 22
    .line 23
    invoke-static {p2}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lcom/auraudio/music/tools/MsebViewUtils;->currentDownEvent:Landroid/view/MotionEvent;

    .line 28
    .line 29
    goto/16 :goto_1

    .line 30
    .line 31
    :cond_0
    const/4 v2, 0x1

    .line 32
    if-ne v0, v2, :cond_4

    .line 33
    .line 34
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iput v0, p0, Lcom/auraudio/music/tools/MsebViewUtils;->x2:F

    .line 39
    .line 40
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iput v0, p0, Lcom/auraudio/music/tools/MsebViewUtils;->y2:F

    .line 45
    .line 46
    invoke-direct {p0, p3}, Lcom/auraudio/music/tools/MsebViewUtils;->isClick(Z)Z

    .line 47
    .line 48
    .line 49
    move-result p3

    .line 50
    if-eqz p3, :cond_4

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Ljava/lang/Integer;

    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    add-int/lit8 p1, p1, -0xa

    .line 63
    .line 64
    invoke-interface {p4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    check-cast p3, Ljava/lang/Integer;

    .line 69
    .line 70
    new-instance p4, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    const-string v0, "onTouch:position:  "

    .line 76
    .line 77
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v0, ",progress:"

    .line 84
    .line 85
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p4

    .line 95
    const-string v0, "MsebViewUtils"

    .line 96
    .line 97
    invoke-static {v0, p4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    iget p4, p0, Lcom/auraudio/music/tools/MsebViewUtils;->x1:F

    .line 101
    .line 102
    div-int/lit8 v1, v1, 0x3

    .line 103
    .line 104
    int-to-float v3, v1

    .line 105
    cmpg-float v4, p4, v3

    .line 106
    .line 107
    if-gez v4, :cond_1

    .line 108
    .line 109
    const-string p4, "onTouch: light"

    .line 110
    .line 111
    invoke-static {v0, p4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 115
    .line 116
    .line 117
    move-result p3

    .line 118
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/tools/MsebViewUtils;->notifyLightClick(II)V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_1
    cmpl-float v3, p4, v3

    .line 123
    .line 124
    if-ltz v3, :cond_2

    .line 125
    .line 126
    mul-int/lit8 v3, v1, 0x2

    .line 127
    .line 128
    int-to-float v3, v3

    .line 129
    cmpg-float v3, p4, v3

    .line 130
    .line 131
    if-gez v3, :cond_2

    .line 132
    .line 133
    iget-object p4, p0, Lcom/auraudio/music/tools/MsebViewUtils;->currentDownEvent:Landroid/view/MotionEvent;

    .line 134
    .line 135
    if-eqz p4, :cond_3

    .line 136
    .line 137
    iget-object v1, p0, Lcom/auraudio/music/tools/MsebViewUtils;->preUpEvent:Landroid/view/MotionEvent;

    .line 138
    .line 139
    if-eqz v1, :cond_3

    .line 140
    .line 141
    invoke-direct {p0, v1, p4}, Lcom/auraudio/music/tools/MsebViewUtils;->isDoubleClick(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)Z

    .line 142
    .line 143
    .line 144
    move-result p4

    .line 145
    if-eqz p4, :cond_3

    .line 146
    .line 147
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 148
    .line 149
    .line 150
    move-result p3

    .line 151
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/tools/MsebViewUtils;->notifyCenterClick(II)V

    .line 152
    .line 153
    .line 154
    const-string p1, "onTouch: center double"

    .line 155
    .line 156
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 157
    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_2
    mul-int/lit8 v1, v1, 0x2

    .line 161
    .line 162
    int-to-float v1, v1

    .line 163
    cmpl-float p4, p4, v1

    .line 164
    .line 165
    if-ltz p4, :cond_3

    .line 166
    .line 167
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 168
    .line 169
    .line 170
    move-result p3

    .line 171
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/tools/MsebViewUtils;->notifyRightClick(II)V

    .line 172
    .line 173
    .line 174
    const-string p1, "onTouch: right"

    .line 175
    .line 176
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 177
    .line 178
    .line 179
    :cond_3
    :goto_0
    invoke-static {p2}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    iput-object p1, p0, Lcom/auraudio/music/tools/MsebViewUtils;->preUpEvent:Landroid/view/MotionEvent;

    .line 184
    .line 185
    return v2

    .line 186
    :cond_4
    :goto_1
    const/4 p1, 0x0

    .line 187
    return p1
.end method

.method public removeMsebViewUtilsLisenter()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/MsebViewUtils;->mLisenter:Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/auraudio/music/tools/MsebViewUtils;->mLisenter:Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;

    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setOnMsebViewUtilsLisenter(Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;)Lcom/auraudio/music/tools/MsebViewUtils;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/MsebViewUtils;->mLisenter:Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;

    .line 2
    .line 3
    return-object p0
.end method
