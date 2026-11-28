.class public final Lo1/O$d;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo1/O;-><init>(Lo1/J;)V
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
.field public final synthetic a:Lo1/O;


# direct methods
.method public constructor <init>(Lo1/O;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo1/O$d;->a:Lo1/O;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object p0, p0, Lo1/O$d;->a:Lo1/O;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/O;->f:Lo1/J;

    .line 4
    .line 5
    iget-object v0, v0, Lo1/J;->a:Lo1/E;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/j2;->e(Lo1/E;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lo1/O;->f:Lo1/J;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    iget-boolean v0, v1, Lo1/J;->c:Z

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Lo1/J;->a()Lo1/d0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v0, v0, Lo1/d0;->V:Lo1/d0;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, Lo1/d0;->l1()Lo1/N;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget-object v2, v0, Lo1/L;->x:Lm1/X;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {v1}, Lo1/J;->a()Lo1/d0;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v0, v0, Lo1/d0;->V:Lo1/d0;

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-object v2, v0, Lo1/L;->x:Lm1/X;

    .line 46
    .line 47
    :cond_1
    :goto_0
    if-nez v2, :cond_2

    .line 48
    .line 49
    iget-object v0, v1, Lo1/J;->a:Lo1/E;

    .line 50
    .line 51
    invoke-static {v0}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-interface {v0}, Lo1/q0;->getPlacementScope()Lm1/y0$a;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    :cond_2
    invoke-virtual {v1}, Lo1/J;->a()Lo1/d0;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lo1/d0;->l1()Lo1/N;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-wide v3, p0, Lo1/O;->L:J

    .line 71
    .line 72
    invoke-static {v2, v0, v3, v4}, Lm1/y0$a;->j(Lm1/y0$a;Lm1/y0;J)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0
.end method
