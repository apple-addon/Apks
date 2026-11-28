.class public final LBf/i;
.super LBf/d;
.source "MusicApp"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final c(LBf/m;FF)V
    .locals 7

    .line 1
    mul-float p0, p3, p2

    .line 2
    .line 3
    const/high16 v0, 0x43340000    # 180.0f

    .line 4
    .line 5
    const/high16 v1, 0x42b40000    # 90.0f

    .line 6
    .line 7
    invoke-virtual {p1, p0, v0, v1}, LBf/m;->f(FFF)V

    .line 8
    .line 9
    .line 10
    const/high16 p0, 0x40000000    # 2.0f

    .line 11
    .line 12
    mul-float/2addr p3, p0

    .line 13
    mul-float v3, p3, p2

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/high16 v5, 0x43340000    # 180.0f

    .line 18
    .line 19
    const/high16 v6, 0x42b40000    # 90.0f

    .line 20
    .line 21
    move v4, v3

    .line 22
    move-object v0, p1

    .line 23
    invoke-virtual/range {v0 .. v6}, LBf/m;->a(FFFFFF)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
