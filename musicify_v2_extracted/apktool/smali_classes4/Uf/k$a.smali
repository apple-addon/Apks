.class public final LUf/k$a;
.super LUf/g0$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LUf/g0$b<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LUf/k;


# direct methods
.method public constructor <init>(LUf/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUf/k$a;->a:LUf/k;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/AbstractSet;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LUf/k$a;->a:LUf/k;

    .line 2
    .line 3
    check-cast p0, LUf/h;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    new-instance v0, LUf/f;

    .line 9
    .line 10
    invoke-direct {v0, p0}, LUf/f;-><init>(LUf/h;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
