.class public final synthetic LS/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LS/W;

.field public final synthetic b:LS/a0;


# direct methods
.method public synthetic constructor <init>(LS/W;LS/a0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS/U;->a:LS/W;

    .line 5
    .line 6
    iput-object p2, p0, LS/U;->b:LS/a0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lm1/y0;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LS/U;->b:LS/a0;

    .line 6
    .line 7
    invoke-interface {v0, p1}, LS/Y;->d(Lm1/y0;)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-interface {v0, p1}, LS/Y;->a(Lm1/y0;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    move v0, v1

    .line 18
    :goto_0
    invoke-static {v1, v0}, LF/h;->a(II)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    new-instance v2, LF/h;

    .line 23
    .line 24
    invoke-direct {v2, v0, v1}, LF/h;-><init>(J)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, LS/U;->a:LS/W;

    .line 28
    .line 29
    iput-object v2, p0, LS/W;->f:LF/h;

    .line 30
    .line 31
    iput-object p1, p0, LS/W;->c:Lm1/y0;

    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
