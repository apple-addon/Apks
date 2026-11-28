.class public final synthetic LUa/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:LV0/X;

.field public final synthetic d:I

.field public final synthetic e:LI/c;

.field public final synthetic f:LI/c;

.field public final synthetic g:LV0/v;

.field public final synthetic h:LV0/v;

.field public final synthetic j:LV0/v;


# direct methods
.method public synthetic constructor <init>(FFLV0/X;ILI/c;LI/c;LV0/v;LV0/v;LV0/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LUa/k;->a:F

    .line 5
    .line 6
    iput p2, p0, LUa/k;->b:F

    .line 7
    .line 8
    iput-object p3, p0, LUa/k;->c:LV0/X;

    .line 9
    .line 10
    iput p4, p0, LUa/k;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LUa/k;->e:LI/c;

    .line 13
    .line 14
    iput-object p6, p0, LUa/k;->f:LI/c;

    .line 15
    .line 16
    iput-object p7, p0, LUa/k;->g:LV0/v;

    .line 17
    .line 18
    iput-object p8, p0, LUa/k;->h:LV0/v;

    .line 19
    .line 20
    iput-object p9, p0, LUa/k;->j:LV0/v;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, LS0/f;

    .line 2
    .line 3
    const-string v0, "$this$drawWithCache"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, LS0/f;->a:LS0/b;

    .line 9
    .line 10
    invoke-interface {v0}, LS0/b;->c()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    const-wide v2, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long/2addr v0, v2

    .line 20
    long-to-int v0, v0

    .line 21
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    new-instance v1, LX0/j;

    .line 26
    .line 27
    iget v2, p0, LUa/k;->a:F

    .line 28
    .line 29
    mul-float v4, v0, v2

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/16 v6, 0x1e

    .line 35
    .line 36
    invoke-direct/range {v1 .. v6}, LX0/j;-><init>(IIFFI)V

    .line 37
    .line 38
    .line 39
    iget v2, p0, LUa/k;->b:F

    .line 40
    .line 41
    mul-float v6, v0, v2

    .line 42
    .line 43
    move-object v10, v1

    .line 44
    new-instance v1, LUa/p;

    .line 45
    .line 46
    iget-object v8, p0, LUa/k;->h:LV0/v;

    .line 47
    .line 48
    iget-object v9, p0, LUa/k;->j:LV0/v;

    .line 49
    .line 50
    iget-object v2, p0, LUa/k;->c:LV0/X;

    .line 51
    .line 52
    iget v3, p0, LUa/k;->d:I

    .line 53
    .line 54
    iget-object v4, p0, LUa/k;->e:LI/c;

    .line 55
    .line 56
    iget-object v5, p0, LUa/k;->f:LI/c;

    .line 57
    .line 58
    iget-object v7, p0, LUa/k;->g:LV0/v;

    .line 59
    .line 60
    invoke-direct/range {v1 .. v10}, LUa/p;-><init>(LV0/X;ILI/c;LI/c;FLV0/v;LV0/v;LV0/v;LX0/j;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v1}, LS0/f;->d(Loi/l;)Llh/f;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0
.end method
