.class public final LX8/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/i0<",
        "Lc8/a;",
        "Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LX8/m0;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I


# direct methods
.method public constructor <init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX8/P;->a:LX8/m0;

    .line 5
    .line 6
    iput-object p2, p0, LX8/P;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput p3, p0, LX8/P;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lc8/a;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 4
    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LX8/P;->a:LX8/m0;

    .line 8
    .line 9
    iget-object p1, p1, LX8/m0;->g:Lcom/apple/android/music/room/h;

    .line 10
    .line 11
    iget-object p2, p0, LX8/P;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    check-cast p2, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    iget p0, p0, LX8/P;->c:I

    .line 19
    .line 20
    invoke-static {p2, p0}, Lcom/apple/android/music/room/h;->a(Lcom/apple/android/music/mediaapi/models/EditorialElement;I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
