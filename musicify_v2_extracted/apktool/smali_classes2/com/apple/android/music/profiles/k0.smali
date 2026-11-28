.class public final synthetic Lcom/apple/android/music/profiles/k0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/profiles/k0;->a:I

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/profiles/k0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput p1, p0, Lcom/apple/android/music/profiles/k0;->b:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/profiles/k0;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/profiles/k0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/profiles/k0;->c:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    iget v2, p0, Lcom/apple/android/music/profiles/k0;->b:I

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/profiles/k0;->d:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 16
    .line 17
    invoke-static {v0, v2, p0, v1}, Lcom/apple/android/music/player/L0;->s(IILandroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0

    .line 23
    :pswitch_0
    iget v0, p0, Lcom/apple/android/music/profiles/k0;->b:I

    .line 24
    .line 25
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lcom/apple/android/music/profiles/k0;->c:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v1, Loi/p;

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/profiles/k0;->d:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v1, v0, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
