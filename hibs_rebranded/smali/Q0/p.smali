.class public LQ0/p;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LQ0/e;

.field public final b:I

.field public final c:[B

.field public final d:Z


# direct methods
.method public constructor <init>(LQ0/e;I[BZ)V
    .locals 0
    .param p1    # LQ0/e;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # [B
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ0/p;->a:LQ0/e;

    .line 5
    .line 6
    iput p2, p0, LQ0/p;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LQ0/p;->c:[B

    .line 9
    .line 10
    iput-boolean p4, p0, LQ0/p;->d:Z

    .line 11
    .line 12
    return-void
.end method
