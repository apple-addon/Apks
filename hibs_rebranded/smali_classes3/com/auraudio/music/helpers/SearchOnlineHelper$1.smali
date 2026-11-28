.class Lcom/auraudio/music/helpers/SearchOnlineHelper$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/SearchOnlineHelper;->search(Ljava/lang/String;IIILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

.field final synthetic val$onSearchResult:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;

.field final synthetic val$type:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/SearchOnlineHelper;ILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;->val$type:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;->val$onSearchResult:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    if-nez p1, :cond_4

    .line 5
    .line 6
    :try_start_0
    iget v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;->val$type:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 12
    .line 13
    invoke-static {v1, p2}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->access$000(Lcom/auraudio/music/helpers/SearchOnlineHelper;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_1

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_3

    .line 19
    :catch_0
    move-exception v1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/16 v2, 0xa

    .line 22
    .line 23
    if-ne v1, v2, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 26
    .line 27
    invoke-static {v1, p2}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->access$100(Lcom/auraudio/music/helpers/SearchOnlineHelper;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/4 v2, 0x5

    .line 32
    if-ne v1, v2, :cond_2

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 35
    .line 36
    invoke-static {v1, p2}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->access$200(Lcom/auraudio/music/helpers/SearchOnlineHelper;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    const/4 v2, 0x2

    .line 41
    if-ne v1, v2, :cond_3

    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 44
    .line 45
    invoke-static {v1, p2}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->access$300(Lcom/auraudio/music/helpers/SearchOnlineHelper;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :goto_0
    :try_start_1
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;->val$onSearchResult:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;

    .line 53
    .line 54
    iget v2, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;->val$type:I

    .line 55
    .line 56
    invoke-interface {v1, p1, p2, v2}, Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;->onSearchResult(ILjava/lang/Object;I)V

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_4
    iget-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;->val$onSearchResult:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;

    .line 61
    .line 62
    iget v2, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$1;->val$type:I

    .line 63
    .line 64
    invoke-interface {v1, p1, p2, v2}, Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;->onSearchFailed(ILjava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    :goto_2
    monitor-exit v0

    .line 68
    return-void

    .line 69
    :goto_3
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    throw p1
.end method
