.class public final synthetic Lcom/apple/android/music/player/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

.field public final synthetic b:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/n;->a:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/n;->b:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/CharSequence;

    .line 4
    .line 5
    const-string v0, "charBinding"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "charText"

    .line 11
    .line 12
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/player/n;->a:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexItemCount()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    add-int/lit8 v0, v0, -0x1

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/player/n;->b:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 24
    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    .line 28
    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    new-instance v1, Lcom/apple/android/music/utils/t0;

    .line 32
    .line 33
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-direct {v1, v2, v0}, Lcom/apple/android/music/utils/t0;-><init>(Ljava/io/Serializable;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/apple/android/music/utils/t0;

    .line 50
    .line 51
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0
.end method
