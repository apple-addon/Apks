.class public Lcom/airbnb/epoxy/Z$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/airbnb/epoxy/Z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Lcom/airbnb/epoxy/w<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public final synthetic d:Lcom/airbnb/epoxy/Z;


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/Z;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/airbnb/epoxy/Z$a;->d:Lcom/airbnb/epoxy/Z;

    .line 5
    .line 6
    const/4 v0, -0x1

    .line 7
    iput v0, p0, Lcom/airbnb/epoxy/Z$a;->b:I

    .line 8
    .line 9
    invoke-static {p1}, Lcom/airbnb/epoxy/Z;->e(Lcom/airbnb/epoxy/Z;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput p1, p0, Lcom/airbnb/epoxy/Z$a;->c:I

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/Z$a;->d:Lcom/airbnb/epoxy/Z;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/airbnb/epoxy/Z;->H(Lcom/airbnb/epoxy/Z;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget p0, p0, Lcom/airbnb/epoxy/Z$a;->c:I

    .line 8
    .line 9
    if-ne v0, p0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 13
    .line 14
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public final hasNext()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/airbnb/epoxy/Z$a;->d:Lcom/airbnb/epoxy/Z;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eq v0, p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final next()Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/Z$a;->a()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 5
    .line 6
    add-int/lit8 v1, v0, 0x1

    .line 7
    .line 8
    iput v1, p0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 9
    .line 10
    iput v0, p0, Lcom/airbnb/epoxy/Z$a;->b:I

    .line 11
    .line 12
    iget-object p0, p0, Lcom/airbnb/epoxy/Z$a;->d:Lcom/airbnb/epoxy/Z;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/airbnb/epoxy/w;

    .line 19
    .line 20
    return-object p0
.end method

.method public final remove()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/Z$a;->d:Lcom/airbnb/epoxy/Z;

    .line 2
    .line 3
    iget v1, p0, Lcom/airbnb/epoxy/Z$a;->b:I

    .line 4
    .line 5
    if-ltz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/airbnb/epoxy/Z$a;->a()V

    .line 8
    .line 9
    .line 10
    :try_start_0
    iget v1, p0, Lcom/airbnb/epoxy/Z$a;->b:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/Z;->T(I)Lcom/airbnb/epoxy/w;

    .line 13
    .line 14
    .line 15
    iget v1, p0, Lcom/airbnb/epoxy/Z$a;->b:I

    .line 16
    .line 17
    iput v1, p0, Lcom/airbnb/epoxy/Z$a;->a:I

    .line 18
    .line 19
    const/4 v1, -0x1

    .line 20
    iput v1, p0, Lcom/airbnb/epoxy/Z$a;->b:I

    .line 21
    .line 22
    invoke-static {v0}, Lcom/airbnb/epoxy/Z;->E(Lcom/airbnb/epoxy/Z;)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iput v0, p0, Lcom/airbnb/epoxy/Z$a;->c:I
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    return-void

    .line 29
    :catch_0
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 30
    .line 31
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 38
    .line 39
    .line 40
    throw p0
.end method
