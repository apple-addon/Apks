.class public final synthetic LJ4/M0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements Lp5/c$c;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/M0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lp5/c$b;)Lp5/c;
    .locals 6

    .line 1
    iget-object p0, p0, LJ4/M0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    check-cast v1, Landroid/content/Context;

    .line 5
    .line 6
    const-string p0, "callback"

    .line 7
    .line 8
    iget-object v3, p1, Lp5/c$b;->c:Lp5/c$a;

    .line 9
    .line 10
    invoke-static {v3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v2, p1, Lp5/c$b;->b:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    new-instance v0, Lq5/e;

    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    move v5, v4

    .line 27
    invoke-direct/range {v0 .. v5}, Lq5/e;-><init>(Landroid/content/Context;Ljava/lang/String;Lp5/c$a;ZZ)V

    .line 28
    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    const-string p1, "Must set a non-null database name to a configuration that uses the no backup directory."

    .line 34
    .line 35
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/M0;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/m4;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/m4;->r:LB3/c;

    .line 8
    .line 9
    iget-object p0, p0, LB3/c;->a:LUf/l0;

    .line 10
    .line 11
    invoke-interface {p1, p0}, Lz3/F$c;->onCues(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
