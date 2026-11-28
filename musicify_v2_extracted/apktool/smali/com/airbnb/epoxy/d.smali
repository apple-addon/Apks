.class public final Lcom/airbnb/epoxy/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/airbnb/epoxy/k;

.field public final synthetic b:I

.field public final synthetic c:Lcom/airbnb/epoxy/o;

.field public final synthetic d:Lcom/airbnb/epoxy/e;


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/e;Lcom/airbnb/epoxy/k;ILcom/airbnb/epoxy/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/airbnb/epoxy/d;->d:Lcom/airbnb/epoxy/e;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/airbnb/epoxy/d;->a:Lcom/airbnb/epoxy/k;

    .line 7
    .line 8
    iput p3, p0, Lcom/airbnb/epoxy/d;->b:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/airbnb/epoxy/d;->c:Lcom/airbnb/epoxy/o;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/d;->a:Lcom/airbnb/epoxy/k;

    .line 2
    .line 3
    iget v1, p0, Lcom/airbnb/epoxy/d;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/airbnb/epoxy/d;->d:Lcom/airbnb/epoxy/e;

    .line 6
    .line 7
    invoke-virtual {v2, v1, v0}, Lcom/airbnb/epoxy/e;->b(ILjava/util/ArrayList;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object p0, p0, Lcom/airbnb/epoxy/d;->c:Lcom/airbnb/epoxy/o;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, v2, Lcom/airbnb/epoxy/e;->b:Lcom/airbnb/epoxy/s;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/airbnb/epoxy/o;->b:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iput v1, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 29
    .line 30
    iget-object v1, v0, Lcom/airbnb/epoxy/s;->i:Lcom/airbnb/epoxy/a0;

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    iput-boolean v2, v1, Lcom/airbnb/epoxy/a0;->a:Z

    .line 34
    .line 35
    new-instance v3, Landroidx/recyclerview/widget/b;

    .line 36
    .line 37
    invoke-direct {v3, v0}, Landroidx/recyclerview/widget/b;-><init>(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v3}, Lcom/airbnb/epoxy/o;->a(Ld5/b;)V

    .line 41
    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    iput-boolean v3, v1, Lcom/airbnb/epoxy/a0;->a:Z

    .line 45
    .line 46
    iget-object v0, v0, Lcom/airbnb/epoxy/s;->m:Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    sub-int/2addr v1, v2

    .line 53
    :goto_0
    if-ltz v1, :cond_0

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Lcom/airbnb/epoxy/c0;

    .line 60
    .line 61
    invoke-interface {v2, p0}, Lcom/airbnb/epoxy/c0;->a(Lcom/airbnb/epoxy/o;)V

    .line 62
    .line 63
    .line 64
    add-int/lit8 v1, v1, -0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    return-void
.end method
