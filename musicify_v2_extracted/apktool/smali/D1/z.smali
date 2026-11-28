.class public final LD1/z;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LH1/n;

.field public final b:LF/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/w<",
            "LD1/x;",
            "LD1/A;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LH1/n;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, LH1/n;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LD1/z;->a:LH1/n;

    .line 11
    .line 12
    new-instance v0, LF/w;

    .line 13
    .line 14
    const/16 v1, 0x10

    .line 15
    .line 16
    invoke-direct {v0, v1}, LF/w;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LD1/z;->b:LF/w;

    .line 20
    .line 21
    return-void
.end method
