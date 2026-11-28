.class public final Lcom/apple/android/music/common/g0;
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
    iput p2, p0, Lcom/apple/android/music/common/g0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/g0;->b:Ljava/lang/Object;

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
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/g0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/g0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lxh/P;

    .line 9
    .line 10
    iget-object p0, p0, Lxh/P;->a:Lxh/Q;

    .line 11
    .line 12
    iget-object p0, p0, Lxh/Q;->a:Lxh/o;

    .line 13
    .line 14
    invoke-virtual {p0}, Lxh/o;->g()F

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/common/g0;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lcom/apple/android/music/common/f0;

    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/common/f0;->a:Landroidx/fragment/app/o;

    .line 28
    .line 29
    return-object p0

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
