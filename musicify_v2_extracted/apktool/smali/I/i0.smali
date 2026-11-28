.class public final LI/i0;
.super LI/Q0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Ljava/lang/Object;",
        ">",
        "LI/Q0;"
    }
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LI/o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LI/o;-><init>(F)V

    .line 5
    .line 6
    .line 7
    new-instance v0, LI/o;

    .line 8
    .line 9
    const/high16 v1, 0x3f800000    # 1.0f

    .line 10
    .line 11
    invoke-direct {v0, v1}, LI/o;-><init>(F)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
