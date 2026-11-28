.class public final Lw0/C3;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/T;

.field public static final b:Lw0/D3;

.field public static final c:Lw0/D3;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/d;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/d;-><init>(I)V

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
    sput-object v1, Lw0/C3;->a:Lz0/T;

    .line 13
    .line 14
    new-instance v0, Lw0/D3;

    .line 15
    .line 16
    sget-wide v1, LV0/y;->i:J

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    const/high16 v4, 0x7fc00000    # Float.NaN

    .line 20
    .line 21
    invoke-direct {v0, v1, v2, v4, v3}, Lw0/D3;-><init>(JFZ)V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lw0/C3;->b:Lw0/D3;

    .line 25
    .line 26
    new-instance v0, Lw0/D3;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-direct {v0, v1, v2, v4, v3}, Lw0/D3;-><init>(JFZ)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lw0/C3;->c:Lw0/D3;

    .line 33
    .line 34
    return-void
.end method

.method public static a(FIJZ)Lw0/D3;
    .locals 2

    .line 1
    and-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x1

    .line 6
    :cond_0
    and-int/lit8 v0, p1, 0x2

    .line 7
    .line 8
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move p0, v1

    .line 13
    :cond_1
    and-int/lit8 p1, p1, 0x4

    .line 14
    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    sget-wide p2, LV0/y;->i:J

    .line 18
    .line 19
    :cond_2
    invoke-static {p0, v1}, LO1/f;->e(FF)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_4

    .line 24
    .line 25
    sget-wide v0, LV0/y;->i:J

    .line 26
    .line 27
    invoke-static {p2, p3, v0, v1}, LV0/y;->c(JJ)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_4

    .line 32
    .line 33
    if-eqz p4, :cond_3

    .line 34
    .line 35
    sget-object p0, Lw0/C3;->b:Lw0/D3;

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_3
    sget-object p0, Lw0/C3;->c:Lw0/D3;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_4
    new-instance p1, Lw0/D3;

    .line 42
    .line 43
    invoke-direct {p1, p2, p3, p0, p4}, Lw0/D3;-><init>(JFZ)V

    .line 44
    .line 45
    .line 46
    return-object p1
.end method
