.class public final LF/Y;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LF/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/L<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LF/L;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LF/L;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LF/Y;->a:LF/L;

    .line 8
    .line 9
    return-void
.end method

.method public static final a()LF/L;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">()",
            "LF/L<",
            "TE;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LF/L;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LF/L;-><init>(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
