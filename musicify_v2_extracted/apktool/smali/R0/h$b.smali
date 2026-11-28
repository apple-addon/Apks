.class public final LR0/h$b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR0/h;->A0(LR0/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Lkotlin/jvm/internal/F;

.field public final synthetic b:LR0/h;

.field public final synthetic c:LR0/d;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;LR0/h;LR0/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR0/h$b;->a:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iput-object p2, p0, LR0/h$b;->b:LR0/h;

    .line 4
    .line 5
    iput-object p3, p0, LR0/h$b;->c:LR0/d;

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
    check-cast p1, Lo1/L0;

    .line 2
    .line 3
    move-object v0, p1

    .line 4
    check-cast v0, LR0/h;

    .line 5
    .line 6
    iget-object v1, p0, LR0/h$b;->b:LR0/h;

    .line 7
    .line 8
    invoke-static {v1}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Lo1/q0;->getDragAndDropManager()LR0/e;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1, v0}, LR0/e;->b(LR0/h;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, LR0/h$b;->c:LR0/d;

    .line 23
    .line 24
    invoke-static {v1}, LH1/a;->k(LR0/d;)J

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    invoke-static {v0, v1, v2}, LR0/j;->a(LR0/h;J)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iget-object p0, p0, LR0/h$b;->a:Lkotlin/jvm/internal/F;

    .line 35
    .line 36
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 37
    .line 38
    sget-object p0, Lo1/K0;->CancelTraversal:Lo1/K0;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_0
    sget-object p0, Lo1/K0;->ContinueTraversal:Lo1/K0;

    .line 42
    .line 43
    return-object p0
.end method
