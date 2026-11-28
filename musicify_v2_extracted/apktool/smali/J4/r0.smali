.class public final synthetic LJ4/r0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LC3/o;


# instance fields
.field public final synthetic a:F


# direct methods
.method public synthetic constructor <init>(F)V
    .locals 0

    .line 1
    iput p1, p0, LJ4/r0;->a:F

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ4/n4;

    .line 2
    .line 3
    iget p0, p0, LJ4/r0;->a:F

    .line 4
    .line 5
    invoke-virtual {p1, p0}, LJ4/n4;->setVolume(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget p0, p0, LJ4/r0;->a:F

    .line 4
    .line 5
    invoke-interface {p1, p0}, Lz3/F$c;->onVolumeChanged(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
