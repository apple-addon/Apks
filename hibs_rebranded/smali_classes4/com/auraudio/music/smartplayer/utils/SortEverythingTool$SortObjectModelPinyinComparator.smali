.class Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModelPinyinComparator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SortObjectModelPinyinComparator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModelPinyinComparator;->this$0:Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private checkIsDefaultUnknownName(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->checkIsDefaultUnknownName(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method


# virtual methods
.method public compare(Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;)I
    .locals 2

    .line 2
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;->sortName:Ljava/lang/String;

    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModelPinyinComparator;->checkIsDefaultUnknownName(Ljava/lang/String;)Z

    move-result v0

    .line 3
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;->sortName:Ljava/lang/String;

    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModelPinyinComparator;->checkIsDefaultUnknownName(Ljava/lang/String;)Z

    move-result v1

    if-eqz v0, :cond_0

    if-eqz v1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    if-eqz v0, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    if-eqz v1, :cond_2

    const/4 p1, -0x1

    return p1

    .line 4
    :cond_2
    invoke-static {}, Lcom/hiby/music/sdk/util/PinyinUtil;->getInstance()Lcom/hiby/music/sdk/util/PinyinUtil;

    move-result-object v0

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;->sortName:Ljava/lang/String;

    iget-object p2, p2, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;->sortName:Ljava/lang/String;

    invoke-virtual {v0, p1, p2}, Lcom/hiby/music/sdk/util/PinyinUtil;->compare(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;

    check-cast p2, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModelPinyinComparator;->compare(Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;)I

    move-result p1

    return p1
.end method
