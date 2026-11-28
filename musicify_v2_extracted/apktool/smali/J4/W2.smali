.class public final synthetic LJ4/W2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/a3$g;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/W2;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LJ4/W2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public f(LJ4/q2$e;)V
    .locals 5

    .line 1
    iget-object p1, p0, LJ4/W2;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, LJ4/a3;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LJ4/W2;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LK4/y;

    .line 11
    .line 12
    iget-object p0, p0, LK4/y;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const-string p0, "onRemoveQueueItem(): Media ID shouldn\'t be null"

    .line 21
    .line 22
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object p1, p1, LJ4/a3;->f:LJ4/G2;

    .line 27
    .line 28
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 29
    .line 30
    const/16 v0, 0x11

    .line 31
    .line 32
    invoke-virtual {p1, v0}, LJ4/n4;->h(I)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    const-string p0, "Can\'t remove item by ID without COMMAND_GET_TIMELINE being available"

    .line 39
    .line 40
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    invoke-virtual {p1}, LJ4/n4;->getCurrentTimeline()Lz3/M;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    new-instance v1, Lz3/M$d;

    .line 49
    .line 50
    invoke-direct {v1}, Lz3/M$d;-><init>()V

    .line 51
    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    :goto_0
    invoke-virtual {v0}, Lz3/M;->o()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-ge v2, v3, :cond_3

    .line 59
    .line 60
    const-wide/16 v3, 0x0

    .line 61
    .line 62
    invoke-virtual {v0, v2, v1, v3, v4}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    iget-object v3, v3, Lz3/M$d;->c:Lz3/w;

    .line 67
    .line 68
    iget-object v3, v3, Lz3/w;->a:Ljava/lang/String;

    .line 69
    .line 70
    invoke-static {v3, p0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-eqz v3, :cond_2

    .line 75
    .line 76
    invoke-virtual {p1, v2}, LJ4/n4;->t(I)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_3
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/Y;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p2, p1

    .line 12
    :goto_0
    instance-of p3, p2, Lq8/Q3;

    .line 13
    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/Q3;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_2

    .line 20
    .line 21
    new-instance p2, LX8/F;

    .line 22
    .line 23
    iget-object p3, p0, LJ4/W2;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p3, Lcom/apple/android/music/mediaapi/models/Link;

    .line 26
    .line 27
    iget-object p0, p0, LJ4/W2;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, LX8/m0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-direct {p2, p3, v0, p0}, LX8/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 36
    .line 37
    invoke-virtual {p0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    return-void
.end method
