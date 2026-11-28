.class public final LUf/M$a;
.super LUf/E;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LUf/M;->A()LUf/E;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LUf/E<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final synthetic c:LUf/M;


# direct methods
.method public constructor <init>(LUf/M;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUf/M$a;->c:LUf/M;

    .line 2
    .line 3
    invoke-direct {p0}, LUf/E;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final get(I)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LUf/M$a;->c:LUf/M;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LUf/M;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final q()Z
    .locals 0

    .line 1
    iget-object p0, p0, LUf/M$a;->c:LUf/M;

    .line 2
    .line 3
    invoke-virtual {p0}, LUf/C;->q()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final size()I
    .locals 0

    .line 1
    iget-object p0, p0, LUf/M$a;->c:LUf/M;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
