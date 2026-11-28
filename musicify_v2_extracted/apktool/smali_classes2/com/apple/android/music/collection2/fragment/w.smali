.class public final synthetic Lcom/apple/android/music/collection2/fragment/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

.field public final synthetic b:LN8/q;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LN8/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/w;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/w;->b:LN8/q;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    .line 1
    sget v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection2/fragment/w;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->onUpsellBannerClick()V

    .line 10
    .line 11
    .line 12
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->headerItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 13
    .line 14
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 15
    .line 16
    const/4 v9, 0x0

    .line 17
    const/4 v10, 0x0

    .line 18
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/w;->b:LN8/q;

    .line 19
    .line 20
    const-string v4, "FUSE.UpsellBanner.Subscribe"

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    const/4 v7, 0x0

    .line 25
    const/4 v8, 0x0

    .line 26
    const/16 v11, 0x3f0

    .line 27
    .line 28
    invoke-static/range {v1 .. v11}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method
