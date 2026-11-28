.class public final Lf7/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final a:Lf7/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf7/k<",
            "*>;"
        }
    .end annotation
.end field

.field public final b:Lf7/k$b;


# direct methods
.method public constructor <init>(Lf7/k;Lf7/k$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf7/k<",
            "*>;",
            "Lf7/k$b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf7/p;->a:Lf7/k;

    .line 5
    .line 6
    iput-object p2, p0, Lf7/p;->b:Lf7/k$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lf7/p;->b:Lf7/k$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    iget-object v1, p0, Lf7/p;->a:Lf7/k;

    .line 8
    .line 9
    invoke-interface {v0, v1, p1}, Lf7/k$b;->a(Lf7/k;Landroid/view/View;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method
