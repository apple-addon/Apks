.class public final Lz0/S0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz0/S0$a;
    }
.end annotation


# instance fields
.field public a:Lz0/T0;

.field public b:I

.field public c:Lz0/a;

.field public d:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public e:I

.field public f:LF/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/G<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public g:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Lz0/N<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz0/T0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/S0;->a:Lz0/T0;

    .line 5
    .line 6
    return-void
.end method

.method public static a(Lz0/N;LF/K;)Z
    .locals 2

    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lz0/N;->b()Lz0/t1;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-object v0, Lz0/G1;->a:Lz0/G1;

    .line 13
    .line 14
    :cond_0
    invoke-interface {p0}, Lz0/N;->t()Lz0/M$a;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object v1, v1, Lz0/M$a;->f:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-virtual {p1, p0}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {v0, v1, p0}, Lz0/t1;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    xor-int/lit8 p0, p0, 0x1

    .line 29
    .line 30
    return p0
.end method


# virtual methods
.method public final b()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lz0/S0;->a:Lz0/T0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object p0, p0, Lz0/S0;->c:Lz0/a;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lz0/a;->a()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move p0, v1

    .line 16
    :goto_0
    if-eqz p0, :cond_1

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_1
    return v1
.end method

.method public final c(Ljava/lang/Object;)Lz0/c0;
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/S0;->a:Lz0/T0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0, p0, p1}, Lz0/T0;->i(Lz0/S0;Ljava/lang/Object;)Lz0/c0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object p0

    .line 13
    :cond_1
    :goto_0
    sget-object p0, Lz0/c0;->IGNORED:Lz0/c0;

    .line 14
    .line 15
    return-object p0
.end method

.method public final d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/S0;->a:Lz0/T0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lz0/T0;->d()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lz0/S0;->a:Lz0/T0;

    .line 10
    .line 11
    iput-object v0, p0, Lz0/S0;->f:LF/G;

    .line 12
    .line 13
    iput-object v0, p0, Lz0/S0;->g:LF/K;

    .line 14
    .line 15
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 16
    .line 17
    return-void
.end method

.method public final e(Z)V
    .locals 1

    .line 1
    iget v0, p0, Lz0/S0;->b:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    or-int/lit8 p1, v0, 0x20

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    and-int/lit8 p1, v0, -0x21

    .line 9
    .line 10
    :goto_0
    iput p1, p0, Lz0/S0;->b:I

    .line 11
    .line 12
    return-void
.end method

.method public final invalidate()V
    .locals 2

    .line 1
    iget-object v0, p0, Lz0/S0;->a:Lz0/T0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, p0, v1}, Lz0/T0;->i(Lz0/S0;Ljava/lang/Object;)Lz0/c0;

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method
