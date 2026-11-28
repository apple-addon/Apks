.class public final LW/h;
.super Ljava/util/concurrent/CancellationException;
.source "MusicApp"


# instance fields
.field public final a:I

.field public final b:LI/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/n<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILI/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LI/n<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/CancellationException;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LW/h;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LW/h;->b:LI/n;

    .line 7
    .line 8
    return-void
.end method
