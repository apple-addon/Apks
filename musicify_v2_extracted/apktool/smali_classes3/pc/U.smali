.class public final Lpc/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/k;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:F

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/ArrayList;

.field public final synthetic d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:I

.field public final synthetic f:LH0/h;

.field public final synthetic g:F


# direct methods
.method public constructor <init>(FILjava/util/ArrayList;Ljava/util/List;ILH0/h;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lpc/U;->a:F

    .line 5
    .line 6
    iput p2, p0, Lpc/U;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lpc/U;->c:Ljava/util/ArrayList;

    .line 9
    .line 10
    iput-object p4, p0, Lpc/U;->d:Ljava/util/List;

    .line 11
    .line 12
    iput p5, p0, Lpc/U;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lpc/U;->f:LH0/h;

    .line 15
    .line 16
    iput p7, p0, Lpc/U;->g:F

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lg3/k;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    const-string p2, "$this$Column"

    .line 12
    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 17
    .line 18
    invoke-static {p1}, Lg3/B;->h(LX2/s;)LX2/s;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance p2, Lpc/T;

    .line 23
    .line 24
    iget-object p3, p0, Lpc/U;->f:LH0/h;

    .line 25
    .line 26
    iget v1, p0, Lpc/U;->g:F

    .line 27
    .line 28
    iget-object v2, p0, Lpc/U;->d:Ljava/util/List;

    .line 29
    .line 30
    iget v3, p0, Lpc/U;->e:I

    .line 31
    .line 32
    invoke-direct {p2, v2, v3, p3, v1}, Lpc/T;-><init>(Ljava/util/List;ILH0/h;F)V

    .line 33
    .line 34
    .line 35
    const p3, -0x363209b4    # -1687241.5f

    .line 36
    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    invoke-static {p3, v1, p2, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const/16 v5, 0xc00

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-static/range {v0 .. v6}, Lg3/y;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 48
    .line 49
    .line 50
    const/4 p2, 0x0

    .line 51
    int-to-float p3, p2

    .line 52
    iget v0, p0, Lpc/U;->a:F

    .line 53
    .line 54
    invoke-static {v0, p3}, LO1/f;->a(FF)I

    .line 55
    .line 56
    .line 57
    move-result p3

    .line 58
    if-lez p3, :cond_0

    .line 59
    .line 60
    iget-object p3, p0, Lpc/U;->c:Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-static {p3}, Lbi/o;->s(Ljava/util/List;)I

    .line 63
    .line 64
    .line 65
    move-result p3

    .line 66
    iget p0, p0, Lpc/U;->b:I

    .line 67
    .line 68
    if-ge p0, p3, :cond_0

    .line 69
    .line 70
    invoke-static {p1, v0}, Lg3/B;->d(LX2/s;F)LX2/s;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-static {p0, v4, p2}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 75
    .line 76
    .line 77
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0
.end method
