.class public final Landroidx/work/impl/utils/g;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a([I[I)Landroidx/work/impl/utils/h;
    .locals 7

    .line 1
    new-instance v0, Landroidx/work/impl/utils/h;

    .line 2
    .line 3
    new-instance v1, Landroid/net/NetworkRequest$Builder;

    .line 4
    .line 5
    invoke-direct {v1}, Landroid/net/NetworkRequest$Builder;-><init>()V

    .line 6
    .line 7
    .line 8
    array-length v2, p0

    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    if-ge v4, v2, :cond_0

    .line 12
    .line 13
    aget v5, p0, v4

    .line 14
    .line 15
    :try_start_0
    invoke-virtual {v1, v5}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :catch_0
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    sget v6, Landroidx/work/impl/utils/h;->b:I

    .line 24
    .line 25
    sget v6, Landroidx/work/impl/utils/h;->b:I

    .line 26
    .line 27
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget-object v2, Landroidx/work/impl/utils/i;->a:[I

    .line 34
    .line 35
    move v4, v3

    .line 36
    :goto_2
    const/4 v5, 0x3

    .line 37
    if-ge v4, v5, :cond_2

    .line 38
    .line 39
    aget v5, v2, v4

    .line 40
    .line 41
    invoke-static {v5, p0}, Lbi/n;->M(I[I)Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-nez v6, :cond_1

    .line 46
    .line 47
    :try_start_1
    invoke-virtual {v1, v5}, Landroid/net/NetworkRequest$Builder;->removeCapability(I)Landroid/net/NetworkRequest$Builder;
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 48
    .line 49
    .line 50
    goto :goto_3

    .line 51
    :catch_1
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    sget v6, Landroidx/work/impl/utils/h;->b:I

    .line 56
    .line 57
    sget v6, Landroidx/work/impl/utils/h;->b:I

    .line 58
    .line 59
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    :cond_1
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_2
    array-length p0, p1

    .line 66
    :goto_4
    if-ge v3, p0, :cond_3

    .line 67
    .line 68
    aget v2, p1, v3

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Landroid/net/NetworkRequest$Builder;->addTransportType(I)Landroid/net/NetworkRequest$Builder;

    .line 71
    .line 72
    .line 73
    add-int/lit8 v3, v3, 0x1

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_3
    invoke-virtual {v1}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    const-string p1, "build(...)"

    .line 81
    .line 82
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-direct {v0, p0}, Landroidx/work/impl/utils/h;-><init>(Landroid/net/NetworkRequest;)V

    .line 86
    .line 87
    .line 88
    return-object v0
.end method
