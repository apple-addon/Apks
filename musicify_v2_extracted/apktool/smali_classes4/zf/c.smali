.class public final synthetic Lzf/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lx2/q;


# instance fields
.field public final synthetic a:Landroid/view/ViewGroup$MarginLayoutParams;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Landroid/view/ViewGroup$MarginLayoutParams;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lzf/c;->a:Landroid/view/ViewGroup$MarginLayoutParams;

    .line 5
    .line 6
    iput p2, p0, Lzf/c;->b:I

    .line 7
    .line 8
    iput p3, p0, Lzf/c;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final f(Landroid/view/View;Lx2/V;)Lx2/V;
    .locals 1

    .line 1
    sget p1, Lcom/google/android/material/search/SearchView;->i0:I

    .line 2
    .line 3
    invoke-virtual {p2}, Lx2/V;->b()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget v0, p0, Lzf/c;->b:I

    .line 8
    .line 9
    add-int/2addr p1, v0

    .line 10
    iget-object v0, p0, Lzf/c;->a:Landroid/view/ViewGroup$MarginLayoutParams;

    .line 11
    .line 12
    iput p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 13
    .line 14
    invoke-virtual {p2}, Lx2/V;->c()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget p0, p0, Lzf/c;->c:I

    .line 19
    .line 20
    add-int/2addr p1, p0

    .line 21
    iput p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 22
    .line 23
    return-object p2
.end method
