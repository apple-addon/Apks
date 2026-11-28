.class Lcom/apple/android/music/library/model/LibraryQueryHelper$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/model/LibraryQueryHelper;->checkAndRemoveEmptySections(ZLjava/util/List;Ljava/util/List;)Lzh/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/g<",
        "Ljava/util/List<",
        "Ljava/lang/Boolean;",
        ">;",
        "Ljava/util/List<",
        "Lcom/apple/android/music/library/model/LibrarySections;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/model/LibraryQueryHelper;

.field final synthetic val$mainList:Ljava/util/List;

.field final synthetic val$sectionsToRemoveIfEmpty:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/model/LibraryQueryHelper;Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper$2;->this$0:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper$2;->val$mainList:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper$2;->val$sectionsToRemoveIfEmpty:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper$2;->apply(Ljava/util/List;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public apply(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    .line 3
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    iget-object v1, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper$2;->val$mainList:Ljava/util/List;

    iget-object v2, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper$2;->val$sectionsToRemoveIfEmpty:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 5
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper$2;->val$mainList:Ljava/util/List;

    return-object p0
.end method
