.class public Lcom/auraudio/music/smartplayer/utils/PinyinComparator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public compare(Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;)I
    .locals 1

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getInstance()Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    move-result-object v0

    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->getName()Ljava/lang/String;

    move-result-object p1

    .line 4
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->getName()Ljava/lang/String;

    move-result-object p2

    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->compare(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;

    check-cast p2, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/PinyinComparator;->compare(Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;)I

    move-result p1

    return p1
.end method
