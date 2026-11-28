.class public final synthetic LWa/c;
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
    iput p2, p0, LWa/c;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LWa/c;->b:Ljava/lang/Object;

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
    .locals 0

    .line 1
    iget-object p1, p0, LWa/c;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LWa/c;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget p0, Lcom/google/android/material/search/SearchView;->i0:I

    .line 9
    .line 10
    check-cast p1, Lcom/google/android/material/search/SearchView;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/google/android/material/search/SearchView;->k()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 17
    .line 18
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->C1()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_1
    check-cast p1, LWa/d;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
