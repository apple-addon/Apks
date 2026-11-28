.class public Li1/W;
.super Lh1/L;
.source "SourceFile"


# annotations
.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->b:Lf/c0$a;
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/util/UUID;Lr1/w;Ljava/util/Set;)V
    .locals 0
    .param p1    # Ljava/util/UUID;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lr1/w;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Ljava/util/Set;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "id",
            "workSpec",
            "tags"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            "Lr1/w;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lh1/L;-><init>(Ljava/util/UUID;Lr1/w;Ljava/util/Set;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
