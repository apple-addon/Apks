.class public final synthetic Lׅ/wq0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/widget/MediaRouteButton;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/widget/MediaRouteButton;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/wq0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/wq0;->A:Lcom/maxmpz/audioplayer/widget/MediaRouteButton;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/wq0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/wq0;->A:Lcom/maxmpz/audioplayer/widget/MediaRouteButton;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->C0:Lׅ/zq0;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-boolean v1, v0, Lׅ/zq0;->А:Z

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :try_start_0
    iget-object v1, v0, Lׅ/zq0;->A:Lcom/maxmpz/audioplayer/widget/MediaRouteButton;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iget v2, v0, Lׅ/zq0;->В:I

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    .line 32
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    goto :goto_0

    .line 34
    :catch_0
    const/4 v1, 0x0

    .line 35
    :goto_0
    iget-object v2, v0, Lׅ/zq0;->B:Landroid/os/Handler;

    .line 36
    .line 37
    new-instance v3, Lׅ/ka;

    .line 38
    .line 39
    const/16 v4, 0x13

    .line 40
    .line 41
    invoke-direct {v3, v0, v4, v1}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_1
    return-void

    .line 48
    :pswitch_0
    iget-object v0, p0, Lׅ/wq0;->A:Lcom/maxmpz/audioplayer/widget/MediaRouteButton;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->Z()V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :pswitch_1
    iget-object v0, p0, Lׅ/wq0;->A:Lcom/maxmpz/audioplayer/widget/MediaRouteButton;

    .line 55
    .line 56
    iget-boolean v1, v0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->I0:Z

    .line 57
    .line 58
    if-nez v1, :cond_5

    .line 59
    .line 60
    iget-boolean v1, v0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->L0:Z

    .line 61
    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_2
    :try_start_1
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-static {v1}, Lׅ/qj;->B(Landroid/content/Context;)Lׅ/qj;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1}, Lׅ/qj;->В()Lׅ/nr0;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-eqz v1, :cond_5

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->a0(Lׅ/nr0;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    .line 85
    .line 86
    goto :goto_2

    .line 87
    :catchall_0
    move-exception v1

    .line 88
    new-instance v2, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    const-string v3, "initCast FAIL "

    .line 91
    .line 92
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    const-string v3, "MediaRouteButton"

    .line 107
    .line 108
    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    instance-of v1, v1, Lcom/google/android/gms/dynamite/DynamiteModule$LoadingException;

    .line 116
    .line 117
    const/4 v2, 0x0

    .line 118
    if-eqz v1, :cond_3

    .line 119
    .line 120
    sget-object v1, Lׅ/q20;->L:Lׅ/pt1;

    .line 121
    .line 122
    invoke-virtual {v1, v2}, Lׅ/zf0;->у(I)V

    .line 123
    .line 124
    .line 125
    :cond_3
    iget-boolean v1, v0, Lcom/maxmpz/widget/base/FastTextView;->y:Z

    .line 126
    .line 127
    if-nez v1, :cond_4

    .line 128
    .line 129
    const v1, 0x7f0803b5

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 133
    .line 134
    .line 135
    :cond_4
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->setEnabled(Z)V

    .line 136
    .line 137
    .line 138
    const/4 v1, 0x1

    .line 139
    iput-boolean v1, v0, Lcom/maxmpz/audioplayer/widget/MediaRouteButton;->I0:Z

    .line 140
    .line 141
    :cond_5
    :goto_2
    return-void

    .line 142
    nop

    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
