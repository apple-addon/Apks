.class public final Landroidx/paging/T$d$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/paging/T$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Landroidx/paging/T$d$a;->a:I

    .line 6
    .line 7
    iput v0, p0, Landroidx/paging/T$d$a;->b:I

    .line 8
    .line 9
    iput v0, p0, Landroidx/paging/T$d$a;->c:I

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Landroidx/paging/T$d$a;->d:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a()Landroidx/paging/T$d;
    .locals 4

    .line 1
    iget v0, p0, Landroidx/paging/T$d$a;->b:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Landroidx/paging/T$d$a;->a:I

    .line 6
    .line 7
    iput v0, p0, Landroidx/paging/T$d$a;->b:I

    .line 8
    .line 9
    :cond_0
    iget v0, p0, Landroidx/paging/T$d$a;->c:I

    .line 10
    .line 11
    if-gez v0, :cond_1

    .line 12
    .line 13
    iget v0, p0, Landroidx/paging/T$d$a;->a:I

    .line 14
    .line 15
    mul-int/lit8 v0, v0, 0x3

    .line 16
    .line 17
    iput v0, p0, Landroidx/paging/T$d$a;->c:I

    .line 18
    .line 19
    :cond_1
    iget-boolean v0, p0, Landroidx/paging/T$d$a;->d:Z

    .line 20
    .line 21
    if-nez v0, :cond_3

    .line 22
    .line 23
    iget v1, p0, Landroidx/paging/T$d$a;->b:I

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 29
    .line 30
    const-string v0, "Placeholders and prefetch are the only ways to trigger loading of more data in the PagedList, so either placeholders must be enabled, or prefetch distance must be > 0."

    .line 31
    .line 32
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0

    .line 36
    :cond_3
    :goto_0
    new-instance v1, Landroidx/paging/T$d;

    .line 37
    .line 38
    iget v2, p0, Landroidx/paging/T$d$a;->a:I

    .line 39
    .line 40
    iget v3, p0, Landroidx/paging/T$d$a;->b:I

    .line 41
    .line 42
    iget p0, p0, Landroidx/paging/T$d$a;->c:I

    .line 43
    .line 44
    invoke-direct {v1, v2, v3, p0, v0}, Landroidx/paging/T$d;-><init>(IIIZ)V

    .line 45
    .line 46
    .line 47
    return-object v1
.end method

.method public final b(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p1, v0, :cond_0

    .line 3
    .line 4
    iput p1, p0, Landroidx/paging/T$d$a;->a:I

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 8
    .line 9
    const-string p1, "Page size must be a positive number"

    .line 10
    .line 11
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    throw p0
.end method
