.class public Lcom/auraudio/music/Activity/AudioPlayActivity$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AudioPlayActivity;->W(Lcom/auraudio/music/smartplayer/meta/PlayMode;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/meta/PlayMode;

.field public final synthetic b:Lcom/auraudio/music/Activity/AudioPlayActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AudioPlayActivity;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->a:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/Activity/AudioPlayActivity$b;->a:[I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->a:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_3

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    if-eq v0, v1, :cond_0

    .line 22
    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->b4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageButton;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const v1, 0x7f0804b7

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->b4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageButton;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 44
    .line 45
    const v2, 0x7f130124

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 57
    .line 58
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->b4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageButton;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const v1, 0x7f0804b8

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 69
    .line 70
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->b4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageButton;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 75
    .line 76
    const v2, 0x7f130121

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 88
    .line 89
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->b4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageButton;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->getInstance()Lcom/auraudio/music/helpers/AdvanceLoadTool;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    iget-object v2, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 98
    .line 99
    invoke-virtual {v1, v2}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->getDrawablePlayModeRandom(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 107
    .line 108
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->b4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageButton;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 113
    .line 114
    const v2, 0x7f130123

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 126
    .line 127
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->b4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageButton;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    const v1, 0x7f0804b6

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 138
    .line 139
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->b4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Landroid/widget/ImageButton;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$g;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 144
    .line 145
    const v2, 0x7f13011e

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 153
    .line 154
    .line 155
    :goto_0
    return-void
.end method
