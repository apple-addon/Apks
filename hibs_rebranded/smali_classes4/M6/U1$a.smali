.class public LM6/U1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/U1;->initUI(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/U1;


# direct methods
.method public constructor <init>(LM6/U1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/U1$a;->a:LM6/U1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScroll(Landroid/widget/AbsListView;III)V
    .locals 0

    .line 1
    return-void
.end method

.method public onScrollStateChanged(Landroid/widget/AbsListView;I)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    add-int/lit8 p1, p1, -0x5

    .line 12
    .line 13
    if-lt p2, p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, LM6/U1$a;->a:LM6/U1;

    .line 16
    .line 17
    invoke-static {p1}, LM6/U1;->z1(LM6/U1;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, LM6/U1$a;->a:LM6/U1;

    .line 24
    .line 25
    invoke-static {p1}, LM6/U1;->B1(LM6/U1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getPages()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iget-object p2, p0, LM6/U1$a;->a:LM6/U1;

    .line 34
    .line 35
    invoke-static {p2}, LM6/U1;->B1(LM6/U1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-le p1, p2, :cond_0

    .line 44
    .line 45
    iget-object p1, p0, LM6/U1$a;->a:LM6/U1;

    .line 46
    .line 47
    invoke-static {p1}, LM6/U1;->B1(LM6/U1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    add-int/lit8 p2, p2, 0x1

    .line 56
    .line 57
    invoke-static {p1, p2}, LM6/U1;->E1(LM6/U1;I)I

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, LM6/U1$a;->a:LM6/U1;

    .line 61
    .line 62
    const/4 p2, 0x0

    .line 63
    invoke-static {p1, p2}, LM6/U1;->F1(LM6/U1;Z)V

    .line 64
    .line 65
    .line 66
    :cond_0
    return-void
.end method
