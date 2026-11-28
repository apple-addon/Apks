.class public Ls9/e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls9/e;->m()Ljava/util/ArrayList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ls9/e;


# direct methods
.method public constructor <init>(Ls9/e;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls9/e$a;->b:Ls9/e;

    .line 2
    .line 3
    iput p2, p0, Ls9/e$a;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ls9/e$a;->b:Ls9/e;

    .line 2
    .line 3
    iget-object v0, v0, Ls9/e;->h:[I

    .line 4
    .line 5
    iget v1, p0, Ls9/e$a;->a:I

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    aput p1, v0, v1

    .line 18
    .line 19
    iget-object p1, p0, Ls9/e$a;->b:Ls9/e;

    .line 20
    .line 21
    invoke-virtual {p1}, Lr9/b;->n()V

    .line 22
    .line 23
    .line 24
    return-void
.end method
