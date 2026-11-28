.class public final Lׅ/us0;
.super Landroid/media/MediaRouter$VolumeCallback;
.source "_"


# instance fields
.field public final В:Lׅ/z41;


# direct methods
.method public constructor <init>(Lׅ/z41;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/media/MediaRouter$VolumeCallback;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/us0;->В:Lׅ/z41;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onVolumeSetRequest(Landroid/media/MediaRouter$RouteInfo;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/us0;->В:Lׅ/z41;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lׅ/z41;->Н(Landroid/media/MediaRouter$RouteInfo;)Lׅ/y41;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p1, Lׅ/y41;->В:Lׅ/ns0;

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Lׅ/ns0;->у(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final onVolumeUpdateRequest(Landroid/media/MediaRouter$RouteInfo;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/us0;->В:Lׅ/z41;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lׅ/z41;->Н(Landroid/media/MediaRouter$RouteInfo;)Lׅ/y41;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p1, Lׅ/y41;->В:Lׅ/ns0;

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Lׅ/ns0;->К(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
