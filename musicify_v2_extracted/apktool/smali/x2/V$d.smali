.class public Lx2/V$d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx2/V;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public final a:Lx2/V;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, Lx2/V;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lx2/V;-><init>(Lx2/V;)V

    invoke-direct {p0, v0}, Lx2/V$d;-><init>(Lx2/V;)V

    return-void
.end method

.method public constructor <init>(Lx2/V;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lx2/V$d;->a:Lx2/V;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    return-void
.end method

.method public b()Lx2/V;
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public c(Ln2/b;)V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public d(Ln2/b;)V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public e(Ln2/b;)V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public f(Ln2/b;)V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public g(Ln2/b;)V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method
