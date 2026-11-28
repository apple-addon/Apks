.class public final synthetic LJ4/F2;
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
    iput p2, p0, LJ4/F2;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/F2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/F2;->c:Ljava/lang/Object;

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
    iget v0, p0, LJ4/F2;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ4/F2;->b:Ljava/lang/Object;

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
    goto :goto_0

    .line 14
    :catch_0
    move-exception v0

    .line 15
    iget-object p0, p0, LJ4/F2;->c:Ljava/lang/Object;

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
    :goto_0
    return-void

    .line 25
    :pswitch_0
    iget-object v0, p0, LJ4/F2;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, LJ4/G2;

    .line 28
    .line 29
    iget-object v0, v0, LJ4/G2;->g:LJ4/i4;

    .line 30
    .line 31
    const/high16 v1, -0x80000000

    .line 32
    .line 33
    iget-object p0, p0, LJ4/F2;->c:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, LJ4/q2$e;

    .line 36
    .line 37
    invoke-virtual {v0, p0, v1}, LJ4/i4;->N3(LJ4/q2$e;I)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
