.class public final Lz0/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/c1;


# instance fields
.field public final a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lz0/S;",
            "Lz0/Q;",
            ">;"
        }
    .end annotation
.end field

.field public b:Lz0/Q;


# direct methods
.method public constructor <init>(Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lz0/S;",
            "+",
            "Lz0/Q;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/P;->a:Loi/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 2

    .line 1
    sget-object v0, Lz0/V;->a:Lz0/S;

    .line 2
    .line 3
    iget-object v1, p0, Lz0/P;->a:Loi/l;

    .line 4
    .line 5
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lz0/Q;

    .line 10
    .line 11
    iput-object v0, p0, Lz0/P;->b:Lz0/Q;

    .line 12
    .line 13
    return-void
.end method

.method public final e()V
    .locals 0

    .line 1
    return-void
.end method

.method public final f()V
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/P;->b:Lz0/Q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lz0/Q;->dispose()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lz0/P;->b:Lz0/Q;

    .line 10
    .line 11
    return-void
.end method
