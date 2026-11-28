.class public LK6/b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK6/b;->j(Landroid/view/ViewGroup;LL6/c;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LL6/c;

.field public final synthetic b:LK6/b;


# direct methods
.method public constructor <init>(LK6/b;LL6/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LK6/b$b;->b:LK6/b;

    .line 2
    .line 3
    iput-object p2, p0, LK6/b$b;->a:LL6/c;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    iget-object v0, p0, LK6/b$b;->b:LK6/b;

    .line 2
    .line 3
    iget-object v0, v0, LK6/b;->d:LK6/b$c;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LK6/b$b;->a:LL6/c;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$E;->getAdapterPosition()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, LK6/b$b;->b:LK6/b;

    .line 14
    .line 15
    iget-object v1, v1, LK6/b;->d:LK6/b$c;

    .line 16
    .line 17
    iget-object v2, p0, LK6/b$b;->a:LL6/c;

    .line 18
    .line 19
    invoke-interface {v1, p1, v2, v0}, LK6/b$c;->a(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$E;I)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return p1
.end method
