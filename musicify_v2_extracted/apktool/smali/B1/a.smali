.class public final LB1/a;
.super Landroid/text/SegmentFinder;
.source "MusicApp"


# instance fields
.field public final synthetic a:LB1/e;


# direct methods
.method public constructor <init>(LB1/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB1/a;->a:LB1/e;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/text/SegmentFinder;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final nextEndBoundary(I)I
    .locals 0

    .line 1
    iget-object p0, p0, LB1/a;->a:LB1/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LB1/e;->c(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final nextStartBoundary(I)I
    .locals 0

    .line 1
    iget-object p0, p0, LB1/a;->a:LB1/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LB1/e;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final previousEndBoundary(I)I
    .locals 0

    .line 1
    iget-object p0, p0, LB1/a;->a:LB1/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LB1/e;->d(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final previousStartBoundary(I)I
    .locals 0

    .line 1
    iget-object p0, p0, LB1/a;->a:LB1/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LB1/e;->b(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
