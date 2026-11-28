.class public final synthetic LSb/E5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(JI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LSb/E5;->a:J

    .line 5
    .line 6
    iput p3, p0, LSb/E5;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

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
    const-string v0, "$this$layout"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "measurable"

    .line 13
    .line 14
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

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
    move-result-object p2

    .line 23
    iget-wide v0, p0, LSb/E5;->a:J

    .line 24
    .line 25
    invoke-static {v0, v1}, LO1/p;->d(J)Z

    .line 26
    .line 27
    .line 28
    move-result p3

    .line 29
    const/4 v2, 0x1

    .line 30
    if-eqz p3, :cond_1

    .line 31
    .line 32
    invoke-static {v0, v1}, LO1/p;->c(J)F

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    const/4 v3, 0x0

    .line 37
    cmpl-float p3, p3, v3

    .line 38
    .line 39
    if-lez p3, :cond_1

    .line 40
    .line 41
    iget p3, p2, Lm1/y0;->b:I

    .line 42
    .line 43
    int-to-float p3, p3

    .line 44
    invoke-interface {p1, v0, v1}, LO1/c;->H0(J)F

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    div-float/2addr p3, v0

    .line 49
    invoke-static {p3}, Lqi/a;->b(F)I

    .line 50
    .line 51
    .line 52
    move-result p3

    .line 53
    iget p0, p0, LSb/E5;->b:I

    .line 54
    .line 55
    if-ge p0, v2, :cond_0

    .line 56
    .line 57
    move p0, v2

    .line 58
    :cond_0
    invoke-static {p3, v2, p0}, Lui/j;->h(III)I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    :cond_1
    iget p0, p2, Lm1/y0;->b:I

    .line 63
    .line 64
    div-int p3, p0, v2

    .line 65
    .line 66
    div-int/lit8 p3, p3, 0x2

    .line 67
    .line 68
    iget v0, p2, Lm1/y0;->a:I

    .line 69
    .line 70
    sget-object v1, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 71
    .line 72
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    new-instance v2, Lkotlin/Pair;

    .line 77
    .line 78
    invoke-direct {v2, v1, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v2}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    new-instance v1, LSb/F5;

    .line 86
    .line 87
    const/4 v2, 0x0

    .line 88
    invoke-direct {v1, p2, v2}, LSb/F5;-><init>(Ljava/lang/Object;I)V

    .line 89
    .line 90
    .line 91
    invoke-interface {p1, v0, p0, p3, v1}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0
.end method
