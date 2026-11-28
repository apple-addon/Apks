.class public final LR1/b$j;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR1/b;-><init>(Landroid/content/Context;Lz0/x;ILh1/b;Landroid/view/View;Lo1/q0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Lm1/A;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LR1/s;

.field public final synthetic b:Lo1/E;


# direct methods
.method public constructor <init>(LR1/s;Lo1/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR1/b$j;->a:LR1/s;

    .line 2
    .line 3
    iput-object p2, p0, LR1/b$j;->b:Lo1/E;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Lm1/A;

    .line 2
    .line 3
    iget-object v0, p0, LR1/b$j;->a:LR1/s;

    .line 4
    .line 5
    iget-object p0, p0, LR1/b$j;->b:Lo1/E;

    .line 6
    .line 7
    invoke-static {v0, p0}, LR1/d;->a(LR1/s;Lo1/E;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, v0, LR1/b;->c:Lo1/q0;

    .line 11
    .line 12
    invoke-interface {p0}, Lo1/q0;->e()V

    .line 13
    .line 14
    .line 15
    iget-object p0, v0, LR1/b;->H:[I

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    aget v2, p0, v1

    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    aget v4, p0, v3

    .line 22
    .line 23
    invoke-virtual {v0}, LR1/b;->getView()Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-virtual {v5, p0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 28
    .line 29
    .line 30
    iget-wide v5, v0, LR1/b;->L:J

    .line 31
    .line 32
    invoke-interface {p1}, Lm1/A;->a()J

    .line 33
    .line 34
    .line 35
    move-result-wide v7

    .line 36
    iput-wide v7, v0, LR1/b;->L:J

    .line 37
    .line 38
    iget-object p1, v0, LR1/b;->M:Lx2/V;

    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    aget v1, p0, v1

    .line 43
    .line 44
    if-ne v2, v1, :cond_0

    .line 45
    .line 46
    aget p0, p0, v3

    .line 47
    .line 48
    if-ne v4, p0, :cond_0

    .line 49
    .line 50
    invoke-static {v5, v6, v7, v8}, LO1/l;->b(JJ)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-nez p0, :cond_1

    .line 55
    .line 56
    :cond_0
    invoke-virtual {v0, p1}, LR1/b;->h(Lx2/V;)Lx2/V;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {p0}, Lx2/V;->g()Landroid/view/WindowInsets;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    if-eqz p0, :cond_1

    .line 65
    .line 66
    invoke-virtual {v0}, LR1/b;->getView()Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1, p0}, Landroid/view/View;->dispatchApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 71
    .line 72
    .line 73
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0
.end method
