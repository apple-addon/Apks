.class public final LK/N0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lw1/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw1/K<",
            "Loi/a<",
            "LU0/c;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lw1/K;

    .line 2
    .line 3
    const-string v1, "MagnifierPositionInRoot"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lw1/K;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LK/N0;->a:Lw1/K;

    .line 9
    .line 10
    return-void
.end method
