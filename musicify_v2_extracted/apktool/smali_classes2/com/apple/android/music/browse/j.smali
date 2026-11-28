.class public final synthetic Lcom/apple/android/music/browse/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/browse/TopChartViewModel;

.field public final synthetic b:Loi/l;

.field public final synthetic c:Loi/a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/browse/TopChartViewModel;Loi/l;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/browse/j;->a:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/browse/j;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/browse/j;->c:Loi/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, LU/E;

    .line 2
    .line 3
    const-string v0, "$this$LazyColumnBottomSheet"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/browse/j;->a:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/browse/TopChartViewModel;->getChartGenreList()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "getChartGenreList(...)"

    .line 15
    .line 16
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/browse/TopChartViewModel;->getSelectedChartGenre()Lcom/apple/android/music/model/Link;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v2, "getSelectedChartGenre(...)"

    .line 24
    .line 25
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v2, LS/u1;

    .line 29
    .line 30
    iget-object v3, p0, Lcom/apple/android/music/browse/j;->b:Loi/l;

    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/browse/j;->c:Loi/a;

    .line 33
    .line 34
    const/4 v4, 0x1

    .line 35
    invoke-direct {v2, v3, v4, p0}, LS/u1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    new-instance v3, LAc/a;

    .line 43
    .line 44
    const/4 v4, 0x3

    .line 45
    invoke-direct {v3, v1, v4}, LAc/a;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    new-instance v4, Lcom/apple/android/music/browse/n;

    .line 49
    .line 50
    invoke-direct {v4, v1, v2, v0}, Lcom/apple/android/music/browse/n;-><init>(Ljava/util/List;LS/u1;Lcom/apple/android/music/model/Link;)V

    .line 51
    .line 52
    .line 53
    new-instance v0, LH0/h;

    .line 54
    .line 55
    const v1, -0x75a306dd

    .line 56
    .line 57
    .line 58
    const/4 v2, 0x1

    .line 59
    invoke-direct {v0, v1, v4, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 60
    .line 61
    .line 62
    const/4 v1, 0x4

    .line 63
    invoke-static {p1, p0, v3, v0, v1}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 64
    .line 65
    .line 66
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p0
.end method
