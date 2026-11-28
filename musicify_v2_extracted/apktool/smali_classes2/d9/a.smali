.class public final synthetic Ld9/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Ld9/a;->a:I

    .line 2
    .line 3
    iput-object p3, p0, Ld9/a;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput p1, p0, Ld9/a;->b:I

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
    .locals 1

    .line 1
    iget v0, p0, Ld9/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ld9/a;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lm2/g$c;

    .line 9
    .line 10
    iget p0, p0, Ld9/a;->b:I

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Lm2/g$c;->b(I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Ld9/a;->c:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Ld9/d;

    .line 19
    .line 20
    iget-object v0, v0, Ld9/d;->v:Landroidx/recyclerview/widget/RecyclerView;

    .line 21
    .line 22
    iget p0, p0, Ld9/a;->b:I

    .line 23
    .line 24
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->q0(I)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
