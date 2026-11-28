.class public abstract Landroidx/glance/appwidget/a;
.super Landroid/appwidget/AppWidgetProvider;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Landroidx/glance/appwidget/a;",
        "Landroid/appwidget/AppWidgetProvider;",
        "<init>",
        "()V",
        "glance-appwidget"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic b:I


# instance fields
.field public final a:LXj/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/appwidget/AppWidgetProvider;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 5
    .line 6
    iput-object v0, p0, Landroidx/glance/appwidget/a;->a:LXj/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LNj/G;Landroid/content/Context;[ILgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p4, LZ2/r0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LZ2/r0;

    .line 7
    .line 8
    iget v1, v0, LZ2/r0;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LZ2/r0;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LZ2/r0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, LZ2/r0;-><init>(Landroidx/glance/appwidget/a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, LZ2/r0;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LZ2/r0;->g:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget p1, v0, LZ2/r0;->d:I

    .line 37
    .line 38
    iget p2, v0, LZ2/r0;->c:I

    .line 39
    .line 40
    iget-object p3, v0, LZ2/r0;->b:[I

    .line 41
    .line 42
    iget-object v2, v0, LZ2/r0;->a:Landroid/content/Context;

    .line 43
    .line 44
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    move-object p4, p3

    .line 48
    move-object p3, v2

    .line 49
    goto :goto_2

    .line 50
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p1, p2}, Landroidx/glance/appwidget/a;->f(LNj/G;Landroid/content/Context;)V

    .line 62
    .line 63
    .line 64
    array-length p1, p3

    .line 65
    const/4 p4, 0x0

    .line 66
    move-object v5, p3

    .line 67
    move-object p3, p2

    .line 68
    move p2, p4

    .line 69
    move-object p4, v5

    .line 70
    :goto_1
    if-ge p2, p1, :cond_4

    .line 71
    .line 72
    aget v2, p4, p2

    .line 73
    .line 74
    invoke-virtual {p0}, Landroidx/glance/appwidget/a;->e()LZ2/f0;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    iput-object p3, v0, LZ2/r0;->a:Landroid/content/Context;

    .line 79
    .line 80
    iput-object p4, v0, LZ2/r0;->b:[I

    .line 81
    .line 82
    iput p2, v0, LZ2/r0;->c:I

    .line 83
    .line 84
    iput p1, v0, LZ2/r0;->d:I

    .line 85
    .line 86
    iput v3, v0, LZ2/r0;->g:I

    .line 87
    .line 88
    invoke-virtual {v4, p3, v2, v0}, LZ2/f0;->a(Landroid/content/Context;ILgi/c;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    if-ne v2, v1, :cond_3

    .line 93
    .line 94
    return-object v1

    .line 95
    :cond_3
    :goto_2
    add-int/2addr p2, v3

    .line 96
    goto :goto_1

    .line 97
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0
.end method

.method public final b(LNj/G;Landroid/content/Context;ILjava/lang/String;Lgi/i;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/glance/appwidget/a;->f(LNj/G;Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/glance/appwidget/a;->e()LZ2/f0;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-object p1, p2

    .line 12
    new-instance p2, LZ2/i;

    .line 13
    .line 14
    invoke-direct {p2, p3}, LZ2/i;-><init>(I)V

    .line 15
    .line 16
    .line 17
    move-object p3, p4

    .line 18
    new-instance p4, LZ2/d0;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-direct {p4, p3, v0}, LZ2/d0;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 p3, 0x0

    .line 25
    invoke-virtual/range {p0 .. p5}, LZ2/f0;->b(Landroid/content/Context;LZ2/i;Landroid/os/Bundle;Loi/r;Lgi/c;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    if-ne p0, p1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    :goto_0
    if-ne p0, p1, :cond_1

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method

.method public final c(LNj/G;Landroid/content/Context;ILandroid/os/Bundle;Lgi/i;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/glance/appwidget/a;->f(LNj/G;Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/glance/appwidget/a;->e()LZ2/f0;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, LZ2/f0;->c()LZ2/k1;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    instance-of p1, p1, LZ2/k1$c;

    .line 13
    .line 14
    if-nez p1, :cond_2

    .line 15
    .line 16
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    .line 18
    const/16 v0, 0x1f

    .line 19
    .line 20
    if-le p1, v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, LZ2/f0;->c()LZ2/k1;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    instance-of p1, p1, LZ2/k1$b;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object p1, p2

    .line 32
    new-instance p2, LZ2/i;

    .line 33
    .line 34
    invoke-direct {p2, p3}, LZ2/i;-><init>(I)V

    .line 35
    .line 36
    .line 37
    move-object p3, p4

    .line 38
    new-instance p4, LZ2/c0;

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    invoke-direct {p4, p3, v0}, LZ2/c0;-><init>(Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual/range {p0 .. p5}, LZ2/f0;->b(Landroid/content/Context;LZ2/i;Landroid/os/Bundle;Loi/r;Lgi/c;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 49
    .line 50
    if-ne p0, p1, :cond_1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    :goto_1
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 59
    .line 60
    if-ne p0, p1, :cond_3

    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0
.end method

.method public final d(LNj/G;Landroid/content/Context;[ILgi/i;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/glance/appwidget/a;->f(LNj/G;Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    array-length v1, p3

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    array-length v1, p3

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_0

    .line 13
    .line 14
    aget v3, p3, v2

    .line 15
    .line 16
    new-instance v4, LZ2/s0;

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    invoke-direct {v4, p0, p2, v3, v5}, LZ2/s0;-><init>(Landroidx/glance/appwidget/a;Landroid/content/Context;ILkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    const/4 v3, 0x3

    .line 23
    invoke-static {p1, v5, v5, v4, v3}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-static {v0, p4}, LG/b;->d(Ljava/util/Collection;Lgi/i;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    if-ne p0, p1, :cond_1

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method

.method public abstract e()LZ2/f0;
.end method

.method public final f(LNj/G;Landroid/content/Context;)V
    .locals 2

    .line 1
    new-instance v0, Landroidx/glance/appwidget/a$e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p2, p0, v1}, Landroidx/glance/appwidget/a$e;-><init>(Landroid/content/Context;Landroidx/glance/appwidget/a;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    const/4 p0, 0x3

    .line 8
    invoke-static {p1, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onAppWidgetOptionsChanged(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;ILandroid/os/Bundle;)V
    .locals 6

    .line 1
    new-instance p2, LZ2/q0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p2, p0, p3, p4, v0}, LZ2/q0;-><init>(Ljava/lang/Object;ILandroid/os/Parcelable;I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p1, p2}, Landroidx/glance/appwidget/b;->a(Landroid/content/Context;Loi/l;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    new-instance v0, Landroidx/glance/appwidget/a$a;

    .line 14
    .line 15
    const/4 v5, 0x0

    .line 16
    move-object v1, p0

    .line 17
    move-object v2, p1

    .line 18
    move v3, p3

    .line 19
    move-object v4, p4

    .line 20
    invoke-direct/range {v0 .. v5}, Landroidx/glance/appwidget/a$a;-><init>(Landroidx/glance/appwidget/a;Landroid/content/Context;ILandroid/os/Bundle;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, v1, Landroidx/glance/appwidget/a;->a:LXj/c;

    .line 24
    .line 25
    invoke-static {v1, p0, v0}, LZ2/K;->a(Landroid/content/BroadcastReceiver;LNj/C;Loi/p;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final onDeleted(Landroid/content/Context;[I)V
    .locals 2

    .line 1
    new-instance v0, LAa/l;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, p0, v1, p2}, LAa/l;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p1, v0}, Landroidx/glance/appwidget/b;->a(Landroid/content/Context;Loi/l;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Landroidx/glance/appwidget/a$b;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, p0, p1, p2, v1}, Landroidx/glance/appwidget/a$b;-><init>(Landroidx/glance/appwidget/a;Landroid/content/Context;[ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Landroidx/glance/appwidget/a;->a:LXj/c;

    .line 20
    .line 21
    invoke-static {p0, p1, v0}, LZ2/K;->a(Landroid/content/BroadcastReceiver;LNj/C;Loi/p;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 7

    .line 1
    const-string v0, "appWidgetIds"

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const v3, -0x122164c

    .line 14
    .line 15
    .line 16
    if-eq v2, v3, :cond_6

    .line 17
    .line 18
    const v3, 0x26af776f

    .line 19
    .line 20
    .line 21
    if-eq v2, v3, :cond_5

    .line 22
    .line 23
    const v0, 0x76997177

    .line 24
    .line 25
    .line 26
    if-eq v2, v0, :cond_1

    .line 27
    .line 28
    :cond_0
    :goto_0
    move-object v2, p0

    .line 29
    move-object v3, p1

    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_1
    const-string v0, "ACTION_TRIGGER_LAMBDA"

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    const-string v0, "EXTRA_ACTION_KEY"

    .line 42
    .line 43
    invoke-virtual {p2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    if-eqz v5, :cond_4

    .line 48
    .line 49
    const-string v0, "EXTRA_APPWIDGET_ID"

    .line 50
    .line 51
    const/4 v1, -0x1

    .line 52
    invoke-virtual {p2, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eq v4, v1, :cond_3

    .line 57
    .line 58
    new-instance p2, LZ2/p0;

    .line 59
    .line 60
    invoke-direct {p2, p0, v4, v5}, LZ2/p0;-><init>(Landroidx/glance/appwidget/a;ILjava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p1, p2}, Landroidx/glance/appwidget/b;->a(Landroid/content/Context;Loi/l;)Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-nez p2, :cond_a

    .line 68
    .line 69
    iget-object p2, p0, Landroidx/glance/appwidget/a;->a:LXj/c;

    .line 70
    .line 71
    new-instance v1, Landroidx/glance/appwidget/a$c;

    .line 72
    .line 73
    const/4 v6, 0x0

    .line 74
    move-object v2, p0

    .line 75
    move-object v3, p1

    .line 76
    invoke-direct/range {v1 .. v6}, Landroidx/glance/appwidget/a$c;-><init>(Landroidx/glance/appwidget/a;Landroid/content/Context;ILjava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 77
    .line 78
    .line 79
    invoke-static {v2, p2, v1}, LZ2/K;->a(Landroid/content/BroadcastReceiver;LNj/C;Loi/p;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 84
    .line 85
    const-string p1, "Intent is missing AppWidgetId extra"

    .line 86
    .line 87
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p0

    .line 91
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 92
    .line 93
    const-string p1, "Intent is missing ActionKey extra"

    .line 94
    .line 95
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw p0

    .line 99
    :cond_5
    move-object v2, p0

    .line 100
    move-object v3, p1

    .line 101
    const-string p0, "androidx.glance.appwidget.action.DEBUG_UPDATE"

    .line 102
    .line 103
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    if-nez p0, :cond_7

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_6
    move-object v2, p0

    .line 111
    move-object v3, p1

    .line 112
    const-string p0, "android.intent.action.LOCALE_CHANGED"

    .line 113
    .line 114
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    if-nez p0, :cond_7

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_7
    invoke-static {v3}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    if-eqz v1, :cond_9

    .line 138
    .line 139
    new-instance v4, Landroid/content/ComponentName;

    .line 140
    .line 141
    invoke-direct {v4, p1, v1}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p2, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    if-eqz p1, :cond_8

    .line 149
    .line 150
    invoke-virtual {p2, v0}, Landroid/content/Intent;->getIntArrayExtra(Ljava/lang/String;)[I

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_8
    invoke-virtual {p0, v4}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    :goto_1
    invoke-virtual {v2, v3, p0, p1}, Landroidx/glance/appwidget/a;->onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_9
    const-string p0, "no canonical name"

    .line 167
    .line 168
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 169
    .line 170
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw p1

    .line 174
    :goto_2
    invoke-super {v2, v3, p2}, Landroid/appwidget/AppWidgetProvider;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 175
    .line 176
    .line 177
    :catch_0
    :catchall_0
    :cond_a
    return-void
.end method

.method public onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V
    .locals 1

    .line 1
    new-instance p2, LAa/m;

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    invoke-direct {p2, p0, v0, p3}, LAa/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p1, p2}, Landroidx/glance/appwidget/b;->a(Landroid/content/Context;Loi/l;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    new-instance p2, Landroidx/glance/appwidget/a$d;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-direct {p2, p0, p1, p3, v0}, Landroidx/glance/appwidget/a$d;-><init>(Landroidx/glance/appwidget/a;Landroid/content/Context;[ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Landroidx/glance/appwidget/a;->a:LXj/c;

    .line 20
    .line 21
    invoke-static {p0, p1, p2}, LZ2/K;->a(Landroid/content/BroadcastReceiver;LNj/C;Loi/p;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
