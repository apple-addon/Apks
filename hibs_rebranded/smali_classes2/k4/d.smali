.class public Lk4/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk4/c;


# static fields
.field public static final b:F = 0.5f


# instance fields
.field public final a:F


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/high16 v0, 0x3f000000    # 0.5f

    .line 2
    invoke-direct {p0, v0}, Lk4/d;-><init>(F)V

    return-void
.end method

.method public constructor <init>(F)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lk4/d;->a:F

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)[Landroid/animation/Animator;
    .locals 7

    .line 1
    iget v0, p0, Lk4/d;->a:F

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v3, v2, [F

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    aput v0, v3, v4

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    aput v1, v3, v0

    .line 13
    .line 14
    const-string v5, "scaleX"

    .line 15
    .line 16
    invoke-static {p1, v5, v3}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iget v5, p0, Lk4/d;->a:F

    .line 21
    .line 22
    new-array v6, v2, [F

    .line 23
    .line 24
    aput v5, v6, v4

    .line 25
    .line 26
    aput v1, v6, v0

    .line 27
    .line 28
    const-string v1, "scaleY"

    .line 29
    .line 30
    invoke-static {p1, v1, v6}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-array v1, v2, [Landroid/animation/ObjectAnimator;

    .line 35
    .line 36
    aput-object v3, v1, v4

    .line 37
    .line 38
    aput-object p1, v1, v0

    .line 39
    .line 40
    return-object v1
.end method
