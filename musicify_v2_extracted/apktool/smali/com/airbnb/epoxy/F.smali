.class public final Lcom/airbnb/epoxy/F;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<U:",
        "Lcom/airbnb/epoxy/w;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lcom/airbnb/epoxy/r;

.field public final b:Landroidx/recyclerview/widget/RecyclerView;

.field public final c:I

.field public final d:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TU;>;"
        }
    .end annotation
.end field

.field public final e:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/r;Landroidx/recyclerview/widget/RecyclerView;ILjava/lang/Class;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/airbnb/epoxy/F;->a:Lcom/airbnb/epoxy/r;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/airbnb/epoxy/F;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    iput p3, p0, Lcom/airbnb/epoxy/F;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/airbnb/epoxy/F;->d:Ljava/lang/Class;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/airbnb/epoxy/F;->e:Ljava/util/ArrayList;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Lde/f;)Landroidx/recyclerview/widget/p;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lde/f;",
            ")",
            "Landroidx/recyclerview/widget/p;"
        }
    .end annotation

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/p;

    .line 2
    .line 3
    new-instance v1, Lcom/airbnb/epoxy/F$a;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/airbnb/epoxy/F;->a:Lcom/airbnb/epoxy/r;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/airbnb/epoxy/F;->d:Ljava/lang/Class;

    .line 8
    .line 9
    invoke-direct {v1, p0, v2, v3, p1}, Lcom/airbnb/epoxy/F$a;-><init>(Lcom/airbnb/epoxy/F;Lcom/airbnb/epoxy/r;Ljava/lang/Class;Lde/f;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/p;-><init>(Landroidx/recyclerview/widget/p$d;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/airbnb/epoxy/F;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/p;->i(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method
