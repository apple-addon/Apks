.class public final synthetic LJ4/n0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;


# instance fields
.field public final synthetic a:LJ4/e1;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(LJ4/e1;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/n0;->a:LJ4/e1;

    .line 5
    .line 6
    iput-boolean p2, p0, LJ4/n0;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/n0;->a:LJ4/e1;

    .line 4
    .line 5
    iget-object v0, v0, LJ4/e1;->q:LJ4/m4;

    .line 6
    .line 7
    iget v0, v0, LJ4/m4;->t:I

    .line 8
    .line 9
    iget-boolean p0, p0, LJ4/n0;->b:Z

    .line 10
    .line 11
    invoke-interface {p1, v0, p0}, Lz3/F$c;->onDeviceVolumeChanged(IZ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
