.class public final LF/l;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LF/B;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LF/B;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LF/B;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LF/l;->a:LF/B;

    .line 8
    .line 9
    return-void
.end method

.method public static final a()LF/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">()",
            "LF/B<",
            "TV;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LF/B;

    .line 2
    .line 3
    invoke-direct {v0}, LF/B;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
