.class public final synthetic LX8/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:LX8/m0;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/EditorialElement;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX8/x;->a:LX8/m0;

    .line 5
    .line 6
    iput-object p2, p0, LX8/x;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput p3, p0, LX8/x;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lc8/a;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 4
    .line 5
    iget-object p1, p0, LX8/x;->a:LX8/m0;

    .line 6
    .line 7
    iget-object p1, p1, LX8/m0;->g:Lcom/apple/android/music/room/h;

    .line 8
    .line 9
    iget-object p2, p0, LX8/x;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget p0, p0, LX8/x;->c:I

    .line 15
    .line 16
    invoke-static {p2, p0}, Lcom/apple/android/music/room/h;->a(Lcom/apple/android/music/mediaapi/models/EditorialElement;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
