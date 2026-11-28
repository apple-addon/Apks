.class public final Lbd/p;
.super LRc/N;
.source "SourceFile"


# static fields
.field public static final c:Lbd/p;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lbd/p;

    .line 2
    .line 3
    invoke-direct {v0}, Lbd/p;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lbd/p;->c:Lbd/p;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LRc/N;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public H1(Ljc/g;Ljava/lang/Runnable;)V
    .locals 2
    .param p1    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    sget-object p1, Lbd/d;->i:Lbd/d;

    .line 2
    .line 3
    sget-object v0, Lbd/o;->j:Lbd/l;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p1, p2, v0, v1}, Lbd/i;->t2(Ljava/lang/Runnable;Lbd/l;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public J1(Ljc/g;Ljava/lang/Runnable;)V
    .locals 2
    .param p1    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LRc/H0;
    .end annotation

    .line 1
    sget-object p1, Lbd/d;->i:Lbd/d;

    .line 2
    .line 3
    sget-object v0, Lbd/o;->j:Lbd/l;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {p1, p2, v0, v1}, Lbd/i;->t2(Ljava/lang/Runnable;Lbd/l;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public V1(I)LRc/N;
    .locals 1
    .annotation build LRc/B0;
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {p1}, LZc/v;->a(I)V

    .line 2
    .line 3
    .line 4
    sget v0, Lbd/o;->d:I

    .line 5
    .line 6
    if-lt p1, v0, :cond_0

    .line 7
    .line 8
    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, LRc/N;->V1(I)LRc/N;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
