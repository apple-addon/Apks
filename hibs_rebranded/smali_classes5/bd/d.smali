.class public final Lbd/d;
.super Lbd/i;
.source "SourceFile"


# static fields
.field public static final i:Lbd/d;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lbd/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lbd/d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lbd/d;->i:Lbd/d;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    sget v1, Lbd/o;->c:I

    .line 2
    .line 3
    sget v2, Lbd/o;->d:I

    .line 4
    .line 5
    sget-wide v3, Lbd/o;->e:J

    .line 6
    .line 7
    sget-object v5, Lbd/o;->a:Ljava/lang/String;

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    invoke-direct/range {v0 .. v5}, Lbd/i;-><init>(IIJLjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final F2()V
    .locals 0

    .line 1
    invoke-super {p0}, Lbd/i;->close()V

    .line 2
    .line 3
    .line 4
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
    sget v0, Lbd/o;->c:I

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

.method public close()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Dispatchers.Default cannot be closed"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "Dispatchers.Default"

    .line 2
    .line 3
    return-object v0
.end method
