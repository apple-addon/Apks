.class public final Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/e0$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "queryParams"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$a;->a:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$a;->b:Ljava/lang/Object;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Landroidx/lifecycle/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/lifecycle/b0;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;

    .line 2
    .line 3
    iget-object v2, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$a;->a:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v4, 0x4

    .line 9
    const/4 v5, 0x0

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;-><init>(Ljava/lang/String;Ljava/util/Map;Lj8/u;ILkotlin/jvm/internal/g;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
