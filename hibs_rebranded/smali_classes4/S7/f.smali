.class public final LS7/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS7/f$d;,
        LS7/f$c;,
        LS7/f$b;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/res/Resources;

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:LZ7/a;

.field public final g:Ljava/util/concurrent/Executor;

.field public final h:Ljava/util/concurrent/Executor;

.field public final i:Z

.field public final j:Z

.field public final k:I

.field public final l:I

.field public final m:LT7/g;

.field public final n:LQ7/c;

.field public final o:LM7/a;

.field public final p:Lcom/nostra13/universalimageloader/core/download/b;

.field public final q:LV7/b;

.field public final r:LS7/c;

.field public final s:Lcom/nostra13/universalimageloader/core/download/b;

.field public final t:Lcom/nostra13/universalimageloader/core/download/b;


# direct methods
.method public constructor <init>(LS7/f$b;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, LS7/f$b;->a(LS7/f$b;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    iput-object v0, p0, LS7/f;->a:Landroid/content/res/Resources;

    .line 4
    invoke-static {p1}, LS7/f$b;->b(LS7/f$b;)I

    move-result v0

    iput v0, p0, LS7/f;->b:I

    .line 5
    invoke-static {p1}, LS7/f$b;->l(LS7/f$b;)I

    move-result v0

    iput v0, p0, LS7/f;->c:I

    .line 6
    invoke-static {p1}, LS7/f$b;->m(LS7/f$b;)I

    move-result v0

    iput v0, p0, LS7/f;->d:I

    .line 7
    invoke-static {p1}, LS7/f$b;->n(LS7/f$b;)I

    move-result v0

    iput v0, p0, LS7/f;->e:I

    .line 8
    invoke-static {p1}, LS7/f$b;->o(LS7/f$b;)LZ7/a;

    move-result-object v0

    iput-object v0, p0, LS7/f;->f:LZ7/a;

    .line 9
    invoke-static {p1}, LS7/f$b;->p(LS7/f$b;)Ljava/util/concurrent/Executor;

    move-result-object v0

    iput-object v0, p0, LS7/f;->g:Ljava/util/concurrent/Executor;

    .line 10
    invoke-static {p1}, LS7/f$b;->q(LS7/f$b;)Ljava/util/concurrent/Executor;

    move-result-object v0

    iput-object v0, p0, LS7/f;->h:Ljava/util/concurrent/Executor;

    .line 11
    invoke-static {p1}, LS7/f$b;->r(LS7/f$b;)I

    move-result v0

    iput v0, p0, LS7/f;->k:I

    .line 12
    invoke-static {p1}, LS7/f$b;->s(LS7/f$b;)I

    move-result v0

    iput v0, p0, LS7/f;->l:I

    .line 13
    invoke-static {p1}, LS7/f$b;->c(LS7/f$b;)LT7/g;

    move-result-object v0

    iput-object v0, p0, LS7/f;->m:LT7/g;

    .line 14
    invoke-static {p1}, LS7/f$b;->d(LS7/f$b;)LM7/a;

    move-result-object v0

    iput-object v0, p0, LS7/f;->o:LM7/a;

    .line 15
    invoke-static {p1}, LS7/f$b;->e(LS7/f$b;)LQ7/c;

    move-result-object v0

    iput-object v0, p0, LS7/f;->n:LQ7/c;

    .line 16
    invoke-static {p1}, LS7/f$b;->f(LS7/f$b;)LS7/c;

    move-result-object v0

    iput-object v0, p0, LS7/f;->r:LS7/c;

    .line 17
    invoke-static {p1}, LS7/f$b;->g(LS7/f$b;)Lcom/nostra13/universalimageloader/core/download/b;

    move-result-object v0

    iput-object v0, p0, LS7/f;->p:Lcom/nostra13/universalimageloader/core/download/b;

    .line 18
    invoke-static {p1}, LS7/f$b;->h(LS7/f$b;)LV7/b;

    move-result-object v1

    iput-object v1, p0, LS7/f;->q:LV7/b;

    .line 19
    invoke-static {p1}, LS7/f$b;->i(LS7/f$b;)Z

    move-result v1

    iput-boolean v1, p0, LS7/f;->i:Z

    .line 20
    invoke-static {p1}, LS7/f$b;->j(LS7/f$b;)Z

    move-result v1

    iput-boolean v1, p0, LS7/f;->j:Z

    .line 21
    new-instance v1, LS7/f$c;

    invoke-direct {v1, v0}, LS7/f$c;-><init>(Lcom/nostra13/universalimageloader/core/download/b;)V

    iput-object v1, p0, LS7/f;->s:Lcom/nostra13/universalimageloader/core/download/b;

    .line 22
    new-instance v1, LS7/f$d;

    invoke-direct {v1, v0}, LS7/f$d;-><init>(Lcom/nostra13/universalimageloader/core/download/b;)V

    iput-object v1, p0, LS7/f;->t:Lcom/nostra13/universalimageloader/core/download/b;

    .line 23
    invoke-static {p1}, LS7/f$b;->k(LS7/f$b;)Z

    move-result p1

    invoke-static {p1}, La8/d;->j(Z)V

    return-void
.end method

.method public synthetic constructor <init>(LS7/f$b;LS7/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LS7/f;-><init>(LS7/f$b;)V

    return-void
.end method

.method public static a(Landroid/content/Context;)LS7/f;
    .locals 1

    .line 1
    new-instance v0, LS7/f$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LS7/f$b;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LS7/f$b;->t()LS7/f;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public b()LT7/e;
    .locals 3

    .line 1
    iget-object v0, p0, LS7/f;->a:Landroid/content/res/Resources;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, LS7/f;->b:I

    .line 8
    .line 9
    if-gtz v1, :cond_0

    .line 10
    .line 11
    iget v1, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 12
    .line 13
    :cond_0
    iget v2, p0, LS7/f;->c:I

    .line 14
    .line 15
    if-gtz v2, :cond_1

    .line 16
    .line 17
    iget v2, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 18
    .line 19
    :cond_1
    new-instance v0, LT7/e;

    .line 20
    .line 21
    invoke-direct {v0, v1, v2}, LT7/e;-><init>(II)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method
