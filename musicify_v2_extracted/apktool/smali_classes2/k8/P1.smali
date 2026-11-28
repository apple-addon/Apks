.class public final Lk8/P1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LH/U;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lj8/C;

.field public final synthetic d:Lj8/C;

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LU0/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;Loi/l;Lj8/C;Lj8/C;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;",
            "Lj8/C;",
            "Lj8/C;",
            "Lz0/t0<",
            "LU0/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/P1;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/P1;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/P1;->c:Lj8/C;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/P1;->d:Lj8/C;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/P1;->e:Lz0/t0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LH/U;

    .line 2
    .line 3
    move-object v5, p2

    .line 4
    check-cast v5, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    const-string p2, "$this$AnimatedVisibility"

    .line 12
    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lk8/P1;->e:Lz0/t0;

    .line 17
    .line 18
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, LU0/d;

    .line 23
    .line 24
    invoke-virtual {p1}, LU0/d;->d()J

    .line 25
    .line 26
    .line 27
    move-result-wide p1

    .line 28
    const/16 p3, 0x20

    .line 29
    .line 30
    shr-long/2addr p1, p3

    .line 31
    long-to-int p1, p1

    .line 32
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    const/4 p2, 0x2

    .line 37
    int-to-float p2, p2

    .line 38
    div-float v3, p1, p2

    .line 39
    .line 40
    iget-object v4, p0, Lk8/P1;->d:Lj8/C;

    .line 41
    .line 42
    const/4 v6, 0x0

    .line 43
    iget-object v0, p0, Lk8/P1;->a:Loi/l;

    .line 44
    .line 45
    iget-object v1, p0, Lk8/P1;->b:Loi/l;

    .line 46
    .line 47
    iget-object v2, p0, Lk8/P1;->c:Lj8/C;

    .line 48
    .line 49
    invoke-static/range {v0 .. v6}, Lk8/G1;->a(Loi/l;Loi/l;Lj8/C;FLj8/C;Lz0/n;I)V

    .line 50
    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0
.end method
