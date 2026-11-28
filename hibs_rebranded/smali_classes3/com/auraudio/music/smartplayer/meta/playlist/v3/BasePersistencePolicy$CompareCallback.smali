.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CompareCallback;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CompareCallback"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback<",
        "Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CompareCallback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public areContentsTheSame(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;)Z
    .locals 2

    .line 2
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->name:Ljava/lang/String;

    iget-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;

    iget-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;

    if-ne v0, v1, :cond_0

    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->priority:I

    iget p2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->priority:I

    if-ne p1, p2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public bridge synthetic areContentsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;

    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CompareCallback;->areContentsTheSame(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;)Z

    move-result p1

    return p1
.end method

.method public areItemsTheSame(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;)Z
    .locals 0

    .line 1
    if-ne p1, p2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public bridge synthetic areItemsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 2
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;

    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CompareCallback;->areItemsTheSame(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;)Z

    move-result p1

    return p1
.end method

.method public compare(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;)I
    .locals 0

    .line 2
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->priority:I

    iget p2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->priority:I

    if-le p1, p2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    if-ge p1, p2, :cond_1

    const/4 p1, -0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;

    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CompareCallback;->compare(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;)I

    move-result p1

    return p1
.end method

.method public onChanged(II)V
    .locals 0

    return-void
.end method

.method public onInserted(II)V
    .locals 0

    return-void
.end method

.method public onMoved(II)V
    .locals 0

    return-void
.end method

.method public onRemoved(II)V
    .locals 0

    return-void
.end method
