.class public final LK2/e0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Ljava/lang/Throwable;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LK2/F;

.field public final synthetic b:LK2/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK2/g0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LK2/G;


# direct methods
.method public constructor <init>(LK2/F;LK2/g0;LK2/G;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/e0;->a:LK2/F;

    .line 2
    .line 3
    iput-object p2, p0, LK2/e0;->b:LK2/g0;

    .line 4
    .line 5
    iput-object p3, p0, LK2/e0;->c:LK2/G;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object v0, p0, LK2/e0;->a:LK2/F;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LK2/F;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LK2/e0;->b:LK2/g0;

    .line 9
    .line 10
    iget-object v1, v0, LK2/g0;->c:LPj/c;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {v1, p1, v2}, LPj/c;->h(Ljava/lang/Throwable;Z)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v1, v0, LK2/g0;->c:LPj/c;

    .line 17
    .line 18
    invoke-virtual {v1}, LPj/c;->B()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, LPj/l;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    iget-object v2, p0, LK2/e0;->c:LK2/G;

    .line 29
    .line 30
    invoke-virtual {v2, v1, p1}, LK2/G;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v1, 0x0

    .line 37
    :goto_0
    if-nez v1, :cond_0

    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method
