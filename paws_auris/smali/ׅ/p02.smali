.class public final Lׅ/p02;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Z

.field public final B:Lׅ/fl;

.field public А:F

.field public final В:Landroid/text/TextPaint;

.field public Х:Lׅ/j02;

.field public final х:Ljava/lang/ref/WeakReference;


# direct methods
.method public constructor <init>(Lׅ/jl;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/text/TextPaint;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, v1}, Landroid/text/TextPaint;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/p02;->В:Landroid/text/TextPaint;

    .line 11
    .line 12
    new-instance v0, Lׅ/fl;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-direct {v0, v2, p0}, Lׅ/fl;-><init>(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lׅ/p02;->B:Lׅ/fl;

    .line 19
    .line 20
    iput-boolean v1, p0, Lׅ/p02;->A:Z

    .line 21
    .line 22
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lׅ/p02;->х:Ljava/lang/ref/WeakReference;

    .line 29
    .line 30
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 31
    .line 32
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lׅ/p02;->х:Ljava/lang/ref/WeakReference;

    .line 36
    .line 37
    return-void
.end method
