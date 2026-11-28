.class Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->initListener(Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$1;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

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

    return-void
.end method

.method public onScrollStateChanged(Landroid/widget/AbsListView;I)V
    .locals 3

    .line 1
    if-nez p2, :cond_3

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$1;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$000(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p2, :cond_2

    .line 11
    .line 12
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$1;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 13
    .line 14
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$100(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    const/4 v1, -0x1

    .line 19
    if-eq p2, v1, :cond_0

    .line 20
    .line 21
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$1;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 22
    .line 23
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$100(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$1;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 28
    .line 29
    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$200(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-ne p2, v1, :cond_2

    .line 34
    .line 35
    :cond_0
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$1;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 44
    .line 45
    invoke-static {v2}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$200(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    sub-int/2addr v1, v2

    .line 50
    if-ge p2, v1, :cond_1

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    mul-int/lit8 v1, v1, 0x2

    .line 61
    .line 62
    div-int/lit8 v1, v1, 0x3

    .line 63
    .line 64
    if-lt p2, v1, :cond_2

    .line 65
    .line 66
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$1;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 67
    .line 68
    invoke-static {p2, v0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$300(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Z)V

    .line 69
    .line 70
    .line 71
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$1;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 72
    .line 73
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$000(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-eqz p2, :cond_3

    .line 78
    .line 79
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    add-int/lit8 p1, p1, -0x2

    .line 88
    .line 89
    if-lt p2, p1, :cond_3

    .line 90
    .line 91
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$1;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 92
    .line 93
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$400(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Landroid/widget/ProgressBar;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 98
    .line 99
    .line 100
    :cond_3
    return-void
.end method
