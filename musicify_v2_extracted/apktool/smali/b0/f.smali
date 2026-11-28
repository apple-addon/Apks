.class public final synthetic Lb0/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:J


# direct methods
.method public synthetic constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lb0/f;->a:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LS0/f;

    .line 2
    .line 3
    iget-object v0, p1, LS0/f;->a:LS0/b;

    .line 4
    .line 5
    invoke-interface {v0}, LS0/b;->c()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    const/16 v2, 0x20

    .line 10
    .line 11
    shr-long/2addr v0, v2

    .line 12
    long-to-int v0, v0

    .line 13
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/high16 v1, 0x40000000    # 2.0f

    .line 18
    .line 19
    div-float/2addr v0, v1

    .line 20
    invoke-static {p1, v0}, Lp0/j;->d(LS0/f;F)LV0/O;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, LV0/r;

    .line 25
    .line 26
    const/4 v3, 0x5

    .line 27
    iget-wide v4, p0, Lb0/f;->a:J

    .line 28
    .line 29
    invoke-direct {v2, v4, v5, v3}, LV0/r;-><init>(JI)V

    .line 30
    .line 31
    .line 32
    new-instance p0, Lb0/a;

    .line 33
    .line 34
    invoke-direct {p0, v0, v1, v2}, Lb0/a;-><init>(FLV0/O;LV0/r;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p0}, LS0/f;->d(Loi/l;)Llh/f;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method
