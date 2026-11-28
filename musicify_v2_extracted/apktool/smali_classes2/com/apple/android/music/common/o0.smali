.class public final Lcom/apple/android/music/common/o0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/common/o0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/o0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/o0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/o0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lo1/d0;

    .line 9
    .line 10
    iget-object v0, p0, Lo1/d0;->m0:LV0/x;

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lo1/d0;->l0:LY0/e;

    .line 16
    .line 17
    invoke-virtual {p0, v0, v1}, Lo1/d0;->d1(LV0/x;LY0/e;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0

    .line 23
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/common/o0;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :pswitch_1
    iget-object p0, p0, Lcom/apple/android/music/common/o0;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 39
    .line 40
    return-object p0

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
