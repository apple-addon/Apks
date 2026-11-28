.class public final Landroid/support/v4/media/session/х;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:F

.field public B:I

.field public X:Ljava/lang/CharSequence;

.field public x:J

.field public y:J

.field public А:J

.field public final В:Ljava/util/ArrayList;

.field public Х:I

.field public х:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroid/support/v4/media/session/х;->В:Ljava/util/ArrayList;

    .line 10
    .line 11
    const-wide/16 v0, -0x1

    .line 12
    .line 13
    iput-wide v0, p0, Landroid/support/v4/media/session/х;->y:J

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final B()Landroid/support/v4/media/session/PlaybackStateCompat;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 4
    .line 5
    iget v2, v0, Landroid/support/v4/media/session/х;->B:I

    .line 6
    .line 7
    iget-wide v3, v0, Landroid/support/v4/media/session/х;->А:J

    .line 8
    .line 9
    iget v7, v0, Landroid/support/v4/media/session/х;->A:F

    .line 10
    .line 11
    iget-wide v8, v0, Landroid/support/v4/media/session/х;->х:J

    .line 12
    .line 13
    iget v10, v0, Landroid/support/v4/media/session/х;->Х:I

    .line 14
    .line 15
    iget-object v11, v0, Landroid/support/v4/media/session/х;->X:Ljava/lang/CharSequence;

    .line 16
    .line 17
    iget-wide v12, v0, Landroid/support/v4/media/session/х;->x:J

    .line 18
    .line 19
    iget-wide v5, v0, Landroid/support/v4/media/session/х;->y:J

    .line 20
    .line 21
    const/16 v17, 0x0

    .line 22
    .line 23
    move-wide v15, v5

    .line 24
    const-wide/16 v5, 0x0

    .line 25
    .line 26
    iget-object v14, v0, Landroid/support/v4/media/session/х;->В:Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct/range {v1 .. v17}, Landroid/support/v4/media/session/PlaybackStateCompat;-><init>(IJJFJILjava/lang/CharSequence;JLjava/util/ArrayList;JLandroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    return-object v1
.end method

.method public final А(IJF)V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput p1, p0, Landroid/support/v4/media/session/х;->B:I

    .line 6
    .line 7
    iput-wide p2, p0, Landroid/support/v4/media/session/х;->А:J

    .line 8
    .line 9
    iput-wide v0, p0, Landroid/support/v4/media/session/х;->x:J

    .line 10
    .line 11
    iput p4, p0, Landroid/support/v4/media/session/х;->A:F

    .line 12
    .line 13
    return-void
.end method

.method public final В(ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 2
    .line 3
    invoke-direct {v0, p2, p3, p1}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Landroid/support/v4/media/session/х;->В:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
