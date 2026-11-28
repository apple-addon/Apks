.class public final LA5/c;
.super Landroidx/fragment/app/G$m;
.source "MusicApp"


# instance fields
.field public final synthetic a:Landroidx/fragment/app/o;

.field public final synthetic b:Landroid/widget/FrameLayout;

.field public final synthetic c:LA5/b;


# direct methods
.method public constructor <init>(LA5/b;Landroidx/fragment/app/o;Landroid/widget/FrameLayout;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA5/c;->c:LA5/b;

    .line 2
    .line 3
    iput-object p2, p0, LA5/c;->a:Landroidx/fragment/app/o;

    .line 4
    .line 5
    iput-object p3, p0, LA5/c;->b:Landroid/widget/FrameLayout;

    .line 6
    .line 7
    invoke-direct {p0}, Landroidx/fragment/app/G$m;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final g(Landroidx/fragment/app/G;Landroidx/fragment/app/o;Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object p4, p0, LA5/c;->a:Landroidx/fragment/app/o;

    .line 2
    .line 3
    if-ne p2, p4, :cond_2

    .line 4
    .line 5
    iget-object p1, p1, Landroidx/fragment/app/G;->n:Landroidx/fragment/app/A;

    .line 6
    .line 7
    iget-object p2, p1, Landroidx/fragment/app/A;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    .line 9
    monitor-enter p2

    .line 10
    :try_start_0
    iget-object p4, p1, Landroidx/fragment/app/A;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 11
    .line 12
    invoke-virtual {p4}, Ljava/util/concurrent/CopyOnWriteArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result p4

    .line 16
    const/4 v0, 0x0

    .line 17
    :goto_0
    if-ge v0, p4, :cond_1

    .line 18
    .line 19
    iget-object v1, p1, Landroidx/fragment/app/A;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Landroidx/fragment/app/A$a;

    .line 26
    .line 27
    iget-object v1, v1, Landroidx/fragment/app/A$a;->a:Landroidx/fragment/app/G$m;

    .line 28
    .line 29
    if-ne v1, p0, :cond_0

    .line 30
    .line 31
    iget-object p1, p1, Landroidx/fragment/app/A;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    goto :goto_2

    .line 39
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    :goto_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    iget-object p1, p0, LA5/c;->c:LA5/b;

    .line 44
    .line 45
    iget-object p0, p0, LA5/c;->b:Landroid/widget/FrameLayout;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    invoke-static {p3, p0}, LA5/b;->w(Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :goto_2
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    throw p0

    .line 56
    :cond_2
    return-void
.end method
