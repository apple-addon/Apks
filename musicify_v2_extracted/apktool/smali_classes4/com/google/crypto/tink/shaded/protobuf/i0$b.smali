.class public final Lcom/google/crypto/tink/shaded/protobuf/i0$b;
.super Lcom/google/crypto/tink/shaded/protobuf/i0$f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/shaded/protobuf/i0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/crypto/tink/shaded/protobuf/i0<",
        "TK;TV;>.f;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lcom/google/crypto/tink/shaded/protobuf/i0;


# direct methods
.method public constructor <init>(Lcom/google/crypto/tink/shaded/protobuf/i0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/i0$b;->b:Lcom/google/crypto/tink/shaded/protobuf/i0;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/i0$f;-><init>(Lcom/google/crypto/tink/shaded/protobuf/i0;)V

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
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/i0$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/i0$b;->b:Lcom/google/crypto/tink/shaded/protobuf/i0;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/google/crypto/tink/shaded/protobuf/i0$a;-><init>(Lcom/google/crypto/tink/shaded/protobuf/i0;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
