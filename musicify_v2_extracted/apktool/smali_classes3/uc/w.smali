.class public final Luc/w;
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
.field public final synthetic a:Z

.field public final synthetic b:LY2/e;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:F

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public constructor <init>(ZLY2/e;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Luc/w;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Luc/w;->b:LY2/e;

    .line 7
    .line 8
    iput-object p3, p0, Luc/w;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput p4, p0, Luc/w;->d:F

    .line 11
    .line 12
    iput-object p5, p0, Luc/w;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Luc/w;->f:Ljava/lang/String;

    .line 15
    .line 16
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
    sget-object p2, LX2/s$a;->a:LX2/s$a;

    .line 17
    .line 18
    invoke-static {p2}, Lg3/B;->a(LX2/s;)LX2/s;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    invoke-interface {p1, p3}, Lg3/k;->a(LX2/s;)LX2/s;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance p1, Luc/v;

    .line 27
    .line 28
    iget-object p3, p0, Luc/w;->e:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v1, p0, Luc/w;->f:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v2, p0, Luc/w;->c:Ljava/lang/String;

    .line 33
    .line 34
    iget v3, p0, Luc/w;->d:F

    .line 35
    .line 36
    invoke-direct {p1, v3, v2, p3, v1}, Luc/v;-><init>(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const p3, -0x37215045

    .line 40
    .line 41
    .line 42
    const/4 v1, 0x1

    .line 43
    invoke-static {p3, v1, p1, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    const/16 v5, 0xc00

    .line 48
    .line 49
    const/4 v6, 0x4

    .line 50
    const/4 v2, 0x0

    .line 51
    invoke-static/range {v0 .. v6}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Luc/w;->b:LY2/e;

    .line 55
    .line 56
    iget-boolean p0, p0, Luc/w;->a:Z

    .line 57
    .line 58
    const/4 p3, 0x0

    .line 59
    const/4 v0, 0x0

    .line 60
    invoke-static {p0, p3, p1, v4, v0}, Luc/G;->b(ZLX2/s$a;LY2/e;Lz0/n;I)V

    .line 61
    .line 62
    .line 63
    const/4 p0, 0x4

    .line 64
    int-to-float p0, p0

    .line 65
    invoke-static {p2, p0}, Lg3/B;->d(LX2/s;F)LX2/s;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-static {p0, v4, v0}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    return-object p0
.end method
