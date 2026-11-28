.class public final Lgj/r;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LEi/C;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LEi/C;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LEi/C;

    .line 2
    .line 3
    const-string v1, "ResolutionAnchorProvider"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LEi/C;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lgj/r;->a:LEi/C;

    .line 10
    .line 11
    return-void
.end method
