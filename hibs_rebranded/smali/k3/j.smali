.class public Lk3/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI2/n$d;
.implements Lcom/bumptech/glide/request/target/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk3/j$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LI2/n$d<",
        "TT;>;",
        "Lcom/bumptech/glide/request/target/k;"
    }
.end annotation


# instance fields
.field public a:[I

.field public b:Lk3/j$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p0, p1}, Lk3/j;->b(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;II)[I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)[I"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lk3/j;->a:[I

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    array-length p2, p1

    .line 8
    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([II)[I

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public b(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lk3/j;->a:[I

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lk3/j;->b:Lk3/j$a;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Lk3/j$a;

    .line 11
    .line 12
    invoke-direct {v0, p1, p0}, Lk3/j$a;-><init>(Landroid/view/View;Lcom/bumptech/glide/request/target/k;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lk3/j;->b:Lk3/j$a;

    .line 16
    .line 17
    :cond_1
    :goto_0
    return-void
.end method

.method public c(II)V
    .locals 0

    .line 1
    filled-new-array {p1, p2}, [I

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lk3/j;->a:[I

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Lk3/j;->b:Lk3/j$a;

    .line 9
    .line 10
    return-void
.end method
