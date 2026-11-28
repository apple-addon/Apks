.class public final Lxh/Q;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lxh/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxh/o<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lxh/W<",
            "TT;>;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LO1/c;

.field public final d:Ljava/util/LinkedHashSet;

.field public final e:Lz0/A0;

.field public final f:Lz0/A0;


# direct methods
.method public constructor <init>(Lxh/o;Loi/l;LO1/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lxh/o<",
            "TT;>;",
            "Loi/l<",
            "-",
            "Lxh/W<",
            "TT;>;",
            "Lkotlin/Unit;",
            ">;",
            "LO1/c;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "draggableState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "defineValues"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "density"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lxh/Q;->a:Lxh/o;

    .line 20
    .line 21
    iput-object p2, p0, Lxh/Q;->b:Loi/l;

    .line 22
    .line 23
    iput-object p3, p0, Lxh/Q;->c:LO1/c;

    .line 24
    .line 25
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lxh/Q;->d:Ljava/util/LinkedHashSet;

    .line 31
    .line 32
    new-instance p1, Lz0/A0;

    .line 33
    .line 34
    const p2, 0x7fffffff

    .line 35
    .line 36
    .line 37
    invoke-direct {p1, p2}, Lz0/A0;-><init>(I)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lxh/Q;->e:Lz0/A0;

    .line 41
    .line 42
    new-instance p1, Lz0/A0;

    .line 43
    .line 44
    invoke-direct {p1, p2}, Lz0/A0;-><init>(I)V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lxh/Q;->f:Lz0/A0;

    .line 48
    .line 49
    new-instance p1, Lxh/Q$a;

    .line 50
    .line 51
    invoke-direct {p1, p0}, Lxh/Q$a;-><init>(Lxh/Q;)V

    .line 52
    .line 53
    .line 54
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public static a(Lxh/Q;Lcom/apple/android/music/ui/modal/u0;Lgi/i;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lxh/Q;->a:Lxh/o;

    .line 2
    .line 3
    iget-object v0, v0, Lxh/o;->k:Lz0/z0;

    .line 4
    .line 5
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object p0, p0, Lxh/Q;->a:Lxh/o;

    .line 10
    .line 11
    invoke-static {p0, p1, v0, p2}, Lcom/google/android/gms/internal/measurement/h0;->c(Lxh/o;Ljava/lang/Object;FLgi/i;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 16
    .line 17
    if-ne p0, p1, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method


# virtual methods
.method public final b()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lxh/Q;->a:Lxh/o;

    .line 2
    .line 3
    iget-object p0, p0, Lxh/o;->g:Lz0/C0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
