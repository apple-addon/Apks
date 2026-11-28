.class public LH4/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:F

.field public b:F

.field public c:F

.field public d:F


# direct methods
.method public constructor <init>(FFFF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LH4/g;->a:F

    .line 5
    .line 6
    iput p2, p0, LH4/g;->b:F

    .line 7
    .line 8
    iput p3, p0, LH4/g;->c:F

    .line 9
    .line 10
    iput p4, p0, LH4/g;->d:F

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a(F)F
    .locals 2

    .line 1
    iget v0, p0, LH4/g;->d:F

    .line 2
    .line 3
    mul-float v0, v0, p1

    .line 4
    .line 5
    iget v1, p0, LH4/g;->c:F

    .line 6
    .line 7
    add-float/2addr v0, v1

    .line 8
    mul-float v0, v0, p1

    .line 9
    .line 10
    iget v1, p0, LH4/g;->b:F

    .line 11
    .line 12
    add-float/2addr v0, v1

    .line 13
    mul-float v0, v0, p1

    .line 14
    .line 15
    iget p1, p0, LH4/g;->a:F

    .line 16
    .line 17
    add-float/2addr v0, p1

    .line 18
    return v0
.end method
