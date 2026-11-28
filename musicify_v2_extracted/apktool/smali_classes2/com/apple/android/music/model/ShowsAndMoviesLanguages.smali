.class public Lcom/apple/android/music/model/ShowsAndMoviesLanguages;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field private additional:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "additional"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Language;",
            ">;"
        }
    .end annotation
.end field

.field private primary:Lcom/apple/android/music/model/Language;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "primary"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/model/ShowsAndMoviesLanguages;->additional:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getAdditional()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Language;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ShowsAndMoviesLanguages;->additional:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPrimary()Lcom/apple/android/music/model/Language;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ShowsAndMoviesLanguages;->primary:Lcom/apple/android/music/model/Language;

    .line 2
    .line 3
    return-object p0
.end method

.method public setLanguageFromShows(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Language;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_3

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/apple/android/music/model/Language;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/apple/android/music/model/Language;->isPrimary()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    iput-object v1, p0, Lcom/apple/android/music/model/ShowsAndMoviesLanguages;->primary:Lcom/apple/android/music/model/Language;

    .line 32
    .line 33
    invoke-interface {p1, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/model/ShowsAndMoviesLanguages;->primary:Lcom/apple/android/music/model/Language;

    .line 37
    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Lcom/apple/android/music/model/Language;

    .line 46
    .line 47
    iput-object v0, p0, Lcom/apple/android/music/model/ShowsAndMoviesLanguages;->primary:Lcom/apple/android/music/model/Language;

    .line 48
    .line 49
    :cond_2
    iput-object p1, p0, Lcom/apple/android/music/model/ShowsAndMoviesLanguages;->additional:Ljava/util/List;

    .line 50
    .line 51
    :cond_3
    return-void
.end method
