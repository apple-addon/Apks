.class public final Lcom/airbnb/epoxy/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/airbnb/epoxy/e$a;

.field public final synthetic b:I

.field public final synthetic c:Lcom/airbnb/epoxy/k;

.field public final synthetic d:Ljava/util/ArrayList;

.field public final synthetic e:Lcom/airbnb/epoxy/e;


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/e;Lcom/airbnb/epoxy/e$a;ILcom/airbnb/epoxy/k;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/airbnb/epoxy/c;->e:Lcom/airbnb/epoxy/e;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/airbnb/epoxy/c;->a:Lcom/airbnb/epoxy/e$a;

    .line 7
    .line 8
    iput p3, p0, Lcom/airbnb/epoxy/c;->b:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/airbnb/epoxy/c;->c:Lcom/airbnb/epoxy/k;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/airbnb/epoxy/c;->d:Ljava/util/ArrayList;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/c;->a:Lcom/airbnb/epoxy/e$a;

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/recyclerview/widget/m;->a(Landroidx/recyclerview/widget/m$b;)Landroidx/recyclerview/widget/m$d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/airbnb/epoxy/o;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/airbnb/epoxy/c;->d:Ljava/util/ArrayList;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/airbnb/epoxy/c;->c:Lcom/airbnb/epoxy/k;

    .line 12
    .line 13
    invoke-direct {v1, v2, v3, v0}, Lcom/airbnb/epoxy/o;-><init>(Ljava/util/List;Ljava/util/List;Landroidx/recyclerview/widget/m$d;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/airbnb/epoxy/c;->e:Lcom/airbnb/epoxy/e;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    sget-object v2, Lcom/airbnb/epoxy/W;->c:Lcom/airbnb/epoxy/W;

    .line 22
    .line 23
    new-instance v4, Lcom/airbnb/epoxy/d;

    .line 24
    .line 25
    iget p0, p0, Lcom/airbnb/epoxy/c;->b:I

    .line 26
    .line 27
    invoke-direct {v4, v0, v3, p0, v1}, Lcom/airbnb/epoxy/d;-><init>(Lcom/airbnb/epoxy/e;Lcom/airbnb/epoxy/k;ILcom/airbnb/epoxy/o;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v4}, Lcom/airbnb/epoxy/O;->execute(Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
