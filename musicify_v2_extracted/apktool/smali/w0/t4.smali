.class public final synthetic Lw0/t4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lw0/r4;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lw0/r4;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/t4;->a:Lw0/r4;

    .line 5
    .line 6
    iput-boolean p2, p0, Lw0/t4;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LX0/e;

    .line 3
    .line 4
    check-cast p2, LU0/c;

    .line 5
    .line 6
    sget-object p1, Lw0/y4;->a:Lw0/y4;

    .line 7
    .line 8
    iget-object p1, p0, Lw0/t4;->a:Lw0/r4;

    .line 9
    .line 10
    iget-boolean p0, p0, Lw0/t4;->b:Z

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p1, p0, v1}, Lw0/r4;->a(ZZ)J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    iget-wide v4, p2, LU0/c;->a:J

    .line 18
    .line 19
    sget p0, Lw0/y4;->b:F

    .line 20
    .line 21
    invoke-interface {v0, p0}, LO1/c;->A1(F)F

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    const/high16 p1, 0x40000000    # 2.0f

    .line 26
    .line 27
    div-float v3, p0, p1

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    const/16 v9, 0x78

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v8, 0x0

    .line 34
    invoke-static/range {v0 .. v9}, LX0/e;->k1(LX0/e;JFJLX0/f;LV0/B;II)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method
