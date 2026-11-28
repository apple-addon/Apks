.class public final Lm1/J0;
.super Lm1/y0$a;
.source "MusicApp"


# instance fields
.field public final b:I

.field public final c:LO1/n;

.field public final d:F

.field public final e:F


# direct methods
.method public constructor <init>(ILO1/n;FF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lm1/y0$a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lm1/J0;->b:I

    .line 5
    .line 6
    iput-object p2, p0, Lm1/J0;->c:LO1/n;

    .line 7
    .line 8
    iput p3, p0, Lm1/J0;->d:F

    .line 9
    .line 10
    iput p4, p0, Lm1/J0;->e:F

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final f()LO1/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/J0;->c:LO1/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, Lm1/J0;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final getDensity()F
    .locals 0

    .line 1
    iget p0, p0, Lm1/J0;->d:F

    .line 2
    .line 3
    return p0
.end method

.method public final y1()F
    .locals 0

    .line 1
    iget p0, p0, Lm1/J0;->e:F

    .line 2
    .line 3
    return p0
.end method
