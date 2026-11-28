.class public final LH/L0$j;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/L0;-><init>(LI/C0;LI/C0$a;LI/C0$a;LI/C0$a;LH/M0;LH/O0;Loi/a;LH/T0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LI/C0$b<",
        "LH/m0;",
        ">;",
        "LI/E<",
        "LO1/j;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LH/L0;


# direct methods
.method public constructor <init>(LH/L0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/L0$j;->a:LH/L0;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LI/C0$b;

    .line 2
    .line 3
    sget-object v0, LH/m0;->PreEnter:LH/m0;

    .line 4
    .line 5
    sget-object v1, LH/m0;->Visible:LH/m0;

    .line 6
    .line 7
    invoke-interface {p1, v0, v1}, LI/C0$b;->d(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object p0, p0, LH/L0$j;->a:LH/L0;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, LH/L0;->U:LH/M0;

    .line 16
    .line 17
    invoke-virtual {p0}, LH/M0;->a()LH/f1;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iget-object p0, p0, LH/f1;->b:LH/c1;

    .line 22
    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    iget-object p0, p0, LH/c1;->b:LI/E;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    sget-object p0, LH/p0;->c:LI/l0;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    sget-object v0, LH/m0;->PostExit:LH/m0;

    .line 32
    .line 33
    invoke-interface {p1, v1, v0}, LI/C0$b;->d(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    iget-object p0, p0, LH/L0;->V:LH/O0;

    .line 40
    .line 41
    invoke-virtual {p0}, LH/O0;->a()LH/f1;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    iget-object p0, p0, LH/f1;->b:LH/c1;

    .line 46
    .line 47
    if-eqz p0, :cond_2

    .line 48
    .line 49
    iget-object p0, p0, LH/c1;->b:LI/E;

    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_2
    sget-object p0, LH/p0;->c:LI/l0;

    .line 53
    .line 54
    return-object p0

    .line 55
    :cond_3
    sget-object p0, LH/p0;->c:LI/l0;

    .line 56
    .line 57
    return-object p0
.end method
