.class public final synthetic LQg/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LQg/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LQg/d;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LQg/d;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LQg/d;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/b;->n0:I

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :pswitch_0
    check-cast v0, LQg/f;

    .line 18
    .line 19
    invoke-virtual {v0}, LQg/f;->a()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
