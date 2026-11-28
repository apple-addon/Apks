.class public final synthetic Lj8/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/f;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

.field public final synthetic b:LPe/a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;LPe/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj8/d;->a:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lj8/d;->b:LPe/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onFailure(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj8/d;->a:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 2
    .line 3
    iget-object p0, p0, Lj8/d;->b:LPe/a;

    .line 4
    .line 5
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->a(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;LPe/a;Ljava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
