.class public final synthetic Lׅ/k11;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/media/AudioTrack$OnRoutingChangedListener;


# instance fields
.field public final synthetic В:Lׅ/m11;


# direct methods
.method public synthetic constructor <init>(Lׅ/m11;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/k11;->В:Lׅ/m11;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onRoutingChanged(Landroid/media/AudioTrack;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/k11;->В:Lׅ/m11;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/m11;->A:Landroid/media/AudioTrack;

    .line 4
    .line 5
    if-ne p1, v1, :cond_0

    .line 6
    .line 7
    iget-boolean p1, v0, Lׅ/m11;->х:Z

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lׅ/m11;->y()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
