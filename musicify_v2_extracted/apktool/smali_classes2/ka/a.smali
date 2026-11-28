.class public final synthetic Lka/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/e0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/S0;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lka/a;->a:Lcom/apple/android/music/common/S0;

    .line 5
    .line 6
    iput-object p2, p0, Lka/a;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/F0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p1, p0, Lka/a;->a:Lcom/apple/android/music/common/S0;

    .line 6
    .line 7
    iget-object p0, p0, Lka/a;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    invoke-interface {p1, p0, p3}, Lcom/apple/android/music/common/S0;->A(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
