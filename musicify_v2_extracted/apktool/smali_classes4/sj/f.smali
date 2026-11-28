.class public final Lsj/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lsj/f;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lsj/f;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lsj/f;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iget-object p0, p0, Lsj/f;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lyi/a0$c;

    .line 10
    .line 11
    invoke-static {p0, v0}, Lyi/b0;->a(Lyi/a0$a;Z)Lzi/h;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :pswitch_0
    iget-object p0, p0, Lsj/f;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Lsj/j;

    .line 19
    .line 20
    iget-object v0, p0, Lsj/j;->x:Lqj/n;

    .line 21
    .line 22
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 23
    .line 24
    iget-object v0, v0, Lqj/l;->e:Lqj/d;

    .line 25
    .line 26
    iget-object p0, p0, Lsj/j;->Y:Lqj/H$a;

    .line 27
    .line 28
    invoke-interface {v0, p0}, Lqj/g;->a(Lqj/H$a;)Ljava/util/ArrayList;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
