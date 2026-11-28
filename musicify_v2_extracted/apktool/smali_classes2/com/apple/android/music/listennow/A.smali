.class public final synthetic Lcom/apple/android/music/listennow/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/S0;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/A;->a:Lcom/apple/android/music/common/S0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/A;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/listennow/A;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/listennow/A;->a:Lcom/apple/android/music/common/S0;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/listennow/A;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iget p0, p0, Lcom/apple/android/music/listennow/A;->c:I

    .line 9
    .line 10
    invoke-interface {v0, v1, p1, p0}, Lcom/apple/android/music/common/S0;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
