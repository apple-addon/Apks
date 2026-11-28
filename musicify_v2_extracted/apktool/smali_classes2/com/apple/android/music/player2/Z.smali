.class public final Lcom/apple/android/music/player2/Z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Ljava/lang/Float;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

.field public final synthetic b:J

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/s0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;JLz0/t0;Lz0/t0;Lz0/s0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player2/FullScreenVideoViewModel;",
            "J",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lz0/s0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/Z;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/apple/android/music/player2/Z;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/player2/Z;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/player2/Z;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p6, p0, Lcom/apple/android/music/player2/Z;->e:Lz0/s0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/player2/Z;->c:Lz0/t0;

    .line 8
    .line 9
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/player2/Z;->d:Lz0/t0;

    .line 19
    .line 20
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-interface {v1, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/player2/Z;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setArePlayerControlsVisible(Z)V

    .line 32
    .line 33
    .line 34
    iget-wide v1, p0, Lcom/apple/android/music/player2/Z;->b:J

    .line 35
    .line 36
    long-to-float v1, v1

    .line 37
    mul-float/2addr p1, v1

    .line 38
    float-to-double v1, p1

    .line 39
    invoke-static {v1, v2}, Lqi/a;->c(D)J

    .line 40
    .line 41
    .line 42
    move-result-wide v1

    .line 43
    iget-object p0, p0, Lcom/apple/android/music/player2/Z;->e:Lz0/s0;

    .line 44
    .line 45
    invoke-interface {p0, v1, v2}, Lz0/s0;->r(J)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->cancelIncrementPlaybackPositionJob()V

    .line 49
    .line 50
    .line 51
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0
.end method
