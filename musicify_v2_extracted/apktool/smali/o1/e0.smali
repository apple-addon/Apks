.class public final Lo1/e0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "LV0/x;",
        "LY0/e;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lo1/d0;

.field public final synthetic b:Lcom/apple/android/music/common/o0;


# direct methods
.method public constructor <init>(Lo1/d0;Lcom/apple/android/music/common/o0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo1/e0;->a:Lo1/d0;

    .line 2
    .line 3
    iput-object p2, p0, Lo1/e0;->b:Lcom/apple/android/music/common/o0;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LV0/x;

    .line 2
    .line 3
    check-cast p2, LY0/e;

    .line 4
    .line 5
    iget-object v0, p0, Lo1/e0;->a:Lo1/d0;

    .line 6
    .line 7
    iget-object v1, v0, Lo1/d0;->M:Lo1/E;

    .line 8
    .line 9
    invoke-virtual {v1}, Lo1/E;->h()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iput-object p1, v0, Lo1/d0;->m0:LV0/x;

    .line 16
    .line 17
    iput-object p2, v0, Lo1/d0;->l0:LY0/e;

    .line 18
    .line 19
    iget-object p1, v0, Lo1/d0;->M:Lo1/E;

    .line 20
    .line 21
    invoke-static {p1}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1}, Lo1/q0;->getSnapshotObserver()Lo1/A0;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    sget-object p2, Lo1/d0;->t0:Lo1/d0$c;

    .line 30
    .line 31
    iget-object p1, p1, Lo1/A0;->a:LM0/t;

    .line 32
    .line 33
    iget-object p0, p0, Lo1/e0;->b:Lcom/apple/android/music/common/o0;

    .line 34
    .line 35
    invoke-virtual {p1, v0, p2, p0}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 36
    .line 37
    .line 38
    const/4 p0, 0x0

    .line 39
    iput-boolean p0, v0, Lo1/d0;->p0:Z

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 p0, 0x1

    .line 43
    iput-boolean p0, v0, Lo1/d0;->p0:Z

    .line 44
    .line 45
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0
.end method
