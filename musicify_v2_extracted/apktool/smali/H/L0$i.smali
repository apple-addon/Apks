.class public final LH/L0$i;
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
        "LO1/l;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LH/L0;


# direct methods
.method public constructor <init>(LH/L0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/L0$i;->a:LH/L0;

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
    .locals 3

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
    const/4 v2, 0x0

    .line 12
    iget-object p0, p0, LH/L0$i;->a:LH/L0;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, LH/L0;->U:LH/M0;

    .line 17
    .line 18
    invoke-virtual {p0}, LH/M0;->a()LH/f1;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    iget-object p0, p0, LH/f1;->c:LH/X;

    .line 23
    .line 24
    if-eqz p0, :cond_2

    .line 25
    .line 26
    iget-object v2, p0, LH/X;->c:LI/E;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget-object v0, LH/m0;->PostExit:LH/m0;

    .line 30
    .line 31
    invoke-interface {p1, v1, v0}, LI/C0$b;->d(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    iget-object p0, p0, LH/L0;->V:LH/O0;

    .line 38
    .line 39
    invoke-virtual {p0}, LH/O0;->a()LH/f1;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    iget-object p0, p0, LH/f1;->c:LH/X;

    .line 44
    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    iget-object v2, p0, LH/X;->c:LI/E;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    sget-object v2, LH/p0;->d:LI/l0;

    .line 51
    .line 52
    :cond_2
    :goto_0
    if-nez v2, :cond_3

    .line 53
    .line 54
    sget-object p0, LH/p0;->d:LI/l0;

    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_3
    return-object v2
.end method
