.class public final synthetic Lcom/apple/android/music/listennow/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/S0;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/SocialProfile;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/SocialProfile;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/r;->a:Lcom/apple/android/music/common/S0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/r;->b:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/listennow/r;->a:Lcom/apple/android/music/common/S0;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/listennow/r;->b:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 7
    .line 8
    invoke-interface {v0, p0, p1}, Lcom/apple/android/music/common/S0;->A(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
