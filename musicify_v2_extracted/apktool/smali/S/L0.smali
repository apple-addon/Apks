.class public final synthetic LS/L0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:F

.field public final synthetic d:F


# direct methods
.method public synthetic constructor <init>(FFFF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LS/L0;->a:F

    .line 5
    .line 6
    iput p2, p0, LS/L0;->b:F

    .line 7
    .line 8
    iput p3, p0, LS/L0;->c:F

    .line 9
    .line 10
    iput p4, p0, LS/L0;->d:F

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lp1/I0;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, LO1/f;

    .line 7
    .line 8
    iget v1, p0, LS/L0;->a:F

    .line 9
    .line 10
    invoke-direct {v0, v1}, LO1/f;-><init>(F)V

    .line 11
    .line 12
    .line 13
    const-string v1, "start"

    .line 14
    .line 15
    iget-object p1, p1, Lp1/I0;->a:Lbi/u;

    .line 16
    .line 17
    invoke-virtual {p1, v1, v0}, Lbi/u;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, LO1/f;

    .line 21
    .line 22
    iget v1, p0, LS/L0;->b:F

    .line 23
    .line 24
    invoke-direct {v0, v1}, LO1/f;-><init>(F)V

    .line 25
    .line 26
    .line 27
    const-string v1, "top"

    .line 28
    .line 29
    invoke-virtual {p1, v1, v0}, Lbi/u;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, LO1/f;

    .line 33
    .line 34
    iget v1, p0, LS/L0;->c:F

    .line 35
    .line 36
    invoke-direct {v0, v1}, LO1/f;-><init>(F)V

    .line 37
    .line 38
    .line 39
    const-string v1, "end"

    .line 40
    .line 41
    invoke-virtual {p1, v1, v0}, Lbi/u;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    new-instance v0, LO1/f;

    .line 45
    .line 46
    iget p0, p0, LS/L0;->d:F

    .line 47
    .line 48
    invoke-direct {v0, p0}, LO1/f;-><init>(F)V

    .line 49
    .line 50
    .line 51
    const-string p0, "bottom"

    .line 52
    .line 53
    invoke-virtual {p1, p0, v0}, Lbi/u;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0
.end method
