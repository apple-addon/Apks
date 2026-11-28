.class public Lz7/f$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/U$n;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz7/f$a;->f([B)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lr7/U$n<",
        "[B>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz7/f$a;


# direct methods
.method public constructor <init>(Lz7/f$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz7/f$a$a;->a:Lz7/f$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, [B

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz7/f$a$a;->b([B)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b([B)V
    .locals 3

    .line 1
    iget-object v0, p0, Lz7/f$a$a;->a:Lz7/f$a;

    .line 2
    .line 3
    iget-boolean v1, v0, Lz7/f$a;->b:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v0, v0, Lz7/f$a;->e:Lz7/f;

    .line 9
    .line 10
    iget-object v0, v0, Lz7/f;->k:Ljava/util/zip/CRC32;

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    invoke-virtual {v0, p1, v2, v1}, Ljava/util/zip/CRC32;->update([BII)V

    .line 14
    .line 15
    .line 16
    :cond_0
    sget-object v0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 17
    .line 18
    invoke-static {p1, v2, v0}, Lz7/f;->O([BILjava/nio/ByteOrder;)S

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    const v0, 0xffff

    .line 23
    .line 24
    .line 25
    and-int/2addr p1, v0

    .line 26
    iget-object v0, p0, Lz7/f$a$a;->a:Lz7/f$a;

    .line 27
    .line 28
    iget-object v0, v0, Lz7/f$a;->d:Lr7/U;

    .line 29
    .line 30
    new-instance v1, Lz7/f$a$a$a;

    .line 31
    .line 32
    invoke-direct {v1, p0}, Lz7/f$a$a$a;-><init>(Lz7/f$a$a;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p1, v1}, Lr7/U;->f(ILr7/U$n;)Lr7/U;

    .line 36
    .line 37
    .line 38
    return-void
.end method
