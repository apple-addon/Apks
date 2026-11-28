.class public final Lׅ/ij1;
.super Lׅ/e5;
.source "_"


# instance fields
.field public P:Z

.field public final synthetic р:Lcom/maxmpz/widget/player/RoundKnob;


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/player/RoundKnob;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ij1;->р:Lcom/maxmpz/widget/player/RoundKnob;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final P(D)V
    .locals 10

    .line 1
    sget-boolean v0, Lcom/maxmpz/widget/player/RoundKnob;->g0:Z

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ij1;->р:Lcom/maxmpz/widget/player/RoundKnob;

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v7, 0x0

    .line 7
    const/4 v8, 0x0

    .line 8
    const/4 v9, 0x0

    .line 9
    move-wide v4, p1

    .line 10
    move-wide v2, p1

    .line 11
    invoke-virtual/range {v1 .. v9}, Lcom/maxmpz/widget/player/RoundKnob;->e(DDZZZZ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final А(Z)V
    .locals 9

    .line 1
    iget-wide v1, p0, Lׅ/e5;->X:D

    .line 2
    .line 3
    iget-boolean v5, p0, Lׅ/ij1;->P:Z

    .line 4
    .line 5
    sget-boolean p1, Lcom/maxmpz/widget/player/RoundKnob;->g0:Z

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/ij1;->р:Lcom/maxmpz/widget/player/RoundKnob;

    .line 8
    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v7, 0x1

    .line 11
    const/4 v8, 0x0

    .line 12
    move-wide v3, v1

    .line 13
    invoke-virtual/range {v0 .. v8}, Lcom/maxmpz/widget/player/RoundKnob;->e(DDZZZZ)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
