.class public final synthetic Lb0/c2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lb0/d2;

.field public final synthetic b:Lm1/y0;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lb0/d2;Lm1/y0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/c2;->a:Lb0/d2;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/c2;->b:Lm1/y0;

    .line 7
    .line 8
    iput p3, p0, Lb0/c2;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lm1/y0$a;

    .line 3
    .line 4
    iget-object p1, p0, Lb0/c2;->a:Lb0/d2;

    .line 5
    .line 6
    iget-object v1, p1, Lb0/d2;->d:Loi/a;

    .line 7
    .line 8
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lb0/O1;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object v1, v1, Lb0/O1;->a:Lz1/Q;

    .line 17
    .line 18
    :goto_0
    move-object v3, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    goto :goto_0

    .line 22
    :goto_1
    iget-object v6, p0, Lb0/c2;->b:Lm1/y0;

    .line 23
    .line 24
    iget v5, v6, Lm1/y0;->a:I

    .line 25
    .line 26
    iget-object v2, p1, Lb0/d2;->c:LE1/Y;

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    iget v1, p1, Lb0/d2;->b:I

    .line 30
    .line 31
    invoke-static/range {v0 .. v5}, Lb0/H1;->a(Lm1/y0$a;ILE1/Y;Lz1/Q;ZI)LU0/d;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-object v2, LO/D0;->Vertical:LO/D0;

    .line 36
    .line 37
    iget v3, v6, Lm1/y0;->b:I

    .line 38
    .line 39
    iget-object p1, p1, Lb0/d2;->a:Lb0/J1;

    .line 40
    .line 41
    iget p0, p0, Lb0/c2;->c:I

    .line 42
    .line 43
    invoke-virtual {p1, v2, v1, p0, v3}, Lb0/J1;->a(LO/D0;LU0/d;II)V

    .line 44
    .line 45
    .line 46
    iget-object p0, p1, Lb0/J1;->a:Lz0/z0;

    .line 47
    .line 48
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    neg-float p0, p0

    .line 53
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    const/4 p1, 0x0

    .line 58
    invoke-static {v0, v6, p1, p0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 59
    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0
.end method
