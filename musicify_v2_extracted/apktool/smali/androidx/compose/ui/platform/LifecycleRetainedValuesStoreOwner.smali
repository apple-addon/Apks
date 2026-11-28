.class public final Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$a;,
        Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u0001:\u0002\u000f\u0010B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\n\u0010\u0003R \u0010\r\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u000c0\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner;",
        "Landroidx/lifecycle/b0;",
        "<init>",
        "()V",
        "",
        "viewId",
        "Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;",
        "getOrCreateRetainedValuesStoreEntry",
        "(I)Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;",
        "",
        "onCleared",
        "LF/B;",
        "LF/H;",
        "scopes",
        "LF/B;",
        "b",
        "a",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final scopes:LF/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/B<",
            "LF/H<",
            "Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LF/l;->a:LF/B;

    .line 5
    .line 6
    new-instance v0, LF/B;

    .line 7
    .line 8
    invoke-direct {v0}, LF/B;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner;->scopes:LF/B;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final getOrCreateRetainedValuesStoreEntry(I)Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;
    .locals 5

    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner;->scopes:LF/B;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LF/k;->b(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, LF/H;

    .line 11
    .line 12
    invoke-direct {v0, v1}, LF/H;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, LF/B;->i(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    check-cast v0, LF/H;

    .line 19
    .line 20
    iget-object p0, v0, LF/P;->a:[Ljava/lang/Object;

    .line 21
    .line 22
    iget p1, v0, LF/P;->b:I

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    :goto_0
    if-ge v2, p1, :cond_2

    .line 26
    .line 27
    aget-object v3, p0, v2

    .line 28
    .line 29
    move-object v4, v3

    .line 30
    check-cast v4, Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;

    .line 31
    .line 32
    iget-boolean v4, v4, Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;->c:Z

    .line 33
    .line 34
    if-nez v4, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 v3, 0x0

    .line 41
    :goto_1
    check-cast v3, Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;

    .line 42
    .line 43
    if-nez v3, :cond_3

    .line 44
    .line 45
    new-instance v3, Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;

    .line 46
    .line 47
    invoke-direct {v3}, Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v3}, LF/H;->g(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    iput-boolean v1, v3, Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;->c:Z

    .line 54
    .line 55
    return-object v3
.end method

.method public onCleared()V
    .locals 15

    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner;->scopes:LF/B;

    .line 2
    .line 3
    iget-object v0, p0, LF/k;->b:[I

    .line 4
    .line 5
    iget-object v1, p0, LF/k;->c:[Ljava/lang/Object;

    .line 6
    .line 7
    iget-object p0, p0, LF/k;->a:[J

    .line 8
    .line 9
    array-length v2, p0

    .line 10
    add-int/lit8 v2, v2, -0x2

    .line 11
    .line 12
    if-ltz v2, :cond_4

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    move v4, v3

    .line 16
    :goto_0
    aget-wide v5, p0, v4

    .line 17
    .line 18
    not-long v7, v5

    .line 19
    const/4 v9, 0x7

    .line 20
    shl-long/2addr v7, v9

    .line 21
    and-long/2addr v7, v5

    .line 22
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    and-long/2addr v7, v9

    .line 28
    cmp-long v7, v7, v9

    .line 29
    .line 30
    if-eqz v7, :cond_3

    .line 31
    .line 32
    sub-int v7, v4, v2

    .line 33
    .line 34
    not-int v7, v7

    .line 35
    ushr-int/lit8 v7, v7, 0x1f

    .line 36
    .line 37
    const/16 v8, 0x8

    .line 38
    .line 39
    rsub-int/lit8 v7, v7, 0x8

    .line 40
    .line 41
    move v9, v3

    .line 42
    :goto_1
    if-ge v9, v7, :cond_2

    .line 43
    .line 44
    const-wide/16 v10, 0xff

    .line 45
    .line 46
    and-long/2addr v10, v5

    .line 47
    const-wide/16 v12, 0x80

    .line 48
    .line 49
    cmp-long v10, v10, v12

    .line 50
    .line 51
    if-gez v10, :cond_1

    .line 52
    .line 53
    shl-int/lit8 v10, v4, 0x3

    .line 54
    .line 55
    add-int/2addr v10, v9

    .line 56
    aget v11, v0, v10

    .line 57
    .line 58
    aget-object v10, v1, v10

    .line 59
    .line 60
    check-cast v10, LF/H;

    .line 61
    .line 62
    iget-object v11, v10, LF/P;->a:[Ljava/lang/Object;

    .line 63
    .line 64
    iget v10, v10, LF/P;->b:I

    .line 65
    .line 66
    move v12, v3

    .line 67
    :goto_2
    if-ge v12, v10, :cond_1

    .line 68
    .line 69
    aget-object v13, v11, v12

    .line 70
    .line 71
    check-cast v13, Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;

    .line 72
    .line 73
    iget-object v14, v13, Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;->d:Lz0/f;

    .line 74
    .line 75
    if-eqz v14, :cond_0

    .line 76
    .line 77
    invoke-interface {v14}, Lz0/f;->cancel()V

    .line 78
    .line 79
    .line 80
    :cond_0
    const/4 v14, 0x0

    .line 81
    iput-object v14, v13, Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;->d:Lz0/f;

    .line 82
    .line 83
    iget-object v13, v13, Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;->a:LCk/q0;

    .line 84
    .line 85
    iget-object v13, v13, LCk/q0;->a:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v13, LJ0/d;

    .line 88
    .line 89
    const/4 v14, 0x1

    .line 90
    iput-boolean v14, v13, LJ0/d;->b:Z

    .line 91
    .line 92
    iput-boolean v3, v13, LJ0/d;->a:Z

    .line 93
    .line 94
    invoke-virtual {v13}, LJ0/d;->a()V

    .line 95
    .line 96
    .line 97
    add-int/lit8 v12, v12, 0x1

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_1
    shr-long/2addr v5, v8

    .line 101
    add-int/lit8 v9, v9, 0x1

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_2
    if-ne v7, v8, :cond_4

    .line 105
    .line 106
    :cond_3
    if-eq v4, v2, :cond_4

    .line 107
    .line 108
    add-int/lit8 v4, v4, 0x1

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_4
    return-void
.end method
