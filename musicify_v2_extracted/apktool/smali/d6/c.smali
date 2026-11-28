.class public final Ld6/c;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "coil.intercept.EngineInterceptor"
    f = "EngineInterceptor.kt"
    l = {
        0x7e,
        0x82,
        0x94
    }
    m = "execute"
.end annotation


# instance fields
.field public a:Ld6/a;

.field public b:Li6/g;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Lkotlin/jvm/internal/F;

.field public f:Lkotlin/jvm/internal/F;

.field public g:Lkotlin/jvm/internal/F;

.field public h:Lkotlin/jvm/internal/F;

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ld6/a;

.field public l:I


# direct methods
.method public constructor <init>(Ld6/a;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld6/c;->k:Ld6/a;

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
    .locals 6

    .line 1
    iput-object p1, p0, Ld6/c;->j:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Ld6/c;->l:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Ld6/c;->l:I

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    iget-object v0, p0, Ld6/c;->k:Ld6/a;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    move-object v5, p0

    .line 17
    invoke-static/range {v0 .. v5}, Ld6/a;->c(Ld6/a;Li6/g;Ljava/lang/Object;Li6/k;LX5/c;Lgi/c;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
