.class public final Lׅ/k92;
.super Landroid/media/VolumeProvider;
.source "_"


# instance fields
.field public final synthetic В:Lׅ/h00;


# direct methods
.method public constructor <init>(Lׅ/h00;IIILjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/k92;->В:Lׅ/h00;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4, p5}, Landroid/media/VolumeProvider;-><init>(IIILjava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAdjustVolume(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/k92;->В:Lׅ/h00;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/h00;->Х:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lׅ/ft0;

    .line 6
    .line 7
    iget-object v1, v1, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lׅ/aa0;

    .line 10
    .line 11
    iget-object v1, v1, Lׅ/aa0;->В:Lׅ/x90;

    .line 12
    .line 13
    new-instance v2, Lׅ/y90;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v2, v0, p1, v3}, Lׅ/y90;-><init>(Lׅ/h00;II)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final onSetVolumeTo(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/k92;->В:Lׅ/h00;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/h00;->Х:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lׅ/ft0;

    .line 6
    .line 7
    iget-object v1, v1, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lׅ/aa0;

    .line 10
    .line 11
    iget-object v1, v1, Lׅ/aa0;->В:Lׅ/x90;

    .line 12
    .line 13
    new-instance v2, Lׅ/y90;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v2, v0, p1, v3}, Lׅ/y90;-><init>(Lׅ/h00;II)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method
