.class Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->initListeren()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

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
    .locals 1

    .line 1
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v0, "----------------onScrollStateChanged---------------"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$200(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Landroid/widget/GridView;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 21
    .line 22
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$200(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Landroid/widget/GridView;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p2}, Landroid/widget/AdapterView;->getCount()I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    add-int/lit8 p2, p2, -0x1

    .line 31
    .line 32
    if-ne p1, p2, :cond_0

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$300(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Lcom/auraudio/music/dingfang/ClassifyInfo;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object p1, p1, Lcom/auraudio/music/dingfang/ClassifyInfo;->total:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 47
    .line 48
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$400(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)I

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-le p1, p2, :cond_0

    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 55
    .line 56
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_0

    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->loadMore()V

    .line 65
    .line 66
    .line 67
    :cond_0
    return-void
.end method
