.class public final Lcom/apple/android/music/room/BaseRoomViewModel$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room/BaseRoomViewModel;->loadRoomDataByIds(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "Lcom/apple/android/music/model/CollectionItemView;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Lcom/apple/android/music/room/BaseRoomViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room/BaseRoomViewModel;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel$b;->b:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/room/BaseRoomViewModel$b;->a:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/Map;

    .line 2
    .line 3
    new-instance v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/room/BaseRoomViewModel$b;->a:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Ljava/lang/String;

    .line 29
    .line 30
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 35
    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel$b;->b:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 43
    .line 44
    invoke-static {p0, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->f(Lcom/apple/android/music/room/BaseRoomViewModel;Ljava/util/ArrayList;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p0, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->c(Lcom/apple/android/music/room/BaseRoomViewModel;Ljava/util/ArrayList;)Lcom/apple/android/music/common/w0;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->g(Lcom/apple/android/music/room/BaseRoomViewModel;Lcom/apple/android/music/common/w0;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method
