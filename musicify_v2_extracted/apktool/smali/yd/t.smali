.class public final Lyd/t;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lhd/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhd/G<",
            "*>;"
        }
    .end annotation
.end field

.field public b:Ljava/lang/Object;

.field public c:Z


# direct methods
.method public constructor <init>(Lhd/G;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lhd/G<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lyd/t;->c:Z

    .line 6
    .line 7
    iput-object p1, p0, Lyd/t;->a:Lhd/G;

    .line 8
    .line 9
    return-void
.end method
