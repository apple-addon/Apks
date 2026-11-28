.class public final Lg0/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Li0/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg0/b$a;,
        Lg0/b$b;
    }
.end annotation


# instance fields
.field public final a:Landroid/view/View;

.field public final b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lg0/v;",
            "Lg0/v;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lm1/A;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LK/Q0;

.field public final e:LM0/t;

.field public final f:LM0/s;

.field public final g:LY9/i;

.field public h:Landroid/view/ActionMode;

.field public i:LJ4/g4;

.field public j:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Landroid/view/View;Loi/l;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Loi/l<",
            "-",
            "Lg0/v;",
            "+",
            "Lg0/v;",
            ">;",
            "Loi/a<",
            "+",
            "Lm1/A;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/b;->a:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lg0/b;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lg0/b;->c:Loi/a;

    .line 9
    .line 10
    new-instance p1, LK/Q0;

    .line 11
    .line 12
    invoke-direct {p1}, LK/Q0;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lg0/b;->d:LK/Q0;

    .line 16
    .line 17
    new-instance p1, LM0/t;

    .line 18
    .line 19
    new-instance p2, Lbi/d;

    .line 20
    .line 21
    const/4 p3, 0x5

    .line 22
    invoke-direct {p2, p0, p3}, Lbi/d;-><init>(Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p1, p2}, LM0/t;-><init>(Loi/l;)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lg0/b;->e:LM0/t;

    .line 29
    .line 30
    new-instance p1, LM0/s;

    .line 31
    .line 32
    const/16 p2, 0xb

    .line 33
    .line 34
    invoke-direct {p1, p0, p2}, LM0/s;-><init>(Ljava/lang/Object;I)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lg0/b;->f:LM0/s;

    .line 38
    .line 39
    new-instance p1, LY9/i;

    .line 40
    .line 41
    const/16 p2, 0x9

    .line 42
    .line 43
    invoke-direct {p1, p0, p2}, LY9/i;-><init>(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lg0/b;->g:LY9/i;

    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public final a(Li0/h;Lgi/i;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Lg0/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lg0/c;-><init>(Lg0/b;Li0/h;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    sget-object p1, LK/O0;->Default:LK/O0;

    .line 8
    .line 9
    iget-object p0, p0, Lg0/b;->d:LK/Q0;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    new-instance v2, LK/R0;

    .line 15
    .line 16
    invoke-direct {v2, p1, p0, v0, v1}, LK/R0;-><init>(LK/O0;LK/Q0;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v2, p2}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 24
    .line 25
    if-ne p0, p1, :cond_0

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
