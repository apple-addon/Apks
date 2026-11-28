.class public final Landroidx/lifecycle/P$a$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/P$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/lifecycle/u$a;

.field public final synthetic b:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "LNj/r0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LNj/G;

.field public final synthetic d:Landroidx/lifecycle/u$a;

.field public final synthetic e:LNj/l;

.field public final synthetic f:LZj/c;

.field public final synthetic g:Lgi/i;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/u$a;Lkotlin/jvm/internal/F;LNj/G;Landroidx/lifecycle/u$a;LNj/l;LZj/c;Loi/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/lifecycle/P$a$a$a;->a:Landroidx/lifecycle/u$a;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/lifecycle/P$a$a$a;->b:Lkotlin/jvm/internal/F;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/lifecycle/P$a$a$a;->c:LNj/G;

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/lifecycle/P$a$a$a;->d:Landroidx/lifecycle/u$a;

    .line 11
    .line 12
    iput-object p5, p0, Landroidx/lifecycle/P$a$a$a;->e:LNj/l;

    .line 13
    .line 14
    iput-object p6, p0, Landroidx/lifecycle/P$a$a$a;->f:LZj/c;

    .line 15
    .line 16
    check-cast p7, Lgi/i;

    .line 17
    .line 18
    iput-object p7, p0, Landroidx/lifecycle/P$a$a$a;->g:Lgi/i;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 3

    .line 1
    iget-object p1, p0, Landroidx/lifecycle/P$a$a$a;->b:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/lifecycle/P$a$a$a;->a:Landroidx/lifecycle/u$a;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-ne p2, v0, :cond_0

    .line 7
    .line 8
    new-instance p2, Landroidx/lifecycle/P$a$a$a$a;

    .line 9
    .line 10
    iget-object v0, p0, Landroidx/lifecycle/P$a$a$a;->f:LZj/c;

    .line 11
    .line 12
    iget-object v2, p0, Landroidx/lifecycle/P$a$a$a;->g:Lgi/i;

    .line 13
    .line 14
    invoke-direct {p2, v0, v2, v1}, Landroidx/lifecycle/P$a$a$a$a;-><init>(LZj/c;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    iget-object p0, p0, Landroidx/lifecycle/P$a$a$a;->c:LNj/G;

    .line 19
    .line 20
    invoke-static {p0, v1, v1, p2, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    iput-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget-object v0, p0, Landroidx/lifecycle/P$a$a$a;->d:Landroidx/lifecycle/u$a;

    .line 28
    .line 29
    if-ne p2, v0, :cond_2

    .line 30
    .line 31
    iget-object v0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, LNj/r0;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    iput-object v1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 41
    .line 42
    :cond_2
    sget-object p1, Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;

    .line 43
    .line 44
    if-ne p2, p1, :cond_3

    .line 45
    .line 46
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    iget-object p0, p0, Landroidx/lifecycle/P$a$a$a;->e:LNj/l;

    .line 49
    .line 50
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    return-void
.end method
