.class public final synthetic LO3/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/media/MediaCodec$OnFrameRenderedListener;


# instance fields
.field public final synthetic a:LO3/A;

.field public final synthetic b:LX3/i$e;


# direct methods
.method public synthetic constructor <init>(LO3/A;LX3/i$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO3/z;->a:LO3/A;

    .line 5
    .line 6
    iput-object p2, p0, LO3/z;->b:LX3/i$e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onFrameRendered(Landroid/media/MediaCodec;JJ)V
    .locals 0

    .line 1
    iget-object p1, p0, LO3/z;->a:LO3/A;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LO3/z;->b:LX3/i$e;

    .line 7
    .line 8
    invoke-virtual {p0, p2, p3}, LX3/i$e;->a(J)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
