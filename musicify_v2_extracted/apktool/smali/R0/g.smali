.class public final LR0/g;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LR0/h;",
        "Lo1/K0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LR0/d;

.field public final synthetic b:LR0/h;

.field public final synthetic c:Lkotlin/jvm/internal/B;


# direct methods
.method public constructor <init>(LR0/d;LR0/h;Lkotlin/jvm/internal/B;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR0/g;->a:LR0/d;

    .line 2
    .line 3
    iput-object p2, p0, LR0/g;->b:LR0/h;

    .line 4
    .line 5
    iput-object p3, p0, LR0/g;->c:Lkotlin/jvm/internal/B;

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
    .locals 4

    .line 1
    check-cast p1, LR0/h;

    .line 2
    .line 3
    iget-boolean v0, p1, LO0/i$c;->H:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p0, Lo1/K0;->SkipSubtreeAndContinueTraversal:Lo1/K0;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object v0, p1, LR0/h;->T:LR0/k;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const-string v0, "DragAndDropTarget self reference must be null at the start of a drag and drop session"

    .line 16
    .line 17
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    iget-object v0, p1, LR0/h;->L:Loi/l;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v1, p0, LR0/g;->a:LR0/d;

    .line 25
    .line 26
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, LR0/k;

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    const/4 v0, 0x0

    .line 34
    :goto_1
    iput-object v0, p1, LR0/h;->T:LR0/k;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    const/4 v2, 0x1

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    move v0, v2

    .line 41
    goto :goto_2

    .line 42
    :cond_3
    move v0, v1

    .line 43
    :goto_2
    if-eqz v0, :cond_4

    .line 44
    .line 45
    iget-object v3, p0, LR0/g;->b:LR0/h;

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    invoke-static {v3}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-interface {v3}, Lo1/q0;->getDragAndDropManager()LR0/e;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-interface {v3, p1}, LR0/e;->a(LR0/h;)V

    .line 59
    .line 60
    .line 61
    :cond_4
    iget-object p0, p0, LR0/g;->c:Lkotlin/jvm/internal/B;

    .line 62
    .line 63
    iget-boolean p1, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 64
    .line 65
    if-nez p1, :cond_5

    .line 66
    .line 67
    if-eqz v0, :cond_6

    .line 68
    .line 69
    :cond_5
    move v1, v2

    .line 70
    :cond_6
    iput-boolean v1, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 71
    .line 72
    sget-object p0, Lo1/K0;->ContinueTraversal:Lo1/K0;

    .line 73
    .line 74
    return-object p0
.end method
