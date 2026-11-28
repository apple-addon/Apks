.class public LP6/A$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/A$a;->onPreDraw()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/A$a;


# direct methods
.method public constructor <init>(LP6/A$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/A$a$a;->a:LP6/A$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, LP6/A$a$a;->a:LP6/A$a;

    .line 2
    .line 3
    iget-object v0, v0, LP6/A$a;->a:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LP6/A$a$a;->a:LP6/A$a;

    .line 10
    .line 11
    iget-object v1, v1, LP6/A$a;->b:LP6/A;

    .line 12
    .line 13
    invoke-static {v1}, LP6/A;->f(LP6/A;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, LP6/A$a$a;->a:LP6/A$a;

    .line 20
    .line 21
    iget-object v1, v1, LP6/A$a;->b:LP6/A;

    .line 22
    .line 23
    invoke-static {v1}, LP6/A;->g(LP6/A;)Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Landroid/app/Activity;

    .line 28
    .line 29
    invoke-virtual {v1, v2}, LP6/A;->t(Landroid/app/Activity;)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iget-object v2, p0, LP6/A$a$a;->a:LP6/A$a;

    .line 34
    .line 35
    iget-object v2, v2, LP6/A$a;->b:LP6/A;

    .line 36
    .line 37
    invoke-static {v2}, LP6/A;->g(LP6/A;)Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const/high16 v3, 0x42380000    # 46.0f

    .line 42
    .line 43
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    div-int/2addr v1, v2

    .line 48
    iget-object v2, p0, LP6/A$a$a;->a:LP6/A$a;

    .line 49
    .line 50
    iget-object v2, v2, LP6/A$a;->b:LP6/A;

    .line 51
    .line 52
    invoke-static {v2}, LP6/A;->h(LP6/A;)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-gt v1, v2, :cond_1

    .line 57
    .line 58
    iget-object v1, p0, LP6/A$a$a;->a:LP6/A$a;

    .line 59
    .line 60
    iget-object v1, v1, LP6/A$a;->b:LP6/A;

    .line 61
    .line 62
    invoke-static {v1}, LP6/A;->g(LP6/A;)Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Landroid/app/Activity;

    .line 67
    .line 68
    invoke-virtual {v1, v2}, LP6/A;->t(Landroid/app/Activity;)I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 73
    .line 74
    iget-object v1, p0, LP6/A$a$a;->a:LP6/A$a;

    .line 75
    .line 76
    iget-object v1, v1, LP6/A$a;->a:Landroid/view/View;

    .line 77
    .line 78
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_0
    iget-object v1, p0, LP6/A$a$a;->a:LP6/A$a;

    .line 83
    .line 84
    iget-object v1, v1, LP6/A$a;->b:LP6/A;

    .line 85
    .line 86
    invoke-static {v1}, LP6/A;->h(LP6/A;)I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    const/4 v2, 0x5

    .line 91
    if-le v1, v2, :cond_1

    .line 92
    .line 93
    iget-object v1, p0, LP6/A$a$a;->a:LP6/A$a;

    .line 94
    .line 95
    iget-object v1, v1, LP6/A$a;->b:LP6/A;

    .line 96
    .line 97
    invoke-static {v1}, LP6/A;->g(LP6/A;)Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    const/high16 v2, 0x436a0000    # 234.0f

    .line 102
    .line 103
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 108
    .line 109
    iget-object v1, p0, LP6/A$a$a;->a:LP6/A$a;

    .line 110
    .line 111
    iget-object v1, v1, LP6/A$a;->a:Landroid/view/View;

    .line 112
    .line 113
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 114
    .line 115
    .line 116
    :cond_1
    :goto_0
    iget-object v0, p0, LP6/A$a$a;->a:LP6/A$a;

    .line 117
    .line 118
    iget-object v1, v0, LP6/A$a;->b:LP6/A;

    .line 119
    .line 120
    iget-object v1, v1, LP6/A;->i:Landroid/view/View;

    .line 121
    .line 122
    if-eqz v1, :cond_2

    .line 123
    .line 124
    iget-object v0, v0, LP6/A$a;->a:Landroid/view/View;

    .line 125
    .line 126
    check-cast v0, Landroid/view/ViewGroup;

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 129
    .line 130
    .line 131
    :cond_2
    return-void
.end method
