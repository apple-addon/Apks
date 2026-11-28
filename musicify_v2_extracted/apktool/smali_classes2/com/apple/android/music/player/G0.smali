.class public final synthetic Lcom/apple/android/music/player/G0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:[Landroid/util/Pair;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;[Landroid/util/Pair;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/G0;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/G0;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/G0;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/G0;->d:[Landroid/util/Pair;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/G0;->d:[Landroid/util/Pair;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, [Landroid/util/Pair;

    .line 9
    .line 10
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 11
    .line 12
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/player/G0;->a:Landroid/content/Context;

    .line 15
    .line 16
    iget-object v3, p0, Lcom/apple/android/music/player/G0;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/player/G0;->c:Ljava/util/List;

    .line 19
    .line 20
    invoke-static {v2, v3, v1, p0, v0}, Lcom/apple/android/music/metrics/b;->E(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/List;[Landroid/util/Pair;)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method
