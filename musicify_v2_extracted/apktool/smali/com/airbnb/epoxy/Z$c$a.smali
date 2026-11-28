.class public final Lcom/airbnb/epoxy/Z$c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/ListIterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/airbnb/epoxy/Z$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/ListIterator<",
        "Lcom/airbnb/epoxy/w<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final a:Lcom/airbnb/epoxy/Z$c;

.field public final b:Lcom/airbnb/epoxy/Z$b;

.field public final c:I

.field public d:I


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/Z$b;Lcom/airbnb/epoxy/Z$c;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/airbnb/epoxy/Z$c$a;->b:Lcom/airbnb/epoxy/Z$b;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/airbnb/epoxy/Z$c$a;->a:Lcom/airbnb/epoxy/Z$c;

    .line 7
    .line 8
    iput p3, p0, Lcom/airbnb/epoxy/Z$c$a;->c:I

    .line 9
    .line 10
    add-int/2addr p3, p4

    .line 11
    iput p3, p0, Lcom/airbnb/epoxy/Z$c$a;->d:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final add(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/airbnb/epoxy/Z$c$a;->b:Lcom/airbnb/epoxy/Z$b;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/Z$b;->add(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/airbnb/epoxy/Z$c$a;->a:Lcom/airbnb/epoxy/Z$c;

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p1, v0}, Lcom/airbnb/epoxy/Z$c;->d(Z)V

    .line 12
    .line 13
    .line 14
    iget p1, p0, Lcom/airbnb/epoxy/Z$c$a;->d:I

    .line 15
    .line 16
    add-int/2addr p1, v0

    .line 17
    iput p1, p0, Lcom/airbnb/epoxy/Z$c$a;->d:I

    .line 18
    .line 19
    return-void
.end method

.method public final hasNext()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/Z$c$a;->b:Lcom/airbnb/epoxy/Z$b;

    .line 2
    .line 3
    iget v0, v0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 4
    .line 5
    iget p0, p0, Lcom/airbnb/epoxy/Z$c$a;->d:I

    .line 6
    .line 7
    if-ge v0, p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public final hasPrevious()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/Z$c$a;->b:Lcom/airbnb/epoxy/Z$b;

    .line 2
    .line 3
    iget v0, v0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    sub-int/2addr v0, v1

    .line 7
    iget p0, p0, Lcom/airbnb/epoxy/Z$c$a;->c:I

    .line 8
    .line 9
    if-lt v0, p0, :cond_0

    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public final next()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/Z$c$a;->b:Lcom/airbnb/epoxy/Z$b;

    .line 2
    .line 3
    iget v1, v0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 4
    .line 5
    iget p0, p0, Lcom/airbnb/epoxy/Z$c$a;->d:I

    .line 6
    .line 7
    if-ge v1, p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/airbnb/epoxy/Z$a;->next()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lcom/airbnb/epoxy/w;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 17
    .line 18
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public final nextIndex()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/Z$c$a;->b:Lcom/airbnb/epoxy/Z$b;

    .line 2
    .line 3
    iget v0, v0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 4
    .line 5
    iget p0, p0, Lcom/airbnb/epoxy/Z$c$a;->c:I

    .line 6
    .line 7
    sub-int/2addr v0, p0

    .line 8
    return v0
.end method

.method public final previous()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/Z$c$a;->b:Lcom/airbnb/epoxy/Z$b;

    .line 2
    .line 3
    iget v1, v0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 6
    .line 7
    iget p0, p0, Lcom/airbnb/epoxy/Z$c$a;->c:I

    .line 8
    .line 9
    if-lt v1, p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/airbnb/epoxy/Z$b;->previous()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/airbnb/epoxy/w;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 19
    .line 20
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p0
.end method

.method public final previousIndex()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/Z$c$a;->b:Lcom/airbnb/epoxy/Z$b;

    .line 2
    .line 3
    iget v0, v0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 4
    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    iget p0, p0, Lcom/airbnb/epoxy/Z$c$a;->c:I

    .line 8
    .line 9
    if-lt v0, p0, :cond_0

    .line 10
    .line 11
    sub-int/2addr v0, p0

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 p0, -0x1

    .line 14
    return p0
.end method

.method public final remove()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/Z$c$a;->b:Lcom/airbnb/epoxy/Z$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/airbnb/epoxy/Z$a;->remove()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/airbnb/epoxy/Z$c$a;->a:Lcom/airbnb/epoxy/Z$c;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/Z$c;->d(Z)V

    .line 10
    .line 11
    .line 12
    iget v0, p0, Lcom/airbnb/epoxy/Z$c$a;->d:I

    .line 13
    .line 14
    add-int/lit8 v0, v0, -0x1

    .line 15
    .line 16
    iput v0, p0, Lcom/airbnb/epoxy/Z$c$a;->d:I

    .line 17
    .line 18
    return-void
.end method

.method public final set(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/airbnb/epoxy/Z$c$a;->b:Lcom/airbnb/epoxy/Z$b;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/Z$b;->set(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
