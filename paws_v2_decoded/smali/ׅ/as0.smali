.class public final Lׅ/as0;
.super Landroid/media/MediaRouter$VolumeCallback;
.source "_"


# instance fields
.field public final В:Lׅ/w31;


# direct methods
.method public constructor <init>(Lׅ/w31;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/media/MediaRouter$VolumeCallback;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/as0;->В:Lׅ/w31;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onVolumeSetRequest(Landroid/media/MediaRouter$RouteInfo;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/as0;->В:Lׅ/w31;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lׅ/w31;->Н(Landroid/media/MediaRouter$RouteInfo;)Lׅ/v31;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p1, Lׅ/v31;->В:Lׅ/tr0;

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Lׅ/tr0;->у(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final onVolumeUpdateRequest(Landroid/media/MediaRouter$RouteInfo;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/as0;->В:Lׅ/w31;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lׅ/w31;->Н(Landroid/media/MediaRouter$RouteInfo;)Lׅ/v31;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p1, Lׅ/v31;->В:Lׅ/tr0;

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Lׅ/tr0;->К(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
