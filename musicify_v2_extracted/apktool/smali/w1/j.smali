.class public final Lw1/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lw1/y;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lw1/j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw1/j;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw1/j;->a:Lw1/j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1

    .line 1
    check-cast p1, Lw1/y;

    .line 2
    .line 3
    check-cast p2, Lw1/y;

    .line 4
    .line 5
    invoke-virtual {p1}, Lw1/y;->h()LU0/d;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p2}, Lw1/y;->h()LU0/d;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget p2, p0, LU0/d;->a:F

    .line 14
    .line 15
    iget v0, p1, LU0/d;->a:F

    .line 16
    .line 17
    invoke-static {p2, v0}, Ljava/lang/Float;->compare(FF)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    return p2

    .line 24
    :cond_0
    iget p2, p0, LU0/d;->b:F

    .line 25
    .line 26
    iget v0, p1, LU0/d;->b:F

    .line 27
    .line 28
    invoke-static {p2, v0}, Ljava/lang/Float;->compare(FF)I

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_1

    .line 33
    .line 34
    return p2

    .line 35
    :cond_1
    iget p2, p0, LU0/d;->d:F

    .line 36
    .line 37
    iget v0, p1, LU0/d;->d:F

    .line 38
    .line 39
    invoke-static {p2, v0}, Ljava/lang/Float;->compare(FF)I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_2

    .line 44
    .line 45
    return p2

    .line 46
    :cond_2
    iget p0, p0, LU0/d;->c:F

    .line 47
    .line 48
    iget p1, p1, LU0/d;->c:F

    .line 49
    .line 50
    invoke-static {p0, p1}, Ljava/lang/Float;->compare(FF)I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    return p0
.end method
