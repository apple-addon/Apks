.class public final Lׅ/gf;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/gy0;


# instance fields
.field public final synthetic B:Lׅ/nf;


# direct methods
.method public synthetic constructor <init>(Lׅ/nf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/gf;->B:Lׅ/nf;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public В(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p1, p0, Lׅ/gf;->B:Lׅ/nf;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Lׅ/nf;->В(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public х(Landroid/view/View;Lׅ/ua2;)Lׅ/ua2;
    .locals 1

    .line 1
    invoke-virtual {p2}, Lׅ/ua2;->В()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lׅ/gf;->B:Lׅ/nf;

    .line 6
    .line 7
    iput p1, v0, Lׅ/nf;->x:I

    .line 8
    .line 9
    invoke-virtual {p2}, Lׅ/ua2;->B()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput p1, v0, Lׅ/nf;->y:I

    .line 14
    .line 15
    invoke-virtual {p2}, Lׅ/ua2;->А()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iput p1, v0, Lׅ/nf;->у:I

    .line 20
    .line 21
    invoke-virtual {v0}, Lׅ/nf;->Х()V

    .line 22
    .line 23
    .line 24
    return-object p2
.end method
