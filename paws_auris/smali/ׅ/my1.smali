.class public final Lׅ/my1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/qn1;


# instance fields
.field public final synthetic B:Lcom/auris/widget/player/SubAAButtonsLayout;


# direct methods
.method public constructor <init>(Lcom/auris/widget/player/SubAAButtonsLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/my1;->B:Lcom/auris/widget/player/SubAAButtonsLayout;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final synthetic B(Lׅ/do1;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final В(Lׅ/do1;ZII)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Lׅ/do1;->l(Lׅ/qn1;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/my1;->B:Lcom/auris/widget/player/SubAAButtonsLayout;

    .line 5
    .line 6
    iget-object p1, p1, Lcom/auris/widget/player/SubAAButtonsLayout;->w:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const/4 p3, 0x0

    .line 13
    :goto_0
    if-ge p3, p2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p4

    .line 19
    add-int/lit8 p3, p3, 0x1

    .line 20
    .line 21
    check-cast p4, Lׅ/ly1;

    .line 22
    .line 23
    iget-object p4, p4, Lׅ/ly1;->A:Landroid/graphics/Rect;

    .line 24
    .line 25
    invoke-virtual {p4}, Landroid/graphics/Rect;->setEmpty()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-void
.end method
