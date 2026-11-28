.class public final LW/M0;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/L0;


# instance fields
.field public L:LW/f0;

.field public final M:Ljava/lang/String;


# direct methods
.method public constructor <init>(LW/f0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/M0;->L:LW/f0;

    .line 5
    .line 6
    const-string p1, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"

    .line 7
    .line 8
    iput-object p1, p0, LW/M0;->M:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final x()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LW/M0;->M:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
