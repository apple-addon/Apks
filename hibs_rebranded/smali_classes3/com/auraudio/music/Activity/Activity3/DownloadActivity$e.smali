.class public Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/DownloadActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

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
    .locals 0

    return-void
.end method

.method public onPageSelected(I)V
    .locals 6

    .line 1
    const/high16 v0, 0x41700000    # 15.0f

    .line 2
    .line 3
    const/high16 v1, 0x41500000    # 13.0f

    .line 4
    .line 5
    const v2, 0x7f0603d8

    .line 6
    .line 7
    .line 8
    const v3, 0x7f0603d7

    .line 9
    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    const/4 v4, 0x1

    .line 14
    if-eq p1, v4, :cond_0

    .line 15
    .line 16
    goto/16 :goto_0

    .line 17
    .line 18
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    iget-object v5, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 23
    .line 24
    invoke-static {v5}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->L3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/TextView;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v4, v5, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 36
    .line 37
    invoke-static {v4}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->N3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/TextView;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v3, v4, v2}, Lcom/auraudio/music/skinloader/a;->q0(Landroid/view/View;I)V

    .line 42
    .line 43
    .line 44
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 45
    .line 46
    invoke-static {v2}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->L3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/TextView;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 51
    .line 52
    .line 53
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 54
    .line 55
    invoke-static {v1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->N3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/TextView;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 63
    .line 64
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_2

    .line 69
    .line 70
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 71
    .line 72
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->P3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/FrameLayout;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    const/4 v1, 0x0

    .line 77
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    iget-object v5, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 86
    .line 87
    invoke-static {v5}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->L3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/TextView;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-virtual {v4, v5, v2}, Lcom/auraudio/music/skinloader/a;->q0(Landroid/view/View;I)V

    .line 92
    .line 93
    .line 94
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 99
    .line 100
    invoke-static {v4}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->N3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/TextView;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-virtual {v2, v4, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 105
    .line 106
    .line 107
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 108
    .line 109
    invoke-static {v2}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->L3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/TextView;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 117
    .line 118
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->N3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/TextView;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 126
    .line 127
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->O3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-nez v0, :cond_2

    .line 132
    .line 133
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 134
    .line 135
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->P3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/FrameLayout;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    const/16 v1, 0x8

    .line 140
    .line 141
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 142
    .line 143
    .line 144
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 145
    .line 146
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->Q3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;I)I

    .line 147
    .line 148
    .line 149
    return-void
.end method
