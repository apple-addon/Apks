.class public final LH/Y;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LV0/y;",
        "LI/r;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LH/Y;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH/Y;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH/Y;->a:LH/Y;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LV0/y;

    .line 2
    .line 3
    iget-wide p0, p1, LV0/y;->a:J

    .line 4
    .line 5
    sget-object v0, LW0/e;->x:LW0/l;

    .line 6
    .line 7
    invoke-static {p0, p1, v0}, LV0/y;->a(JLW0/c;)J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    invoke-static {p0, p1}, LV0/y;->h(J)F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {p0, p1}, LV0/y;->g(J)F

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-static {p0, p1}, LV0/y;->e(J)F

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-static {p0, p1}, LV0/y;->d(J)F

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    new-instance p1, LI/r;

    .line 28
    .line 29
    invoke-direct {p1, p0, v0, v1, v2}, LI/r;-><init>(FFFF)V

    .line 30
    .line 31
    .line 32
    return-object p1
.end method
