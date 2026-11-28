.class public final Lׅ/bw1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public B:I

.field public А:Z

.field public final В:Ljava/lang/ref/WeakReference;


# direct methods
.method public constructor <init>(ILׅ/hf;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    invoke-direct {v0, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/bw1;->В:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    iput p1, p0, Lׅ/bw1;->B:I

    .line 12
    .line 13
    return-void
.end method
