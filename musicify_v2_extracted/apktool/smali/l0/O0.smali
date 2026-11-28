.class public final synthetic Ll0/O0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ll0/P0;

.field public final synthetic b:I

.field public final synthetic c:Lm1/y0;

.field public final synthetic d:Lm1/d0;


# direct methods
.method public synthetic constructor <init>(Ll0/P0;ILm1/y0;Lm1/d0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/O0;->a:Ll0/P0;

    .line 5
    .line 6
    iput p2, p0, Ll0/O0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Ll0/O0;->c:Lm1/y0;

    .line 9
    .line 10
    iput-object p4, p0, Ll0/O0;->d:Lm1/d0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v1, p1

    .line 2
    check-cast v1, Lm1/y0$a;

    .line 3
    .line 4
    iget-object p1, p0, Ll0/O0;->c:Lm1/y0;

    .line 5
    .line 6
    iget v3, p1, Lm1/y0;->b:I

    .line 7
    .line 8
    iget-object v0, p0, Ll0/O0;->a:Ll0/P0;

    .line 9
    .line 10
    iget-object v2, v0, Ll0/P0;->V:Ll0/m1;

    .line 11
    .line 12
    invoke-virtual {v2}, Ll0/m1;->d()Lk0/b;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-wide v4, v2, Lk0/b;->d:J

    .line 17
    .line 18
    iget-object v2, p0, Ll0/O0;->d:Lm1/d0;

    .line 19
    .line 20
    invoke-interface {v2}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    iget v2, p0, Ll0/O0;->b:I

    .line 25
    .line 26
    invoke-virtual/range {v0 .. v6}, Ll0/P0;->w2(Lm1/y0$a;IIJLO1/n;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, v0, Ll0/P0;->Z:LK/p1;

    .line 30
    .line 31
    iget-object p0, p0, LK/p1;->a:Lz0/A0;

    .line 32
    .line 33
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    neg-int p0, p0

    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-static {v1, p1, v0, p0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
