.class public Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/view/FloatingPlayBarView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/view/FloatingPlayBarView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->i(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    const-string v1, ","

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    array-length v1, v0

    .line 20
    const/4 v2, 0x4

    .line 21
    if-ne v1, v2, :cond_2

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    aget-object v2, v0, v1

    .line 25
    .line 26
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/4 v3, 0x1

    .line 31
    aget-object v4, v0, v3

    .line 32
    .line 33
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    iget-object v5, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 38
    .line 39
    invoke-static {v5}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->j(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-ne v5, v2, :cond_0

    .line 48
    .line 49
    iget-object v2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 50
    .line 51
    invoke-static {v2}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->j(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eq v2, v4, :cond_2

    .line 60
    .line 61
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 62
    .line 63
    aget-object v1, v0, v1

    .line 64
    .line 65
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    aget-object v3, v0, v3

    .line 70
    .line 71
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    const/4 v4, 0x2

    .line 76
    aget-object v4, v0, v4

    .line 77
    .line 78
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    const/4 v5, 0x3

    .line 83
    aget-object v0, v0, v5

    .line 84
    .line 85
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    invoke-static {v2, v1, v3, v4, v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->k(Lcom/auraudio/music/ui/view/FloatingPlayBarView;IIII)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 94
    .line 95
    invoke-static {v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->l(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 99
    .line 100
    invoke-static {v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->c(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    :goto_0
    return-void
.end method
