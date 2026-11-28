.class public LM6/Q1$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter$OnClickOptionListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/Q1;->initRecyclerView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/Q1;


# direct methods
.method public constructor <init>(LM6/Q1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/Q1$c;->a:LM6/Q1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;I)V
    .locals 2

    .line 1
    iget-object p1, p0, LM6/Q1$c;->a:LM6/Q1;

    .line 2
    .line 3
    iget-object p1, p1, LM6/Q1;->c:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->checkItemPositionIsLocal(I)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, LM6/Q1$c;->a:LM6/Q1;

    .line 16
    .line 17
    invoke-static {p1, p2}, LM6/Q1;->C1(LM6/Q1;I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, LM6/Q1$c;->a:LM6/Q1;

    .line 22
    .line 23
    iget-object p1, p1, LM6/Q1;->c:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1, p2}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToItemPosition(I)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iget-object p2, p0, LM6/Q1$c;->a:LM6/Q1;

    .line 34
    .line 35
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    iget-object v0, p0, LM6/Q1$c;->a:LM6/Q1;

    .line 40
    .line 41
    invoke-static {v0}, LM6/Q1;->E1(LM6/Q1;)Lorg/json/JSONObject;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/4 v1, 0x2

    .line 46
    invoke-static {p2, v1, v0, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showOptionMenu(Landroid/content/Context;ILorg/json/JSONObject;I)V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-void
.end method
