.class public final synthetic Lcom/apple/android/music/search/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/search/Search2ViewModel;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/Search2ViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/c;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/search/c;->b:Lcom/apple/android/music/search/Search2ViewModel;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/c;->b:Lcom/apple/android/music/search/Search2ViewModel;

    .line 2
    .line 3
    check-cast p1, Ljava/lang/Long;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/search/c;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/search/Search2ViewModel;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/Search2ViewModel;Ljava/lang/Long;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
