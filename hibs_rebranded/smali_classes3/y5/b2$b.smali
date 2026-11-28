.class public Ly5/b2$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK6/b$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/b2;->S1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ly5/b2;


# direct methods
.method public constructor <init>(Ly5/b2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/b2$b;->a:Ly5/b2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$E;I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public b(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Ly5/b2$b;->a:Ly5/b2;

    .line 2
    .line 3
    invoke-static {p1}, Ly5/b2;->C1(Ly5/b2;)LK6/a;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2}, LK6/b;->getDatas()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-static {p1, p2, p3}, Ly5/b2;->E1(Ly5/b2;Ljava/util/List;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
