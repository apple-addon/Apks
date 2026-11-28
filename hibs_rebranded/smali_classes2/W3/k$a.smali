.class public final LW3/k$a;
.super LW3/k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LW3/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LW3/k;-><init>()V

    return-void
.end method

.method public constructor <init>(LG3/E;LG3/C;LW3/r;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, LW3/k;-><init>(LG3/E;LG3/C;LW3/r;)V

    return-void
.end method

.method public constructor <init>(LW3/k$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LW3/k;-><init>(LW3/k;)V

    return-void
.end method


# virtual methods
.method public V0()LW3/k;
    .locals 1

    .line 1
    new-instance v0, LW3/k$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LW3/k$a;-><init>(LW3/k$a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic W0(LG3/C;LW3/r;)LW3/k;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LW3/k$a;->f1(LG3/C;LW3/r;)LW3/k$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public f1(LG3/C;LW3/r;)LW3/k$a;
    .locals 1

    .line 1
    new-instance v0, LW3/k$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LW3/k$a;-><init>(LG3/E;LG3/C;LW3/r;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
