.class public final synthetic Lcom/apple/android/music/common/fragment/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/common/fragment/x;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/x;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/fragment/x;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/fragment/x;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/x;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lla/d;

    .line 9
    .line 10
    iget-object v0, v0, Lla/d;->e:LGj/l;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/x;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, LGj/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_0
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/x;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/x;->c:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, LO4/J;

    .line 35
    .line 36
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 p0, 0x0

    .line 42
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
