.class public LC5/d$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LC5/d;->o(II)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LC5/d;


# direct methods
.method public constructor <init>(LC5/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC5/d$b;->a:LC5/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLongClick(Landroid/view/View;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LC5/d$b;->a:LC5/d;

    .line 2
    .line 3
    invoke-static {v0}, LC5/d;->s(LC5/d;)Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->m(Landroid/view/View;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
