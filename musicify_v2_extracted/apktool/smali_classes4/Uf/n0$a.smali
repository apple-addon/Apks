.class public final LUf/n0$a;
.super LUf/M;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/n0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LUf/M<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final synthetic d:LUf/n0;


# direct methods
.method public constructor <init>(LUf/n0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUf/n0$a;->d:LUf/n0;

    .line 2
    .line 3
    invoke-direct {p0}, LUf/L;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LUf/n0$a;->d:LUf/n0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LUf/J;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LUf/n0$a;->d:LUf/n0;

    .line 2
    .line 3
    iget-object p0, p0, LUf/n0;->e:LUf/i0;

    .line 4
    .line 5
    iget v0, p0, LUf/i0;->c:I

    .line 6
    .line 7
    invoke-static {p1, v0}, LF3/m;->s(II)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, LUf/i0;->a:[Ljava/lang/Object;

    .line 11
    .line 12
    aget-object p0, p0, p1

    .line 13
    .line 14
    return-object p0
.end method

.method public final q()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final size()I
    .locals 0

    .line 1
    iget-object p0, p0, LUf/n0$a;->d:LUf/n0;

    .line 2
    .line 3
    iget-object p0, p0, LUf/n0;->e:LUf/i0;

    .line 4
    .line 5
    iget p0, p0, LUf/i0;->c:I

    .line 6
    .line 7
    return p0
.end method
