.class public Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->initView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$a;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$a;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const-string v2, "sliding_eq"

    .line 9
    .line 10
    invoke-virtual {p1, v2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    new-instance p1, LP6/A;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$a;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 19
    .line 20
    const v1, 0x7f140154

    .line 21
    .line 22
    .line 23
    const/16 v2, 0x63

    .line 24
    .line 25
    invoke-direct {p1, v0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 26
    .line 27
    .line 28
    const v0, 0x7f0d0207

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, LP6/A;->o(I)V

    .line 32
    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p1}, LP6/A;->show()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$a;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 50
    .line 51
    invoke-virtual {v1}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-interface {v1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v1}, Landroid/view/Display;->getHeight()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    int-to-double v3, v3

    .line 68
    const-wide v5, 0x3fd999999999999aL    # 0.4

    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    mul-double v3, v3, v5

    .line 74
    .line 75
    double-to-int v3, v3

    .line 76
    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 77
    .line 78
    invoke-virtual {v1}, Landroid/view/Display;->getWidth()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    int-to-double v3, v1

    .line 83
    const-wide v5, 0x3fe999999999999aL    # 0.8

    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    mul-double v3, v3, v5

    .line 89
    .line 90
    double-to-int v1, v3

    .line 91
    iput v1, v2, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 92
    .line 93
    invoke-virtual {p1, v2}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$a;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 97
    .line 98
    const v1, 0x7f0a02f3

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    check-cast v1, Landroid/widget/TextView;

    .line 106
    .line 107
    invoke-static {p1, v1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;Landroid/widget/TextView;)Landroid/widget/TextView;

    .line 108
    .line 109
    .line 110
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$a;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 111
    .line 112
    const v1, 0x7f0a02e0

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Landroid/widget/TextView;

    .line 120
    .line 121
    invoke-static {p1, v1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->A3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;Landroid/widget/TextView;)Landroid/widget/TextView;

    .line 122
    .line 123
    .line 124
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$a;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 125
    .line 126
    invoke-virtual {p1, v0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->initRadioView(Landroid/view/View;)V

    .line 127
    .line 128
    .line 129
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$a;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 130
    .line 131
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h4()V

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$a;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 136
    .line 137
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    const v1, 0x7f13026d

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    :goto_0
    return-void
.end method
