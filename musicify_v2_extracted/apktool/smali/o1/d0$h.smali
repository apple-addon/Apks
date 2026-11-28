.class public final Lo1/d0$h;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo1/d0;->h2(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LV0/M;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lo1/d0;


# direct methods
.method public constructor <init>(Loi/l;Lo1/d0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LV0/M;",
            "Lkotlin/Unit;",
            ">;",
            "Lo1/d0;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo1/d0$h;->a:Loi/l;

    .line 2
    .line 3
    iput-object p2, p0, Lo1/d0$h;->b:Lo1/d0;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lo1/d0;->u0:LV0/c0;

    .line 2
    .line 3
    iget-object v1, p0, Lo1/d0$h;->a:Loi/l;

    .line 4
    .line 5
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lo1/d0$h;->b:Lo1/d0;

    .line 9
    .line 10
    iget-object v1, p0, Lo1/d0;->i0:LV0/f0;

    .line 11
    .line 12
    iget-object v2, v0, LV0/c0;->L:LV0/f0;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x1

    .line 16
    if-eq v1, v2, :cond_0

    .line 17
    .line 18
    move v1, v4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v1, v3

    .line 21
    :goto_0
    iget-boolean v5, p0, Lo1/d0;->j0:Z

    .line 22
    .line 23
    iget-boolean v6, v0, LV0/c0;->M:Z

    .line 24
    .line 25
    if-eq v5, v6, :cond_1

    .line 26
    .line 27
    move v3, v4

    .line 28
    :cond_1
    if-nez v1, :cond_2

    .line 29
    .line 30
    if-eqz v3, :cond_4

    .line 31
    .line 32
    :cond_2
    iput-object v2, p0, Lo1/d0;->i0:LV0/f0;

    .line 33
    .line 34
    iput-boolean v6, p0, Lo1/d0;->j0:Z

    .line 35
    .line 36
    iget-boolean v2, p0, Lo1/d0;->k0:Z

    .line 37
    .line 38
    if-eqz v2, :cond_4

    .line 39
    .line 40
    if-nez v3, :cond_3

    .line 41
    .line 42
    if-eqz v6, :cond_4

    .line 43
    .line 44
    if-eqz v1, :cond_4

    .line 45
    .line 46
    :cond_3
    iget-object v1, p0, Lo1/d0;->M:Lo1/E;

    .line 47
    .line 48
    invoke-virtual {v1}, Lo1/E;->Q()V

    .line 49
    .line 50
    .line 51
    :cond_4
    iput-boolean v4, p0, Lo1/d0;->k0:Z

    .line 52
    .line 53
    iget-object p0, v0, LV0/c0;->L:LV0/f0;

    .line 54
    .line 55
    iget-wide v1, v0, LV0/c0;->T:J

    .line 56
    .line 57
    iget-object v3, v0, LV0/c0;->V:LO1/n;

    .line 58
    .line 59
    iget-object v4, v0, LV0/c0;->U:LO1/c;

    .line 60
    .line 61
    invoke-interface {p0, v1, v2, v3, v4}, LV0/f0;->a(JLO1/n;LO1/c;)LV0/U;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    iput-object p0, v0, LV0/c0;->Y:LV0/U;

    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0
.end method
