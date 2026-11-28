.class public final Lh0/g;
.super Lo1/m;
.source "MusicApp"

# interfaces
.implements Lo1/h;
.implements Lo1/t;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh0/g$b;
    }
.end annotation


# instance fields
.field public Q:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "-",
            "LU0/c;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final T:Lz0/C0;


# direct methods
.method public constructor <init>(Loi/p;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "LU0/c;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lo1/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh0/g;->Q:Loi/p;

    .line 5
    .line 6
    sget-object p1, Lz0/v0;->a:Lz0/v0;

    .line 7
    .line 8
    new-instance v0, Lz0/C0;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1, p1}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lh0/g;->T:Lz0/C0;

    .line 15
    .line 16
    new-instance p1, Lh0/g$a;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lh0/g$a;-><init>(Lh0/g;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1}, Li1/M;->a(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Li1/T;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 26
    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final m(Lo1/d0;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lh0/g;->T:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
