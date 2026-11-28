.class public final LF/O;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LF/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/G<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LF/G;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LF/G;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LF/O;->a:LF/G;

    .line 8
    .line 9
    return-void
.end method

.method public static final a()LF/G;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">()",
            "LF/G<",
            "TK;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LF/G;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LF/G;-><init>(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
