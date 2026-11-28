.class public final Lׅ/we2;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Lcom/google/android/gms/cast/framework/CastOptions;

.field public final B:Ljava/lang/String;

.field public final А:Lׅ/sh2;

.field public final В:Landroid/content/Context;

.field public final х:Lׅ/qh2;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/google/android/gms/cast/framework/CastOptions;Lׅ/qh2;)V
    .locals 4

    .line 1
    iget-object v0, p2, Lcom/google/android/gms/cast/framework/CastOptions;->A:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p2, Lcom/google/android/gms/cast/framework/CastOptions;->B:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {v1}, Lׅ/tt0;->A(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p2, Lcom/google/android/gms/cast/framework/CastOptions;->A:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    new-instance v2, Lׅ/ka1;

    .line 31
    .line 32
    const/16 v3, 0x1b

    .line 33
    .line 34
    invoke-direct {v2, v1, v3, v0}, Lׅ/ka1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v2}, Lׅ/ka1;->С(Lׅ/ka1;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 42
    .line 43
    .line 44
    new-instance v1, Lׅ/sh2;

    .line 45
    .line 46
    invoke-direct {v1, p0}, Lׅ/sh2;-><init>(Lׅ/we2;)V

    .line 47
    .line 48
    .line 49
    iput-object v1, p0, Lׅ/we2;->А:Lׅ/sh2;

    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, Lׅ/we2;->В:Landroid/content/Context;

    .line 56
    .line 57
    invoke-static {v0}, Lׅ/vp0;->y(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Lׅ/we2;->B:Ljava/lang/String;

    .line 61
    .line 62
    iput-object p2, p0, Lׅ/we2;->A:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 63
    .line 64
    iput-object p3, p0, Lׅ/we2;->х:Lׅ/qh2;

    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 68
    .line 69
    const-string p2, "namespaces cannot be null"

    .line 70
    .line 71
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p1

    .line 75
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 76
    .line 77
    const-string p2, "applicationId cannot be null"

    .line 78
    .line 79
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p1
.end method
