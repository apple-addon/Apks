.class public final Lcom/google/protobuf/M0$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/M0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/M0$b$a;
    }
.end annotation


# static fields
.field public static final synthetic f:I


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/h;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/M0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/protobuf/M0$b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/protobuf/M0$b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/google/protobuf/M0$b$a;->c()Lcom/google/protobuf/M0$b;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Lcom/google/protobuf/M0$b;ILcom/google/protobuf/U0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    check-cast p2, Lcom/google/protobuf/l;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/google/protobuf/U0$a;->ASCENDING:Lcom/google/protobuf/U0$a;

    .line 10
    .line 11
    sget-object v1, Lcom/google/protobuf/U0$a;->DESCENDING:Lcom/google/protobuf/U0$a;

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/protobuf/M0$b;->d:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-interface {p0, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    :goto_0
    invoke-interface {p0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-interface {p0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p2, p1, v0}, Lcom/google/protobuf/l;->o(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget-object p0, p0, Lcom/google/protobuf/M0$b;->d:Ljava/util/List;

    .line 40
    .line 41
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Lcom/google/protobuf/h;

    .line 56
    .line 57
    invoke-virtual {p2, p1, v0}, Lcom/google/protobuf/l;->o(ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    return-void
.end method


# virtual methods
.method public final b(ILcom/google/protobuf/U0;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/M0$b;->a:Ljava/util/List;

    .line 2
    .line 3
    check-cast p2, Lcom/google/protobuf/l;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p2, p1, v0, v1}, Lcom/google/protobuf/l;->m(ILjava/util/List;Z)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/protobuf/M0$b;->b:Ljava/util/List;

    .line 10
    .line 11
    invoke-virtual {p2, p1, v0, v1}, Lcom/google/protobuf/l;->f(ILjava/util/List;Z)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/google/protobuf/M0$b;->c:Ljava/util/List;

    .line 15
    .line 16
    invoke-virtual {p2, p1, v0, v1}, Lcom/google/protobuf/l;->h(ILjava/util/List;Z)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/google/protobuf/M0$b;->d:Ljava/util/List;

    .line 20
    .line 21
    move v2, v1

    .line 22
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    iget-object v4, p2, Lcom/google/protobuf/l;->a:Lcom/google/protobuf/k;

    .line 27
    .line 28
    if-ge v2, v3, :cond_0

    .line 29
    .line 30
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Lcom/google/protobuf/h;

    .line 35
    .line 36
    invoke-virtual {v4, p1, v3}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 37
    .line 38
    .line 39
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    :goto_1
    iget-object v0, p0, Lcom/google/protobuf/M0$b;->e:Ljava/util/List;

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-ge v1, v0, :cond_1

    .line 49
    .line 50
    const/4 v0, 0x3

    .line 51
    invoke-virtual {v4, p1, v0}, Lcom/google/protobuf/k;->Q(II)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/google/protobuf/M0$b;->e:Ljava/util/List;

    .line 55
    .line 56
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lcom/google/protobuf/M0;

    .line 61
    .line 62
    invoke-virtual {v0, p2}, Lcom/google/protobuf/M0;->c(Lcom/google/protobuf/U0;)V

    .line 63
    .line 64
    .line 65
    const/4 v0, 0x4

    .line 66
    invoke-virtual {v4, p1, v0}, Lcom/google/protobuf/k;->Q(II)V

    .line 67
    .line 68
    .line 69
    add-int/lit8 v1, v1, 0x1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/google/protobuf/M0$b;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    iget-object v0, p0, Lcom/google/protobuf/M0$b;->a:Ljava/util/List;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/google/protobuf/M0$b;->b:Ljava/util/List;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/google/protobuf/M0$b;->c:Ljava/util/List;

    .line 16
    .line 17
    iget-object v3, p0, Lcom/google/protobuf/M0$b;->d:Ljava/util/List;

    .line 18
    .line 19
    iget-object p0, p0, Lcom/google/protobuf/M0$b;->e:Ljava/util/List;

    .line 20
    .line 21
    filled-new-array {v0, v1, v2, v3, p0}, [Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p1, Lcom/google/protobuf/M0$b;

    .line 26
    .line 27
    iget-object v0, p1, Lcom/google/protobuf/M0$b;->a:Ljava/util/List;

    .line 28
    .line 29
    iget-object v1, p1, Lcom/google/protobuf/M0$b;->b:Ljava/util/List;

    .line 30
    .line 31
    iget-object v2, p1, Lcom/google/protobuf/M0$b;->c:Ljava/util/List;

    .line 32
    .line 33
    iget-object v3, p1, Lcom/google/protobuf/M0$b;->d:Ljava/util/List;

    .line 34
    .line 35
    iget-object p1, p1, Lcom/google/protobuf/M0$b;->e:Ljava/util/List;

    .line 36
    .line 37
    filled-new-array {v0, v1, v2, v3, p1}, [Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p0, p1}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    return p0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/M0$b;->a:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/protobuf/M0$b;->b:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/google/protobuf/M0$b;->c:Ljava/util/List;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/google/protobuf/M0$b;->d:Ljava/util/List;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/google/protobuf/M0$b;->e:Ljava/util/List;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, p0}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method
