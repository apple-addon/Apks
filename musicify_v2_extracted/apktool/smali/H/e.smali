.class public final LH/e;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/q<",
        "Lm1/d0;",
        "Lm1/Z;",
        "LO1/a;",
        "Lm1/b0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LH/b0;


# direct methods
.method public constructor <init>(LH/b0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/e;->a:LH/b0;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lm1/d0;

    .line 2
    .line 3
    check-cast p2, Lm1/Z;

    .line 4
    .line 5
    check-cast p3, LO1/a;

    .line 6
    .line 7
    iget-wide v0, p3, LO1/a;->a:J

    .line 8
    .line 9
    invoke-interface {p2, v0, v1}, Lm1/Z;->z(J)Lm1/y0;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iget p3, p2, Lm1/y0;->a:I

    .line 14
    .line 15
    iget v0, p2, Lm1/y0;->b:I

    .line 16
    .line 17
    new-instance v1, LH/d;

    .line 18
    .line 19
    iget-object p0, p0, LH/e;->a:LH/b0;

    .line 20
    .line 21
    invoke-direct {v1, p2, p0}, LH/d;-><init>(Lm1/y0;LH/b0;)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 25
    .line 26
    invoke-interface {p1, p3, v0, p0, v1}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method
