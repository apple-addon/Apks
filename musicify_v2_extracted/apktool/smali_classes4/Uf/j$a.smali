.class public LUf/j$a;
.super LUf/c0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LUf/c0<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LUf/j;


# direct methods
.method public constructor <init>(LUf/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUf/j$a;->a:LUf/j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LUf/j$a;->a:LUf/j;

    .line 2
    .line 3
    invoke-virtual {p0}, LUf/j;->h()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
