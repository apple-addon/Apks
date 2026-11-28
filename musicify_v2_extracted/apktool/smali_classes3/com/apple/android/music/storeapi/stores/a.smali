.class public final synthetic Lcom/apple/android/music/storeapi/stores/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/storeapi/stores/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/storeapi/stores/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/storeapi/stores/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    check-cast p2, Ljava/util/List;

    .line 12
    .line 13
    const-string v0, "entitiesInShelf"

    .line 14
    .line 15
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v0, Landroid/os/Bundle;

    .line 19
    .line 20
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/a;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Loi/q;

    .line 26
    .line 27
    invoke-interface {p0, p1, p2, v0}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/Bag;

    .line 34
    .line 35
    check-cast p2, Landroid/content/Context;

    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/a;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 40
    .line 41
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->b(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;Lcom/apple/android/music/storeapi/model/Bag;Landroid/content/Context;)Lkotlin/Unit;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
