.class public final Lq0/q0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/T;

.field public static final b:Lq0/r0;

.field public static final c:Lv0/b;

.field public static final d:Lv0/b;

.field public static final e:Lv0/b;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, LK/C0;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, LK/C0;-><init>(I)V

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
    sput-object v1, Lq0/q0;->a:Lz0/T;

    .line 13
    .line 14
    new-instance v0, Lq0/r0;

    .line 15
    .line 16
    sget-wide v1, LV0/y;->i:J

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lq0/r0;-><init>(JZ)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lq0/q0;->b:Lq0/r0;

    .line 23
    .line 24
    new-instance v0, Lq0/r0;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {v0, v1, v2, v3}, Lq0/r0;-><init>(JZ)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Lv0/b;

    .line 31
    .line 32
    const v1, 0x3e23d70a    # 0.16f

    .line 33
    .line 34
    .line 35
    const v2, 0x3e75c28f    # 0.24f

    .line 36
    .line 37
    .line 38
    const v3, 0x3da3d70a    # 0.08f

    .line 39
    .line 40
    .line 41
    invoke-direct {v0, v1, v2, v3, v2}, Lv0/b;-><init>(FFFF)V

    .line 42
    .line 43
    .line 44
    sput-object v0, Lq0/q0;->c:Lv0/b;

    .line 45
    .line 46
    new-instance v0, Lv0/b;

    .line 47
    .line 48
    const v1, 0x3df5c28f    # 0.12f

    .line 49
    .line 50
    .line 51
    const v2, 0x3d23d70a    # 0.04f

    .line 52
    .line 53
    .line 54
    invoke-direct {v0, v3, v1, v2, v1}, Lv0/b;-><init>(FFFF)V

    .line 55
    .line 56
    .line 57
    sput-object v0, Lq0/q0;->d:Lv0/b;

    .line 58
    .line 59
    new-instance v0, Lv0/b;

    .line 60
    .line 61
    const v4, 0x3dcccccd    # 0.1f

    .line 62
    .line 63
    .line 64
    invoke-direct {v0, v3, v1, v2, v4}, Lv0/b;-><init>(FFFF)V

    .line 65
    .line 66
    .line 67
    sput-object v0, Lq0/q0;->e:Lv0/b;

    .line 68
    .line 69
    return-void
.end method

.method public static a()Lq0/r0;
    .locals 4

    .line 1
    sget-wide v0, LV0/y;->i:J

    .line 2
    .line 3
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 4
    .line 5
    invoke-static {v2, v2}, LO1/f;->e(FF)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    invoke-static {v0, v1, v0, v1}, LV0/y;->c(JJ)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    sget-object v0, Lq0/q0;->b:Lq0/r0;

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    new-instance v2, Lq0/r0;

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    invoke-direct {v2, v0, v1, v3}, Lq0/r0;-><init>(JZ)V

    .line 24
    .line 25
    .line 26
    return-object v2
.end method
