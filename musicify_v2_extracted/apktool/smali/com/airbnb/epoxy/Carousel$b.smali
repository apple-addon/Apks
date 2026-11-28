.class public final Lcom/airbnb/epoxy/Carousel$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/airbnb/epoxy/Carousel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/epoxy/Carousel$b$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:Lcom/airbnb/epoxy/Carousel$b$a;


# direct methods
.method public constructor <init>(IIIII)V
    .locals 1

    .line 1
    sget-object v0, Lcom/airbnb/epoxy/Carousel$b$a;->PX:Lcom/airbnb/epoxy/Carousel$b$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p1, p0, Lcom/airbnb/epoxy/Carousel$b;->a:I

    .line 7
    .line 8
    iput p2, p0, Lcom/airbnb/epoxy/Carousel$b;->b:I

    .line 9
    .line 10
    iput p3, p0, Lcom/airbnb/epoxy/Carousel$b;->c:I

    .line 11
    .line 12
    iput p4, p0, Lcom/airbnb/epoxy/Carousel$b;->d:I

    .line 13
    .line 14
    iput p5, p0, Lcom/airbnb/epoxy/Carousel$b;->e:I

    .line 15
    .line 16
    iput-object v0, p0, Lcom/airbnb/epoxy/Carousel$b;->f:Lcom/airbnb/epoxy/Carousel$b$a;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_6

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const-class v3, Lcom/airbnb/epoxy/Carousel$b;

    .line 13
    .line 14
    if-eq v3, v2, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Lcom/airbnb/epoxy/Carousel$b;

    .line 18
    .line 19
    iget v2, p0, Lcom/airbnb/epoxy/Carousel$b;->a:I

    .line 20
    .line 21
    iget v3, p1, Lcom/airbnb/epoxy/Carousel$b;->a:I

    .line 22
    .line 23
    if-eq v2, v3, :cond_2

    .line 24
    .line 25
    return v1

    .line 26
    :cond_2
    iget v2, p0, Lcom/airbnb/epoxy/Carousel$b;->b:I

    .line 27
    .line 28
    iget v3, p1, Lcom/airbnb/epoxy/Carousel$b;->b:I

    .line 29
    .line 30
    if-eq v2, v3, :cond_3

    .line 31
    .line 32
    return v1

    .line 33
    :cond_3
    iget v2, p0, Lcom/airbnb/epoxy/Carousel$b;->c:I

    .line 34
    .line 35
    iget v3, p1, Lcom/airbnb/epoxy/Carousel$b;->c:I

    .line 36
    .line 37
    if-eq v2, v3, :cond_4

    .line 38
    .line 39
    return v1

    .line 40
    :cond_4
    iget v2, p0, Lcom/airbnb/epoxy/Carousel$b;->d:I

    .line 41
    .line 42
    iget v3, p1, Lcom/airbnb/epoxy/Carousel$b;->d:I

    .line 43
    .line 44
    if-eq v2, v3, :cond_5

    .line 45
    .line 46
    return v1

    .line 47
    :cond_5
    iget p0, p0, Lcom/airbnb/epoxy/Carousel$b;->e:I

    .line 48
    .line 49
    iget p1, p1, Lcom/airbnb/epoxy/Carousel$b;->e:I

    .line 50
    .line 51
    if-ne p0, p1, :cond_6

    .line 52
    .line 53
    return v0

    .line 54
    :cond_6
    :goto_0
    return v1
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/airbnb/epoxy/Carousel$b;->a:I

    .line 2
    .line 3
    mul-int/lit8 v0, v0, 0x1f

    .line 4
    .line 5
    iget v1, p0, Lcom/airbnb/epoxy/Carousel$b;->b:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    .line 10
    iget v1, p0, Lcom/airbnb/epoxy/Carousel$b;->c:I

    .line 11
    .line 12
    add-int/2addr v0, v1

    .line 13
    mul-int/lit8 v0, v0, 0x1f

    .line 14
    .line 15
    iget v1, p0, Lcom/airbnb/epoxy/Carousel$b;->d:I

    .line 16
    .line 17
    add-int/2addr v0, v1

    .line 18
    mul-int/lit8 v0, v0, 0x1f

    .line 19
    .line 20
    iget p0, p0, Lcom/airbnb/epoxy/Carousel$b;->e:I

    .line 21
    .line 22
    add-int/2addr v0, p0

    .line 23
    return v0
.end method
