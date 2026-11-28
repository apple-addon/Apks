.class public final LT0/t;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "LT0/J;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LT0/t;",
        "Lo1/Y;",
        "LT0/J;",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final synthetic a:LT0/s;


# direct methods
.method public constructor <init>(LT0/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT0/t;->a:LT0/s;

    .line 2
    .line 3
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 0

    .line 1
    iget-object p0, p0, LT0/t;->a:LT0/s;

    .line 2
    .line 3
    iget-object p0, p0, LT0/s;->c:LT0/J;

    .line 4
    .line 5
    return-object p0
.end method

.method public final bridge synthetic c(LO0/i$c;)V
    .locals 0

    .line 1
    check-cast p1, LT0/J;

    .line 2
    .line 3
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LT0/t;->a:LT0/s;

    .line 2
    .line 3
    iget-object p0, p0, LT0/s;->c:LT0/J;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
