.class public final LHi/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Ldj/f;",
        "Ljava/util/Collection<",
        "+",
        "LEi/a0;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LHi/z$a;


# direct methods
.method public constructor <init>(LHi/z$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LHi/v;->a:LHi/z$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ldj/f;

    .line 2
    .line 3
    iget-object p0, p0, LHi/v;->a:LHi/z$a;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LHi/z$a;->i()Lnj/l;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, LMi/c;->FOR_NON_TRACKED_SCOPE:LMi/c;

    .line 12
    .line 13
    invoke-interface {v0, p1, v1}, Lnj/l;->f(Ldj/f;LMi/a;)Ljava/util/Collection;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, p1, v0}, LHi/z$a;->j(Ldj/f;Ljava/util/Collection;)Ljava/util/LinkedHashSet;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    const/16 p0, 0x8

    .line 26
    .line 27
    invoke-static {p0}, LHi/z$a;->h(I)V

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    throw p0
.end method
