.class public final LRc/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LIc/k;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LIc/k<",
        "Ljava/nio/ByteBuffer;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LRc/n;


# direct methods
.method public constructor <init>(LRc/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRc/g;->a:LRc/n;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;LIc/i;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0
.end method

.method public final b(Ljava/lang/Object;IILIc/i;)LKc/v;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    new-instance v1, LRc/t$a;

    .line 4
    .line 5
    iget-object v0, p0, LRc/g;->a:LRc/n;

    .line 6
    .line 7
    iget-object p0, v0, LRc/n;->d:Ljava/util/ArrayList;

    .line 8
    .line 9
    iget-object v2, v0, LRc/n;->c:LLc/g;

    .line 10
    .line 11
    invoke-direct {v1, p1, p0, v2}, LRc/t$a;-><init>(Ljava/nio/ByteBuffer;Ljava/util/ArrayList;LLc/g;)V

    .line 12
    .line 13
    .line 14
    sget-object v5, LRc/n;->k:LRc/n$a;

    .line 15
    .line 16
    move v2, p2

    .line 17
    move v3, p3

    .line 18
    move-object v4, p4

    .line 19
    invoke-virtual/range {v0 .. v5}, LRc/n;->a(LRc/t;IILIc/i;LRc/n$b;)LRc/e;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
