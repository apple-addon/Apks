.class public LR6/a$a;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LR6/a;


# direct methods
.method public constructor <init>(LR6/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR6/a$a;->a:LR6/a;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 1

    .line 1
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string p2, "on fling remove called"

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LR6/a$a;->a:LR6/a;

    .line 9
    .line 10
    invoke-static {p1}, LR6/a;->e(LR6/a;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/4 p2, 0x0

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    iget-object p1, p0, LR6/a$a;->a:LR6/a;

    .line 18
    .line 19
    invoke-static {p1}, LR6/a;->f(LR6/a;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    iget-object p1, p0, LR6/a$a;->a:LR6/a;

    .line 26
    .line 27
    invoke-static {p1}, LR6/a;->h(LR6/a;)Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    div-int/lit8 p1, p1, 0x5

    .line 36
    .line 37
    iget-object p4, p0, LR6/a$a;->a:LR6/a;

    .line 38
    .line 39
    invoke-static {p4}, LR6/a;->i(LR6/a;)F

    .line 40
    .line 41
    .line 42
    move-result p4

    .line 43
    const/4 v0, 0x1

    .line 44
    cmpl-float p4, p3, p4

    .line 45
    .line 46
    if-lez p4, :cond_0

    .line 47
    .line 48
    iget-object p4, p0, LR6/a$a;->a:LR6/a;

    .line 49
    .line 50
    invoke-static {p4}, LR6/a;->j(LR6/a;)I

    .line 51
    .line 52
    .line 53
    move-result p4

    .line 54
    neg-int p1, p1

    .line 55
    if-le p4, p1, :cond_1

    .line 56
    .line 57
    iget-object p1, p0, LR6/a$a;->a:LR6/a;

    .line 58
    .line 59
    invoke-static {p1}, LR6/a;->h(LR6/a;)Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1, v0, p3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C0(ZF)Z

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    iget-object p4, p0, LR6/a$a;->a:LR6/a;

    .line 68
    .line 69
    invoke-static {p4}, LR6/a;->i(LR6/a;)F

    .line 70
    .line 71
    .line 72
    move-result p4

    .line 73
    neg-float p4, p4

    .line 74
    cmpg-float p4, p3, p4

    .line 75
    .line 76
    if-gez p4, :cond_1

    .line 77
    .line 78
    iget-object p4, p0, LR6/a$a;->a:LR6/a;

    .line 79
    .line 80
    invoke-static {p4}, LR6/a;->j(LR6/a;)I

    .line 81
    .line 82
    .line 83
    move-result p4

    .line 84
    if-ge p4, p1, :cond_1

    .line 85
    .line 86
    iget-object p1, p0, LR6/a$a;->a:LR6/a;

    .line 87
    .line 88
    invoke-static {p1}, LR6/a;->h(LR6/a;)Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p1, v0, p3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C0(ZF)Z

    .line 93
    .line 94
    .line 95
    :cond_1
    :goto_0
    iget-object p1, p0, LR6/a$a;->a:LR6/a;

    .line 96
    .line 97
    invoke-static {p1, p2}, LR6/a;->g(LR6/a;Z)Z

    .line 98
    .line 99
    .line 100
    :cond_2
    return p2
.end method
