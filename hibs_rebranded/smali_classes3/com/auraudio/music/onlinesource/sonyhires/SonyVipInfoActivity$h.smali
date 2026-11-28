.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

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
    goto :goto_0

    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 22
    .line 23
    invoke-static {v5}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Landroid/widget/TextView;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-virtual {v4, v5, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 35
    .line 36
    invoke-static {v4}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Landroid/widget/TextView;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v3, v4, v2}, Lcom/auraudio/music/skinloader/a;->q0(Landroid/view/View;I)V

    .line 41
    .line 42
    .line 43
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 44
    .line 45
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Landroid/widget/TextView;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 53
    .line 54
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Landroid/widget/TextView;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 67
    .line 68
    invoke-static {v5}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Landroid/widget/TextView;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    invoke-virtual {v4, v5, v2}, Lcom/auraudio/music/skinloader/a;->q0(Landroid/view/View;I)V

    .line 73
    .line 74
    .line 75
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 80
    .line 81
    invoke-static {v4}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Landroid/widget/TextView;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {v2, v4, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 86
    .line 87
    .line 88
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 89
    .line 90
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Landroid/widget/TextView;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 98
    .line 99
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Landroid/widget/TextView;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 104
    .line 105
    .line 106
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 107
    .line 108
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->G3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;I)I

    .line 109
    .line 110
    .line 111
    return-void
.end method
