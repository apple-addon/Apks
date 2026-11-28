.class public final Lw1/b;
.super Lo1/Y;
.source "MusicApp"

# interfaces
.implements Lw1/u;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "Lw1/f;",
        ">;",
        "Lw1/u;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lw1/b;",
        "Lo1/Y;",
        "Lw1/f;",
        "Lw1/u;",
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
.field public final a:Z

.field public final b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lw1/L;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p2, p0, Lw1/b;->a:Z

    .line 5
    .line 6
    iput-object p1, p0, Lw1/b;->b:Loi/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 3

    .line 1
    new-instance v0, Lw1/f;

    .line 2
    .line 3
    iget-boolean v1, p0, Lw1/b;->a:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object p0, p0, Lw1/b;->b:Loi/l;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, Lw1/f;-><init>(Loi/l;ZZ)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 1

    .line 1
    check-cast p1, Lw1/f;

    .line 2
    .line 3
    iget-boolean v0, p0, Lw1/b;->a:Z

    .line 4
    .line 5
    iput-boolean v0, p1, Lw1/f;->L:Z

    .line 6
    .line 7
    iget-object p0, p0, Lw1/b;->b:Loi/l;

    .line 8
    .line 9
    iput-object p0, p1, Lw1/f;->Q:Loi/l;

    .line 10
    .line 11
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, Lw1/b;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_1
    check-cast p1, Lw1/b;

    .line 10
    .line 11
    iget-boolean v0, p1, Lw1/b;->a:Z

    .line 12
    .line 13
    iget-boolean v1, p0, Lw1/b;->a:Z

    .line 14
    .line 15
    if-eq v1, v0, :cond_2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_2
    iget-object p0, p0, Lw1/b;->b:Loi/l;

    .line 19
    .line 20
    iget-object p1, p1, Lw1/b;->b:Loi/l;

    .line 21
    .line 22
    if-eq p0, p1, :cond_3

    .line 23
    .line 24
    :goto_0
    const/4 p0, 0x0

    .line 25
    return p0

    .line 26
    :cond_3
    :goto_1
    const/4 p0, 0x1

    .line 27
    return p0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw1/b;->a:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object p0, p0, Lw1/b;->b:Loi/l;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    return p0
.end method

.method public final u()Lw1/q;
    .locals 2

    .line 1
    new-instance v0, Lw1/q;

    .line 2
    .line 3
    invoke-direct {v0}, Lw1/q;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-boolean v1, p0, Lw1/b;->a:Z

    .line 7
    .line 8
    iput-boolean v1, v0, Lw1/q;->c:Z

    .line 9
    .line 10
    iget-object p0, p0, Lw1/b;->b:Loi/l;

    .line 11
    .line 12
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    return-object v0
.end method
