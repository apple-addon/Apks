.class public final Lm1/M0$e;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm1/M0;-><init>(Lm1/O0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lo1/E;",
        "Lm1/M0;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lm1/M0;


# direct methods
.method public constructor <init>(Lm1/M0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm1/M0$e;->a:Lm1/M0;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lo1/E;

    .line 2
    .line 3
    check-cast p2, Lm1/M0;

    .line 4
    .line 5
    iget-object p2, p1, Lo1/E;->k0:Lm1/P;

    .line 6
    .line 7
    iget-object p0, p0, Lm1/M0$e;->a:Lm1/M0;

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    new-instance p2, Lm1/P;

    .line 12
    .line 13
    iget-object v0, p0, Lm1/M0;->a:Lm1/O0;

    .line 14
    .line 15
    invoke-direct {p2, p1, v0}, Lm1/P;-><init>(Lo1/E;Lm1/O0;)V

    .line 16
    .line 17
    .line 18
    iput-object p2, p1, Lo1/E;->k0:Lm1/P;

    .line 19
    .line 20
    :cond_0
    iput-object p2, p0, Lm1/M0;->b:Lm1/P;

    .line 21
    .line 22
    invoke-virtual {p0}, Lm1/M0;->a()Lm1/P;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lm1/P;->i()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lm1/M0;->a()Lm1/P;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object p2, p1, Lm1/P;->c:Lm1/O0;

    .line 34
    .line 35
    iget-object p0, p0, Lm1/M0;->a:Lm1/O0;

    .line 36
    .line 37
    if-eq p2, p0, :cond_1

    .line 38
    .line 39
    iput-object p0, p1, Lm1/P;->c:Lm1/O0;

    .line 40
    .line 41
    const/4 p0, 0x0

    .line 42
    invoke-virtual {p1, p0}, Lm1/P;->j(Z)V

    .line 43
    .line 44
    .line 45
    const/4 p2, 0x7

    .line 46
    iget-object p1, p1, Lm1/P;->a:Lo1/E;

    .line 47
    .line 48
    invoke-static {p1, p0, p2}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 49
    .line 50
    .line 51
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0
.end method
