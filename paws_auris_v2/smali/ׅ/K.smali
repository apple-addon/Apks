.class public final Lׅ/K;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:F

.field public B:Z

.field public А:Z

.field public В:[I

.field public Х:I

.field public х:F


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    new-array v0, v0, [I

    .line 6
    .line 7
    iput-object v0, p0, Lׅ/K;->В:[I

    .line 8
    .line 9
    const/high16 v0, -0x40800000    # -1.0f

    .line 10
    .line 11
    iput v0, p0, Lׅ/K;->х:F

    .line 12
    .line 13
    return-void
.end method
