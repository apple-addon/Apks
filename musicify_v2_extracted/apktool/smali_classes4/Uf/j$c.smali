.class public final LUf/j$c;
.super Ljava/util/AbstractCollection;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/AbstractCollection<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LUf/e;


# direct methods
.method public constructor <init>(LUf/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUf/j$c;->a:LUf/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final clear()V
    .locals 0

    .line 1
    iget-object p0, p0, LUf/j$c;->a:LUf/e;

    .line 2
    .line 3
    invoke-virtual {p0}, LUf/e;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LUf/j$c;->a:LUf/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LUf/j;->d(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TV;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LUf/j$c;->a:LUf/e;

    .line 2
    .line 3
    new-instance v0, LUf/d;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LUf/e$c;-><init>(LUf/e;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final size()I
    .locals 0

    .line 1
    iget-object p0, p0, LUf/j$c;->a:LUf/e;

    .line 2
    .line 3
    iget p0, p0, LUf/e;->f:I

    .line 4
    .line 5
    return p0
.end method
