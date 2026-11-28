.class public final synthetic LK3/o;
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
    iput p2, p0, LK3/o;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK3/o;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LK3/o;->c:Ljava/lang/Object;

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
    iget-object v0, p0, LK3/o;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LK3/o;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LK3/o;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Ljava/util/Map$Entry;

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, LMg/b;

    .line 17
    .line 18
    check-cast v0, LMg/a;

    .line 19
    .line 20
    invoke-interface {p0, v0}, LMg/b;->a(LMg/a;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    check-cast v1, LK3/q;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    sget p0, LC3/d0;->a:I

    .line 30
    .line 31
    iget-object p0, v1, LK3/q;->b:Landroidx/media3/exoplayer/c$b;

    .line 32
    .line 33
    check-cast v0, Ljava/lang/Exception;

    .line 34
    .line 35
    iget-object p0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 36
    .line 37
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 38
    .line 39
    invoke-interface {p0, v0}, LJ3/a;->n(Ljava/lang/Exception;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
