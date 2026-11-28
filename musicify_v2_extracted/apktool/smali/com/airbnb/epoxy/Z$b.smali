.class public final Lcom/airbnb/epoxy/Z$b;
.super Lcom/airbnb/epoxy/Z$a;
.source "MusicApp"

# interfaces
.implements Ljava/util/ListIterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/airbnb/epoxy/Z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/Z$a;",
        "Ljava/util/ListIterator<",
        "Lcom/airbnb/epoxy/w<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/airbnb/epoxy/Z;


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/Z;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/airbnb/epoxy/Z$b;->e:Lcom/airbnb/epoxy/Z;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/airbnb/epoxy/Z$a;-><init>(Lcom/airbnb/epoxy/Z;)V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final add(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/airbnb/epoxy/Z$b;->e:Lcom/airbnb/epoxy/Z;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/airbnb/epoxy/Z$a;->a()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget v1, p0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Lcom/airbnb/epoxy/Z;->P(ILcom/airbnb/epoxy/w;)V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v1, v1, 0x1

    .line 14
    .line 15
    iput v1, p0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 16
    .line 17
    const/4 p1, -0x1

    .line 18
    iput p1, p0, Lcom/airbnb/epoxy/Z$a;->b:I

    .line 19
    .line 20
    invoke-static {v0}, Lcom/airbnb/epoxy/Z;->I(Lcom/airbnb/epoxy/Z;)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iput p1, p0, Lcom/airbnb/epoxy/Z$a;->c:I
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 28
    .line 29
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p0
.end method

.method public final hasPrevious()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final nextIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public final previous()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/Z$a;->a()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 5
    .line 6
    add-int/lit8 v0, v0, -0x1

    .line 7
    .line 8
    if-ltz v0, :cond_0

    .line 9
    .line 10
    iput v0, p0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 11
    .line 12
    iput v0, p0, Lcom/airbnb/epoxy/Z$a;->b:I

    .line 13
    .line 14
    iget-object p0, p0, Lcom/airbnb/epoxy/Z$b;->e:Lcom/airbnb/epoxy/Z;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Lcom/airbnb/epoxy/w;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 24
    .line 25
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 26
    .line 27
    .line 28
    throw p0
.end method

.method public final previousIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 2
    .line 3
    add-int/lit8 p0, p0, -0x1

    .line 4
    .line 5
    return p0
.end method

.method public final set(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    iget v0, p0, Lcom/airbnb/epoxy/Z$a;->b:I

    .line 4
    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/airbnb/epoxy/Z$a;->a()V

    .line 8
    .line 9
    .line 10
    :try_start_0
    iget-object v0, p0, Lcom/airbnb/epoxy/Z$b;->e:Lcom/airbnb/epoxy/Z;

    .line 11
    .line 12
    iget p0, p0, Lcom/airbnb/epoxy/Z$a;->b:I

    .line 13
    .line 14
    invoke-virtual {v0, p0, p1}, Lcom/airbnb/epoxy/Z;->U(ILcom/airbnb/epoxy/w;)Lcom/airbnb/epoxy/w;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 19
    .line 20
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p0
.end method
