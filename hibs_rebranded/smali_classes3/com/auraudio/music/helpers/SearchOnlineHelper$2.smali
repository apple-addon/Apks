.class Lcom/auraudio/music/helpers/SearchOnlineHelper$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/SearchOnlineHelper;->searchAlubm(JLcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

.field final synthetic val$onSearchResult:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/SearchOnlineHelper;Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$2;->this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$2;->val$onSearchResult:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$2;->val$onSearchResult:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;

    .line 5
    .line 6
    invoke-interface {v1, p1, p2, v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;->onSearchResult(ILjava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$2;->val$onSearchResult:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;

    .line 11
    .line 12
    invoke-interface {v1, p1, p2, v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;->onSearchFailed(ILjava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    :goto_0
    return-void
.end method
