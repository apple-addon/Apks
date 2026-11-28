.class public final synthetic LC3/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LC3/X;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LC3/X;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LC3/X;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, LC3/X;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LC3/X;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/lang/Runnable;

    .line 9
    .line 10
    iget-object p0, p0, LC3/X;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Landroidx/room/E;

    .line 13
    .line 14
    :try_start_0
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/room/E;->a()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    invoke-virtual {p0}, Landroidx/room/E;->a()V

    .line 23
    .line 24
    .line 25
    throw v0

    .line 26
    :pswitch_0
    iget-object v0, p0, LC3/X;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Landroidx/fragment/app/d0;

    .line 29
    .line 30
    const-string v1, "this$0"

    .line 31
    .line 32
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, LC3/X;->c:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p0, Landroidx/fragment/app/d0$a;

    .line 38
    .line 39
    iget-object v1, v0, Landroidx/fragment/app/d0;->b:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    iget-object v0, v0, Landroidx/fragment/app/d0;->c:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :pswitch_1
    const/4 v0, 0x0

    .line 51
    iget-object v1, p0, LC3/X;->b:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v1, LM3/b$b;

    .line 54
    .line 55
    iput-boolean v0, v1, LM3/b$b;->k:Z

    .line 56
    .line 57
    iget-object p0, p0, LC3/X;->c:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p0, Landroid/net/Uri;

    .line 60
    .line 61
    invoke-virtual {v1, p0}, LM3/b$b;->b(Landroid/net/Uri;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :pswitch_2
    iget-object v0, p0, LC3/X;->b:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, LZf/v;

    .line 68
    .line 69
    iget-object p0, p0, LC3/X;->c:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p0, LZf/q;

    .line 72
    .line 73
    iget-object v0, v0, LZf/b;->a:Ljava/lang/Object;

    .line 74
    .line 75
    instance-of v0, v0, LZf/b$b;

    .line 76
    .line 77
    if-eqz v0, :cond_0

    .line 78
    .line 79
    const/4 v0, 0x0

    .line 80
    invoke-interface {p0, v0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 81
    .line 82
    .line 83
    :cond_0
    return-void

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
