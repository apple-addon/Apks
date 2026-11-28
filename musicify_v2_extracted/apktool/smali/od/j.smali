.class public abstract Lod/j;
.super Lod/k$a;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lod/k$a;",
        "Ljava/lang/Iterable<",
        "Lod/j;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lod/j;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, LBd/g;->c:Ljava/util/Iterator;

    .line 2
    .line 3
    return-object p0
.end method
