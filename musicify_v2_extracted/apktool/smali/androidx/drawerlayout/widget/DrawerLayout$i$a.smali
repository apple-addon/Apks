.class public final Landroidx/drawerlayout/widget/DrawerLayout$i$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/drawerlayout/widget/DrawerLayout$i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/drawerlayout/widget/DrawerLayout$i;


# direct methods
.method public constructor <init>(Landroidx/drawerlayout/widget/DrawerLayout$i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/drawerlayout/widget/DrawerLayout$i$a;->a:Landroidx/drawerlayout/widget/DrawerLayout$i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 15

    .line 1
    iget-object p0, p0, Landroidx/drawerlayout/widget/DrawerLayout$i$a;->a:Landroidx/drawerlayout/widget/DrawerLayout$i;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/drawerlayout/widget/DrawerLayout$i;->b:LH2/d;

    .line 4
    .line 5
    iget v0, v0, LH2/d;->o:I

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    const/4 v2, 0x1

    .line 9
    iget v3, p0, Landroidx/drawerlayout/widget/DrawerLayout$i;->a:I

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    if-ne v3, v1, :cond_0

    .line 13
    .line 14
    move v5, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v5, v4

    .line 17
    :goto_0
    iget-object v6, p0, Landroidx/drawerlayout/widget/DrawerLayout$i;->d:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 18
    .line 19
    const/4 v7, 0x5

    .line 20
    if-eqz v5, :cond_2

    .line 21
    .line 22
    invoke-virtual {v6, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->e(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    if-eqz v8, :cond_1

    .line 27
    .line 28
    invoke-virtual {v8}, Landroid/view/View;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result v9

    .line 32
    neg-int v9, v9

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v9, v4

    .line 35
    :goto_1
    add-int/2addr v9, v0

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    invoke-virtual {v6, v7}, Landroidx/drawerlayout/widget/DrawerLayout;->e(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 42
    .line 43
    .line 44
    move-result v9

    .line 45
    sub-int/2addr v9, v0

    .line 46
    :goto_2
    if-eqz v8, :cond_8

    .line 47
    .line 48
    if-eqz v5, :cond_3

    .line 49
    .line 50
    invoke-virtual {v8}, Landroid/view/View;->getLeft()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-lt v0, v9, :cond_4

    .line 55
    .line 56
    :cond_3
    if-nez v5, :cond_8

    .line 57
    .line 58
    invoke-virtual {v8}, Landroid/view/View;->getLeft()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-le v0, v9, :cond_8

    .line 63
    .line 64
    :cond_4
    invoke-virtual {v6, v8}, Landroidx/drawerlayout/widget/DrawerLayout;->h(Landroid/view/View;)I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_8

    .line 69
    .line 70
    invoke-virtual {v8}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Landroidx/drawerlayout/widget/DrawerLayout$f;

    .line 75
    .line 76
    iget-object p0, p0, Landroidx/drawerlayout/widget/DrawerLayout$i;->b:LH2/d;

    .line 77
    .line 78
    invoke-virtual {v8}, Landroid/view/View;->getTop()I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    invoke-virtual {p0, v8, v9, v5}, LH2/d;->r(Landroid/view/View;II)Z

    .line 83
    .line 84
    .line 85
    iput-boolean v2, v0, Landroidx/drawerlayout/widget/DrawerLayout$f;->c:Z

    .line 86
    .line 87
    invoke-virtual {v6}, Landroid/view/View;->invalidate()V

    .line 88
    .line 89
    .line 90
    if-ne v3, v1, :cond_5

    .line 91
    .line 92
    move v1, v7

    .line 93
    :cond_5
    invoke-virtual {v6, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->e(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    if-eqz p0, :cond_6

    .line 98
    .line 99
    invoke-virtual {v6, p0, v2}, Landroidx/drawerlayout/widget/DrawerLayout;->c(Landroid/view/View;Z)V

    .line 100
    .line 101
    .line 102
    :cond_6
    iget-boolean p0, v6, Landroidx/drawerlayout/widget/DrawerLayout;->Q:Z

    .line 103
    .line 104
    if-nez p0, :cond_8

    .line 105
    .line 106
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 107
    .line 108
    .line 109
    move-result-wide v7

    .line 110
    const/4 v11, 0x3

    .line 111
    const/4 v12, 0x0

    .line 112
    const/4 v13, 0x0

    .line 113
    const/4 v14, 0x0

    .line 114
    move-wide v9, v7

    .line 115
    invoke-static/range {v7 .. v14}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {v6}, Landroid/view/ViewGroup;->getChildCount()I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    :goto_3
    if-ge v4, v0, :cond_7

    .line 124
    .line 125
    invoke-virtual {v6, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v1, p0}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 130
    .line 131
    .line 132
    add-int/lit8 v4, v4, 0x1

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_7
    invoke-virtual {p0}, Landroid/view/MotionEvent;->recycle()V

    .line 136
    .line 137
    .line 138
    iput-boolean v2, v6, Landroidx/drawerlayout/widget/DrawerLayout;->Q:Z

    .line 139
    .line 140
    :cond_8
    return-void
.end method
