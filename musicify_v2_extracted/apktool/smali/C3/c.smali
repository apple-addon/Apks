.class public final synthetic LC3/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/Y;Landroid/view/View;Landroid/graphics/Rect;)V
    .locals 0

    .line 1
    const/4 p1, 0x2

    iput p1, p0, LC3/c;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LC3/c;->b:Ljava/lang/Object;

    iput-object p3, p0, LC3/c;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p2, p0, LC3/c;->a:I

    iput-object p1, p0, LC3/c;->b:Ljava/lang/Object;

    iput-object p3, p0, LC3/c;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LC3/c;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LC3/c;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroid/graphics/Rect;

    .line 9
    .line 10
    iget-object p0, p0, LC3/c;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Landroid/view/View;

    .line 13
    .line 14
    invoke-static {v0, p0}, Landroidx/fragment/app/Y;->g(Landroid/graphics/Rect;Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, LC3/c;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, LJ4/G2;

    .line 21
    .line 22
    iget-object v0, v0, LJ4/G2;->g:LJ4/i4;

    .line 23
    .line 24
    iget-object p0, p0, LC3/c;->c:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, LJ4/q2$e;

    .line 27
    .line 28
    new-instance v1, LHd/a;

    .line 29
    .line 30
    const/4 v2, 0x2

    .line 31
    invoke-direct {v1, v2}, LHd/a;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-static {v1}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/16 v2, 0xc

    .line 39
    .line 40
    const/high16 v3, -0x80000000

    .line 41
    .line 42
    invoke-virtual {v0, p0, v3, v2, v1}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :pswitch_1
    iget-object v0, p0, LC3/c;->b:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, LC3/f;

    .line 49
    .line 50
    iget v1, v0, LC3/f;->f:I

    .line 51
    .line 52
    if-nez v1, :cond_0

    .line 53
    .line 54
    iget-object p0, p0, LC3/c;->c:Ljava/lang/Object;

    .line 55
    .line 56
    invoke-virtual {v0, p0}, LC3/f;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    return-void

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
