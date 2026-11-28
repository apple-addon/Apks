.class public final synthetic Lcom/apple/android/music/utils/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lm1/d0;

    .line 2
    .line 3
    check-cast p2, Lm1/Z;

    .line 4
    .line 5
    check-cast p3, LO1/a;

    .line 6
    .line 7
    const-string p0, "$this$layout"

    .line 8
    .line 9
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string p0, "measurable"

    .line 13
    .line 14
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-wide v0, p3, LO1/a;->a:J

    .line 18
    .line 19
    invoke-interface {p2, v0, v1}, Lm1/Z;->z(J)Lm1/y0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iget p2, p0, Lm1/y0;->a:I

    .line 24
    .line 25
    iget p3, p0, Lm1/y0;->b:I

    .line 26
    .line 27
    div-int/lit8 v0, p3, 0x2

    .line 28
    .line 29
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    new-instance v1, Lkotlin/Pair;

    .line 34
    .line 35
    sget-object v2, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 36
    .line 37
    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v1}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, LSb/k0;

    .line 45
    .line 46
    const/4 v2, 0x6

    .line 47
    invoke-direct {v1, p0, v2}, LSb/k0;-><init>(Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p1, p2, p3, v0, v1}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method
