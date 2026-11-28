.class public final synthetic LK9/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Ljava/util/LinkedHashMap;

.field public final synthetic e:Ljava/util/LinkedHashMap;

.field public final synthetic f:Ljava/util/ArrayList;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/List;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK9/e;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 5
    .line 6
    iput-object p2, p0, LK9/e;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LK9/e;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, LK9/e;->d:Ljava/util/LinkedHashMap;

    .line 11
    .line 12
    iput-object p5, p0, LK9/e;->e:Ljava/util/LinkedHashMap;

    .line 13
    .line 14
    iput-object p6, p0, LK9/e;->f:Ljava/util/ArrayList;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Lbi/A;

    .line 2
    .line 3
    const-string v0, "<destruct>"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lbi/A;->b:Ljava/lang/Object;

    .line 9
    .line 10
    move-object v2, v0

    .line 11
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    iget-object v0, p0, LK9/e;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getSvQueryResults()Lcom/apple/android/medialibrary/results/l;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget v1, p1, Lbi/A;->a:I

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    :goto_0
    move-object v3, p1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    goto :goto_0

    .line 31
    :goto_1
    sget-object p1, LK9/f;->a:LK9/f;

    .line 32
    .line 33
    iget-object v4, p0, LK9/e;->b:Ljava/util/List;

    .line 34
    .line 35
    iget-object v5, p0, LK9/e;->c:Ljava/util/List;

    .line 36
    .line 37
    iget-object v6, p0, LK9/e;->d:Ljava/util/LinkedHashMap;

    .line 38
    .line 39
    iget-object v7, p0, LK9/e;->e:Ljava/util/LinkedHashMap;

    .line 40
    .line 41
    iget-object v8, p0, LK9/e;->f:Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    invoke-static/range {v1 .. v8}, LK9/f;->a(ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;)Lo8/a$a;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method
