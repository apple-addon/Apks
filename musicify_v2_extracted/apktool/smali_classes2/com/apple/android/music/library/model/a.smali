.class public final synthetic Lcom/apple/android/music/library/model/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/model/LibraryQueryHelper;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Z

.field public final synthetic d:Lcom/apple/android/music/library/model/LibraryState;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library/model/LibraryQueryHelper;Ljava/util/List;ZLcom/apple/android/music/library/model/LibraryState;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/model/a;->a:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library/model/a;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/library/model/a;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library/model/a;->d:Lcom/apple/android/music/library/model/LibraryState;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library/model/a;->a:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/library/model/a;->b:Ljava/util/List;

    .line 6
    .line 7
    iget-boolean v2, p0, Lcom/apple/android/music/library/model/a;->c:Z

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/library/model/a;->d:Lcom/apple/android/music/library/model/LibraryState;

    .line 10
    .line 11
    invoke-static {v0, v1, v2, p0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->c(Lcom/apple/android/music/library/model/LibraryQueryHelper;Ljava/util/List;ZLcom/apple/android/music/library/model/LibraryState;Ljava/util/List;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
