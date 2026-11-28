.class public final LW/B0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lni/b;
.end annotation


# direct methods
.method public static a()Lz0/t0;
    .locals 3

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    sget-object v1, Lz0/v0;->a:Lz0/v0;

    .line 4
    .line 5
    new-instance v2, Lz0/C0;

    .line 6
    .line 7
    invoke-direct {v2, v0, v1}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 8
    .line 9
    .line 10
    return-object v2
.end method

.method public static final b(Lz0/t0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
