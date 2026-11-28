.class public final Lcom/airbnb/epoxy/F$a;
.super Lcom/airbnb/epoxy/C;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/airbnb/epoxy/F;->a(Lde/f;)Landroidx/recyclerview/widget/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/C<",
        "Lcom/airbnb/epoxy/w;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic h:Lde/f;

.field public final synthetic j:Lcom/airbnb/epoxy/F;


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/F;Lcom/airbnb/epoxy/r;Ljava/lang/Class;Lde/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/airbnb/epoxy/F$a;->j:Lcom/airbnb/epoxy/F;

    .line 2
    .line 3
    iput-object p4, p0, Lcom/airbnb/epoxy/F$a;->h:Lde/f;

    .line 4
    .line 5
    invoke-direct {p0, p2, p3}, Lcom/airbnb/epoxy/C;-><init>(Lcom/airbnb/epoxy/r;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/F$a;->h:Lde/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final B()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/F$a;->h:Lde/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final C(IILandroid/view/View;Lcom/airbnb/epoxy/w;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/F$a;->h:Lde/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lde/f;->Z0(IILandroid/view/View;Lcom/airbnb/epoxy/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final x(Lcom/airbnb/epoxy/w;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/F$a;->h:Lde/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final y(Lcom/airbnb/epoxy/w;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/F$a;->j:Lcom/airbnb/epoxy/F;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/airbnb/epoxy/F;->e:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/airbnb/epoxy/C;->e:Ljava/lang/Class;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, v0, Lcom/airbnb/epoxy/F;->e:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    :goto_0
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object p0, p0, Lcom/airbnb/epoxy/F$a;->h:Lde/f;

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lde/f;->X0(Lcom/airbnb/epoxy/w;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_1

    .line 38
    .line 39
    return v2

    .line 40
    :cond_1
    const/4 p0, 0x0

    .line 41
    return p0
.end method

.method public final z()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/F$a;->j:Lcom/airbnb/epoxy/F;

    .line 2
    .line 3
    iget p0, p0, Lcom/airbnb/epoxy/F;->c:I

    .line 4
    .line 5
    return p0
.end method
