.class Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->sortAudiosByLetter(Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$1;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public compare(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$1;->this$0:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->compare(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    check-cast p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$1;->compare(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    move-result p1

    return p1
.end method
