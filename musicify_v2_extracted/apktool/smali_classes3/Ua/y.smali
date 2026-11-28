.class public final synthetic LUa/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LI/c;

.field public final synthetic b:J

.field public final synthetic c:Lkotlin/Pair;


# direct methods
.method public synthetic constructor <init>(LI/c;JLkotlin/Pair;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUa/y;->a:LI/c;

    .line 5
    .line 6
    iput-wide p2, p0, LUa/y;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LUa/y;->c:Lkotlin/Pair;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LX0/g;

    .line 2
    .line 3
    const-string v0, "$this$colorBlob"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LUa/y;->a:LI/c;

    .line 9
    .line 10
    invoke-virtual {v0}, LI/c;->d()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    sget-object v1, LUa/d;->a:Ljava/util/ArrayList;

    .line 21
    .line 22
    const/4 v2, 0x7

    .line 23
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Ljava/lang/Number;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-float/2addr v1, v0

    .line 34
    invoke-interface {p1}, LX0/g;->t()J

    .line 35
    .line 36
    .line 37
    move-result-wide v2

    .line 38
    invoke-interface {p1, v2, v3, v1}, LX0/g;->d(JF)V

    .line 39
    .line 40
    .line 41
    const v0, 0x3e051eb8    # 0.13f

    .line 42
    .line 43
    .line 44
    iget-wide v1, p0, LUa/y;->b:J

    .line 45
    .line 46
    const/high16 v3, 0x3e800000    # 0.25f

    .line 47
    .line 48
    invoke-interface {p1, v3, v0, v1, v2}, LX0/g;->b(FFJ)V

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, LUa/y;->c:Lkotlin/Pair;

    .line 52
    .line 53
    invoke-virtual {p0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Ljava/lang/Number;

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    invoke-virtual {p0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    check-cast p0, Ljava/lang/Number;

    .line 68
    .line 69
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    invoke-interface {p1, v0, p0}, LX0/g;->a(FF)V

    .line 74
    .line 75
    .line 76
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0
.end method
