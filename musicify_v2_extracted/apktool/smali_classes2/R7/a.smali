.class public final LR7/a;
.super Lcom/apple/android/music/common/g;
.source "MusicApp"

# interfaces
.implements LR7/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lcom/apple/android/music/common/w0;",
        ">",
        "Lcom/apple/android/music/common/g;",
        "LR7/f;"
    }
.end annotation


# instance fields
.field public final d:Lcom/apple/android/music/common/w0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public e:Lcom/apple/android/music/common/w0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/w0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR7/a;->d:Lcom/apple/android/music/common/w0;

    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    filled-new-array {p1}, [Lcom/apple/android/music/common/w0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final addObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LR7/a;->e:Lcom/apple/android/music/common/w0;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const-string p0, ""

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-interface {p0}, LR7/f;->b()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final getViewCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LR7/a;->e:Lcom/apple/android/music/common/w0;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-interface {p0}, LR7/f;->getViewCount()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final j()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LR7/a;->e:Lcom/apple/android/music/common/w0;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const-string p0, ""

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-interface {p0}, LR7/f;->j()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final r(LR7/f;)V
    .locals 2

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lcom/apple/android/music/common/w0;

    .line 3
    .line 4
    iput-object v0, p0, LR7/a;->e:Lcom/apple/android/music/common/w0;

    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/common/w0;

    .line 9
    .line 10
    iget-object v1, p0, LR7/a;->d:Lcom/apple/android/music/common/w0;

    .line 11
    .line 12
    filled-new-array {p1, v1}, [Lcom/apple/android/music/common/w0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 24
    .line 25
    return-void
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final removeObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method
