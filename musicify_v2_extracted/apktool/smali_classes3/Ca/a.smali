.class public final synthetic LCa/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LCa/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCa/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget v0, p0, LCa/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LCa/a;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 9
    .line 10
    invoke-static {p0, p1}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->i(Lcom/apple/android/music/search2/SearchLandingEpoxyController;Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    const/4 p1, 0x1

    .line 15
    iget-object p0, p0, LCa/a;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, Lcom/apple/android/music/sdk/ApproveAccessFragment;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/apple/android/music/sdk/ApproveAccessFragment;->d1(Z)V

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
