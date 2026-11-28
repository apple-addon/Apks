.class public final synthetic Ll0/a1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Ll0/b1;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ll0/b1;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/a1;->a:Ll0/b1;

    .line 5
    .line 6
    iput p2, p0, Ll0/a1;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Ll0/a1;->a:Ll0/b1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget p0, p0, Ll0/a1;->b:I

    .line 7
    .line 8
    const/4 v1, 0x6

    .line 9
    if-ne p0, v1, :cond_0

    .line 10
    .line 11
    sget-object p0, Lp1/o0;->i:Lz0/E1;

    .line 12
    .line 13
    invoke-static {v0, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LT0/o;

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-interface {p0, v0}, LT0/o;->d(I)Z

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v1, 0x5

    .line 25
    if-ne p0, v1, :cond_1

    .line 26
    .line 27
    sget-object p0, Lp1/o0;->i:Lz0/E1;

    .line 28
    .line 29
    invoke-static {v0, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, LT0/o;

    .line 34
    .line 35
    const/4 v0, 0x2

    .line 36
    invoke-interface {p0, v0}, LT0/o;->d(I)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v1, 0x7

    .line 41
    if-ne p0, v1, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0}, Ll0/b1;->x2()Lp1/a1;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-interface {p0}, Lp1/a1;->b()V

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_0
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 51
    .line 52
    return-object p0
.end method
