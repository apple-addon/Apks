.class public final synthetic LSb/U0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Lz0/r0;


# direct methods
.method public synthetic constructor <init>(ILz0/t0;Lz0/r0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSb/U0;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LSb/U0;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, LSb/U0;->c:Lz0/r0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lz1/Q;

    .line 2
    .line 3
    const-string v0, "textLayout"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lz1/Q;->d()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, LSb/U0;->b:Lz0/t0;

    .line 17
    .line 18
    invoke-interface {v1, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p1, Lz1/Q;->b:Lz1/s;

    .line 22
    .line 23
    iget p1, p1, Lz1/s;->f:I

    .line 24
    .line 25
    iget v0, p0, LSb/U0;->a:I

    .line 26
    .line 27
    if-ne p1, v0, :cond_0

    .line 28
    .line 29
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    iget-object p0, p0, LSb/U0;->c:Lz0/r0;

    .line 42
    .line 43
    invoke-interface {p0, v0}, Lz0/r0;->f(I)V

    .line 44
    .line 45
    .line 46
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0
.end method
