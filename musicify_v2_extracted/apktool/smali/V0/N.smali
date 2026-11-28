.class public final LV0/N;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, LV0/y;->j:I

    .line 2
    .line 3
    sget-wide v0, LV0/y;->b:J

    .line 4
    .line 5
    sput-wide v0, LV0/N;->a:J

    .line 6
    .line 7
    return-void
.end method

.method public static final a(Lz0/n;)LY0/e;
    .locals 3

    .line 1
    sget-object v0, Lp1/o0;->g:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LV0/I;

    .line 8
    .line 9
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 14
    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    new-instance v1, LV0/J;

    .line 18
    .line 19
    invoke-direct {v1, v0}, LV0/J;-><init>(LV0/I;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p0, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    check-cast v1, LV0/J;

    .line 26
    .line 27
    iget-object p0, v1, LV0/J;->b:LY0/e;

    .line 28
    .line 29
    return-object p0
.end method
