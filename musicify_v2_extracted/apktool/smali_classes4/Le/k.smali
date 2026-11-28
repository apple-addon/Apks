.class public final LLe/k;
.super LPe/p;
.source "MusicApp"


# instance fields
.field public final g:Lle/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lle/h<",
            "LPe/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lle/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lle/h<",
            "LPe/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "com.google.android.gms.location.ILocationCallback"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LLe/p;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LLe/k;->g:Lle/h;

    .line 7
    .line 8
    return-void
.end method
