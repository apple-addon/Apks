.class public final Lh0/g$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Li0/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh0/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:J

.field public final synthetic b:Lh0/g;


# direct methods
.method public constructor <init>(Lh0/g;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh0/g$b;->b:Lh0/g;

    .line 5
    .line 6
    iput-wide p2, p0, Lh0/g$b;->a:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final I(Lm1/A;)LU0/d;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lh0/g$b;->N(Lm1/A;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    invoke-static {p0, p1, v0, v1}, LL0/a;->e(JJ)LU0/d;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final N(Lm1/A;)J
    .locals 3

    .line 1
    iget-object v0, p0, Lh0/g$b;->b:Lh0/g;

    .line 2
    .line 3
    iget-object v0, v0, Lh0/g;->T:Lz0/C0;

    .line 4
    .line 5
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lm1/A;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-wide v1, p0, Lh0/g$b;->a:J

    .line 14
    .line 15
    invoke-interface {p1, v0, v1, v2}, Lm1/A;->q(Lm1/A;J)J

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    return-wide p0

    .line 20
    :cond_0
    const-string p0, "Tried to open context menu before the anchor was placed."

    .line 21
    .line 22
    invoke-static {p0}, LR/d;->d(Ljava/lang/String;)Ljava/lang/Void;

    .line 23
    .line 24
    .line 25
    new-instance p0, Lai/h;

    .line 26
    .line 27
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 28
    .line 29
    .line 30
    throw p0
.end method

.method public final Y()Le0/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lh0/g$b;->b:Lh0/g;

    .line 2
    .line 3
    invoke-static {p0}, Lh0/j;->a(Lo1/j;)Le0/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
