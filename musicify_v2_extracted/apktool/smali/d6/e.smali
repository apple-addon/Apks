.class public final Ld6/e;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "coil.intercept.EngineInterceptor"
    f = "EngineInterceptor.kt"
    l = {
        0xa9
    }
    m = "fetch"
.end annotation


# instance fields
.field public a:Ld6/a;

.field public b:LX5/b;

.field public c:Li6/g;

.field public d:Ljava/lang/Object;

.field public e:Li6/k;

.field public f:LX5/c;

.field public g:Lc6/h;

.field public h:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ld6/a;

.field public l:I


# direct methods
.method public constructor <init>(Ld6/a;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld6/e;->k:Ld6/a;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iput-object p1, p0, Ld6/e;->j:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Ld6/e;->l:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Ld6/e;->l:I

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    iget-object v0, p0, Ld6/e;->k:Ld6/a;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v6, p0

    .line 18
    invoke-virtual/range {v0 .. v6}, Ld6/a;->d(LX5/b;Li6/g;Ljava/lang/Object;Li6/k;LX5/c;Lgi/c;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
