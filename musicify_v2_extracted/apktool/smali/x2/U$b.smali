.class public abstract Lx2/U$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx2/U;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "b"
.end annotation


# instance fields
.field public final a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lx2/U$b;->a:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lx2/U;)V
    .locals 0

    .line 1
    return-void
.end method

.method public b()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract c(Lx2/V;Ljava/util/List;)Lx2/V;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx2/V;",
            "Ljava/util/List<",
            "Lx2/U;",
            ">;)",
            "Lx2/V;"
        }
    .end annotation
.end method

.method public abstract d(Lx2/U;Lx2/U$a;)Lx2/U$a;
.end method
