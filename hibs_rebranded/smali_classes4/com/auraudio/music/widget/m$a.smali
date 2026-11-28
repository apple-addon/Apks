.class public Lcom/auraudio/music/widget/m$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/widget/m;->W()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/auraudio/music/widget/m;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/m;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/m$a;->b:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/widget/m$a;->a:Z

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
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m$a;->b:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/widget/m;->k(Lcom/auraudio/music/widget/m;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x1020002

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/view/ViewGroup;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroid/view/ViewGroup;

    .line 22
    .line 23
    const v1, 0x7f0a036c

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-nez v1, :cond_0

    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/widget/m$a;->b:Lcom/auraudio/music/widget/m;

    .line 33
    .line 34
    new-instance v2, Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/auraudio/music/widget/m$a;->b:Lcom/auraudio/music/widget/m;

    .line 37
    .line 38
    invoke-static {v3}, Lcom/auraudio/music/widget/m;->k(Lcom/auraudio/music/widget/m;)Landroid/app/Activity;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-direct {v2, v3}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;-><init>(Landroid/content/Context;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v1, v2}, Lcom/auraudio/music/widget/m;->n(Lcom/auraudio/music/widget/m;Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/auraudio/music/widget/m$a;->b:Lcom/auraudio/music/widget/m;

    .line 49
    .line 50
    invoke-static {v1}, Lcom/auraudio/music/widget/m;->l(Lcom/auraudio/music/widget/m;)Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/widget/m$a;->b:Lcom/auraudio/music/widget/m;

    .line 58
    .line 59
    invoke-static {v0}, Lcom/auraudio/music/widget/m;->l(Lcom/auraudio/music/widget/m;)Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->o()V

    .line 64
    .line 65
    .line 66
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/widget/m$a;->a:Z

    .line 67
    .line 68
    if-eqz v0, :cond_1

    .line 69
    .line 70
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/widget/m$a;->b:Lcom/auraudio/music/widget/m;

    .line 71
    .line 72
    invoke-static {v0}, Lcom/auraudio/music/widget/m;->x(Lcom/auraudio/music/widget/m;)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-eqz v0, :cond_1

    .line 81
    .line 82
    iget-object v0, p0, Lcom/auraudio/music/widget/m$a;->b:Lcom/auraudio/music/widget/m;

    .line 83
    .line 84
    invoke-static {v0}, Lcom/auraudio/music/widget/m;->x(Lcom/auraudio/music/widget/m;)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    instance-of v0, v0, Landroid/view/ViewGroup;

    .line 93
    .line 94
    if-eqz v0, :cond_1

    .line 95
    .line 96
    iget-object v0, p0, Lcom/auraudio/music/widget/m$a;->b:Lcom/auraudio/music/widget/m;

    .line 97
    .line 98
    invoke-static {v0}, Lcom/auraudio/music/widget/m;->x(Lcom/auraudio/music/widget/m;)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Landroid/view/ViewGroup;

    .line 107
    .line 108
    iget-object v1, p0, Lcom/auraudio/music/widget/m$a;->b:Lcom/auraudio/music/widget/m;

    .line 109
    .line 110
    invoke-static {v1}, Lcom/auraudio/music/widget/m;->A(Lcom/auraudio/music/widget/m;)Landroid/content/Context;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    const v2, 0x7f0603c6

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :catchall_0
    move-exception v0

    .line 130
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 131
    .line 132
    .line 133
    :cond_1
    :goto_0
    return-void
.end method
