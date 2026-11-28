.class public final synthetic LJ4/E2;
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
    iput p2, p0, LJ4/E2;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/E2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/E2;->c:Ljava/lang/Object;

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
    .locals 4

    .line 1
    iget v0, p0, LJ4/E2;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ4/E2;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/lang/Runnable;

    .line 9
    .line 10
    :try_start_0
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catch_0
    move-exception v0

    .line 15
    iget-object p0, p0, LJ4/E2;->c:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, Lqg/j$a;

    .line 18
    .line 19
    iget-object p0, p0, Lqg/j$a;->a:Lqg/j;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, LT1/b;->v(Ljava/lang/Throwable;)Z

    .line 22
    .line 23
    .line 24
    throw v0

    .line 25
    :pswitch_0
    iget-object v0, p0, LJ4/E2;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lcom/apple/android/music/mli/MLIFragment;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/mli/MLIFragment;->d1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object p0, p0, LJ4/E2;->c:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Lcom/apple/android/music/mli/MLIViewModel;->parseData(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_1
    iget-object v0, p0, LJ4/E2;->b:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, LJ4/G2;

    .line 44
    .line 45
    iget-object v0, v0, LJ4/G2;->g:LJ4/i4;

    .line 46
    .line 47
    iget-object p0, p0, LJ4/E2;->c:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p0, LJ4/q2$e;

    .line 50
    .line 51
    new-instance v1, LJ4/w1;

    .line 52
    .line 53
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-static {v1}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    const/4 v2, 0x1

    .line 61
    const/high16 v3, -0x80000000

    .line 62
    .line 63
    invoke-virtual {v0, p0, v3, v2, v1}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
