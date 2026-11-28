.class public final LW0/o$c;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW0/o;-><init>(Ljava/lang/String;[FLW0/q;[FLW0/i;LW0/i;FFLW0/p;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Ljava/lang/Double;",
        "Ljava/lang/Double;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LW0/o;


# direct methods
.method public constructor <init>(LW0/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW0/o$c;->a:LW0/o;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object p0, p0, LW0/o$c;->a:LW0/o;

    .line 8
    .line 9
    iget-object p1, p0, LW0/o;->k:LW0/i;

    .line 10
    .line 11
    invoke-interface {p1, v0, v1}, LW0/i;->h(D)D

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    iget p1, p0, LW0/o;->e:F

    .line 16
    .line 17
    float-to-double v4, p1

    .line 18
    iget p0, p0, LW0/o;->f:F

    .line 19
    .line 20
    float-to-double v6, p0

    .line 21
    invoke-static/range {v2 .. v7}, Lui/j;->f(DDD)D

    .line 22
    .line 23
    .line 24
    move-result-wide p0

    .line 25
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method
