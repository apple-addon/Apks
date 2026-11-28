.class public final Lt3/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/T;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LSa/d;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, v1}, LSa/d;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/T;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lt3/a;->a:Lz0/T;

    .line 13
    .line 14
    return-void
.end method

.method public static a(Lz0/n;)Landroidx/lifecycle/g0;
    .locals 2

    .line 1
    sget-object v0, Lt3/a;->a:Lz0/T;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/lifecycle/g0;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const v0, 0x4b1d16e8    # 1.0295016E7f

    .line 12
    .line 13
    .line 14
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 15
    .line 16
    .line 17
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 18
    .line 19
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/view/View;

    .line 24
    .line 25
    invoke-static {v0}, LD1/v;->d(Landroid/view/View;)Landroidx/lifecycle/g0;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {p0}, Lz0/n;->J()V

    .line 30
    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_0
    const v1, 0x4b1d128c    # 1.02939E7f

    .line 34
    .line 35
    .line 36
    invoke-interface {p0, v1}, Lz0/n;->P(I)V

    .line 37
    .line 38
    .line 39
    invoke-interface {p0}, Lz0/n;->J()V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method
