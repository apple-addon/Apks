.class public final synthetic Lz0/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LH0/o;

.field public final synthetic b:Lz0/o1;


# direct methods
.method public synthetic constructor <init>(LH0/o;Lz0/o1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/t;->a:LH0/o;

    .line 5
    .line 6
    iput-object p2, p0, Lz0/t;->b:Lz0/o1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    instance-of v0, p2, Lz0/j;

    .line 8
    .line 9
    iget-object v1, p0, Lz0/t;->a:LH0/o;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    check-cast p2, Lz0/j;

    .line 14
    .line 15
    iget-object p0, v1, LH0/o;->f:LB0/c;

    .line 16
    .line 17
    invoke-virtual {p0, p2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    instance-of v0, p2, Lz0/g1;

    .line 22
    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    instance-of v0, p2, Lz0/d1;

    .line 26
    .line 27
    iget-object p0, p0, Lz0/t;->b:Lz0/o1;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-static {p0, p1, p2}, Lz0/u;->e(Lz0/o1;ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    check-cast p2, Lz0/d1;

    .line 35
    .line 36
    invoke-virtual {v1, p2}, LH0/o;->e(Lz0/d1;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    instance-of v0, p2, Lz0/S0;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    invoke-static {p0, p1, p2}, Lz0/u;->e(Lz0/o1;ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    check-cast p2, Lz0/S0;

    .line 48
    .line 49
    invoke-virtual {p2}, Lz0/S0;->d()V

    .line 50
    .line 51
    .line 52
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0
.end method
