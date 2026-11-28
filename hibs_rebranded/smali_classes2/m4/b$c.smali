.class public Lm4/b$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Lm4/b;


# direct methods
.method public constructor <init>(Lm4/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm4/b$c;->b:Lm4/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lm4/b$c;->a:Z

    return-void
.end method

.method public synthetic constructor <init>(Lm4/b;Lm4/b$a;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lm4/b$c;-><init>(Lm4/b;)V

    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lm4/b$c;->a:Z

    .line 2
    .line 3
    return-void
.end method

.method public run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lm4/b$c;->b:Lm4/b;

    .line 2
    .line 3
    invoke-static {v0}, Lm4/b;->a(Lm4/b;)Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lm4/b$c;->b:Lm4/b;

    .line 8
    .line 9
    invoke-static {v2}, Lm4/b;->b(Lm4/b;)F

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    iget-object v3, p0, Lm4/b$c;->b:Lm4/b;

    .line 14
    .line 15
    invoke-static {v3}, Lm4/b;->c(Lm4/b;)F

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-static {v0, v1, v2, v3}, Lm4/b;->d(Lm4/b;Landroid/view/View;FF)[F

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lm4/b$c;->b:Lm4/b;

    .line 24
    .line 25
    invoke-static {v1}, Lm4/b;->e(Lm4/b;)Landroidx/recyclerview/widget/RecyclerView;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iget-object v3, p0, Lm4/b$c;->b:Lm4/b;

    .line 30
    .line 31
    invoke-static {v3}, Lm4/b;->b(Lm4/b;)F

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    iget-object v4, p0, Lm4/b$c;->b:Lm4/b;

    .line 36
    .line 37
    invoke-static {v4}, Lm4/b;->c(Lm4/b;)F

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-static {v1, v2, v3, v4}, Lm4/b;->d(Lm4/b;Landroid/view/View;FF)[F

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iget-object v2, p0, Lm4/b$c;->b:Lm4/b;

    .line 46
    .line 47
    invoke-static {v2}, Lm4/b;->a(Lm4/b;)Landroidx/recyclerview/widget/RecyclerView;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    const/4 v4, 0x0

    .line 52
    aget v5, v0, v4

    .line 53
    .line 54
    float-to-int v5, v5

    .line 55
    const/4 v6, 0x1

    .line 56
    aget v0, v0, v6

    .line 57
    .line 58
    float-to-int v0, v0

    .line 59
    invoke-static {v2, v3, v5, v0}, Lm4/b;->f(Lm4/b;Landroidx/recyclerview/widget/RecyclerView;II)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    iget-object v2, p0, Lm4/b$c;->b:Lm4/b;

    .line 64
    .line 65
    invoke-static {v2}, Lm4/b;->e(Lm4/b;)Landroidx/recyclerview/widget/RecyclerView;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    aget v4, v1, v4

    .line 70
    .line 71
    float-to-int v4, v4

    .line 72
    aget v1, v1, v6

    .line 73
    .line 74
    float-to-int v1, v1

    .line 75
    invoke-static {v2, v3, v4, v1}, Lm4/b;->f(Lm4/b;Landroidx/recyclerview/widget/RecyclerView;II)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    iget-object v2, p0, Lm4/b$c;->b:Lm4/b;

    .line 80
    .line 81
    invoke-static {v2}, Lm4/b;->g(Lm4/b;)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-eqz v2, :cond_1

    .line 86
    .line 87
    if-nez v0, :cond_0

    .line 88
    .line 89
    if-eqz v1, :cond_1

    .line 90
    .line 91
    :cond_0
    iget-object v0, p0, Lm4/b$c;->b:Lm4/b;

    .line 92
    .line 93
    invoke-static {v0}, Lm4/b;->b(Lm4/b;)F

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    iget-object v2, p0, Lm4/b$c;->b:Lm4/b;

    .line 98
    .line 99
    invoke-static {v2}, Lm4/b;->c(Lm4/b;)F

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    iget-boolean v3, p0, Lm4/b$c;->a:Z

    .line 104
    .line 105
    invoke-static {v0, v1, v2, v3}, Lm4/b;->h(Lm4/b;FFZ)Z

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, Lm4/b$c;->b:Lm4/b;

    .line 109
    .line 110
    invoke-static {v0}, Lm4/b;->e(Lm4/b;)Landroidx/recyclerview/widget/RecyclerView;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    iget-object v1, p0, Lm4/b$c;->b:Lm4/b;

    .line 115
    .line 116
    invoke-static {v1}, Lm4/b;->i(Lm4/b;)Lm4/b$c;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 121
    .line 122
    .line 123
    iget-object v0, p0, Lm4/b$c;->b:Lm4/b;

    .line 124
    .line 125
    invoke-static {v0}, Lm4/b;->e(Lm4/b;)Landroidx/recyclerview/widget/RecyclerView;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-static {v0, p0}, Landroidx/core/view/B0;->v1(Landroid/view/View;Ljava/lang/Runnable;)V

    .line 130
    .line 131
    .line 132
    :cond_1
    return-void
.end method
