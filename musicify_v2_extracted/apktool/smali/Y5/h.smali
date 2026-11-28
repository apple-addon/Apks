.class public final LY5/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lj6/h;
.implements Lm1/M;


# instance fields
.field public final a:LQj/y0;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-wide v0, LY5/w;->a:J

    .line 5
    .line 6
    new-instance v2, LO1/a;

    .line 7
    .line 8
    invoke-direct {v2, v0, v1}, LO1/a;-><init>(J)V

    .line 9
    .line 10
    .line 11
    invoke-static {v2}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LY5/h;->a:LQj/y0;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(LX5/k;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, LY5/i;

    .line 2
    .line 3
    iget-object p0, p0, LY5/h;->a:LQj/y0;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LY5/i;-><init>(LQj/y0;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/apple/android/music/library3/Q0;->v(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 2

    .line 1
    new-instance v0, LO1/a;

    .line 2
    .line 3
    invoke-direct {v0, p3, p4}, LO1/a;-><init>(J)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LY5/h;->a:LQj/y0;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p0, v1, v0}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    invoke-interface {p2, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget p2, p0, Lm1/y0;->a:I

    .line 20
    .line 21
    iget p3, p0, Lm1/y0;->b:I

    .line 22
    .line 23
    new-instance p4, LY5/h$a;

    .line 24
    .line 25
    invoke-direct {p4, p0}, LY5/h$a;-><init>(Lm1/y0;)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 29
    .line 30
    invoke-interface {p1, p2, p3, p0, p4}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method
