.class public LV/n;
.super LV/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV/n$a;,
        LV/n$b;
    }
.end annotation

.annotation build Lf/X;
    value = 0x18
.end annotation

.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->a:Lf/c0$a;
    }
.end annotation


# instance fields
.field public final i:Landroid/location/GnssStatus;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LV/a;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, LV/e;->a(Ljava/lang/Object;)Landroid/location/GnssStatus;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-static {p1}, Lh0/x;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, LV/e;->a(Ljava/lang/Object;)Landroid/location/GnssStatus;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a(I)F
    .locals 1

    .line 1
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, LV/h;->a(Landroid/location/GnssStatus;I)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b(I)F
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 8
    .line 9
    invoke-static {v0, p1}, LV/n$b;->a(Landroid/location/GnssStatus;I)F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public c(I)F
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 8
    .line 9
    invoke-static {v0, p1}, LV/n$a;->a(Landroid/location/GnssStatus;I)F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public d(I)F
    .locals 1

    .line 1
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, LV/c;->a(Landroid/location/GnssStatus;I)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public e(I)I
    .locals 1

    .line 1
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, LV/j;->a(Landroid/location/GnssStatus;I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, LV/n;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, LV/n;

    .line 12
    .line 13
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 14
    .line 15
    iget-object p1, p1, LV/n;->i:Landroid/location/GnssStatus;

    .line 16
    .line 17
    invoke-static {v0, p1}, LV/l;->a(Landroid/location/GnssStatus;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public f(I)F
    .locals 1

    .line 1
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, LV/k;->a(Landroid/location/GnssStatus;I)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public g()I
    .locals 1

    .line 1
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0}, LV/f;->a(Landroid/location/GnssStatus;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public h(I)I
    .locals 1

    .line 1
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, LV/d;->a(Landroid/location/GnssStatus;I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0}, LV/b;->a(Landroid/location/GnssStatus;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public i(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, LV/i;->a(Landroid/location/GnssStatus;I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public j(I)Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 8
    .line 9
    invoke-static {v0, p1}, LV/n$b;->b(Landroid/location/GnssStatus;I)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method public k(I)Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 8
    .line 9
    invoke-static {v0, p1}, LV/n$a;->b(Landroid/location/GnssStatus;I)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method public l(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, LV/g;->a(Landroid/location/GnssStatus;I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public m(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, LV/n;->i:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, LV/m;->a(Landroid/location/GnssStatus;I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
