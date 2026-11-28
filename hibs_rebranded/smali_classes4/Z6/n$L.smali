.class public LZ6/n$L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n;->q1(LZ6/q;LZ6/q;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LZ6/q;

.field public final synthetic c:[B

.field public final synthetic d:I

.field public final synthetic e:LZ6/q;

.field public final synthetic f:LZ6/n;


# direct methods
.method public constructor <init>(LZ6/n;ILZ6/q;[BILZ6/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/n$L;->f:LZ6/n;

    .line 2
    .line 3
    iput p2, p0, LZ6/n$L;->a:I

    .line 4
    .line 5
    iput-object p3, p0, LZ6/n$L;->b:LZ6/q;

    .line 6
    .line 7
    iput-object p4, p0, LZ6/n$L;->c:[B

    .line 8
    .line 9
    iput p5, p0, LZ6/n$L;->d:I

    .line 10
    .line 11
    iput-object p6, p0, LZ6/n$L;->e:LZ6/q;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public onFaild(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, LZ6/n$L;->f:LZ6/n;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "write failed: "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v1, p0, LZ6/n$L;->b:LZ6/q;

    .line 21
    .line 22
    iget-object v2, p0, LZ6/n$L;->e:LZ6/q;

    .line 23
    .line 24
    iget v3, p0, LZ6/n$L;->a:I

    .line 25
    .line 26
    invoke-static {v0, p1, v1, v2, v3}, LZ6/n;->O(LZ6/n;Ljava/lang/String;LZ6/q;LZ6/q;I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public onSuccess()V
    .locals 4

    .line 1
    iget-object v0, p0, LZ6/n$L;->f:LZ6/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x4

    .line 5
    new-array v2, v2, [B

    .line 6
    .line 7
    fill-array-data v2, :array_0

    .line 8
    .line 9
    .line 10
    new-instance v3, LZ6/n$L$a;

    .line 11
    .line 12
    invoke-direct {v3, p0}, LZ6/n$L$a;-><init>(LZ6/n$L;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v2, v1, v1, v3}, LZ6/n;->u(LZ6/n;[BIILZ6/d;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :array_0
    .array-data 1
        0x24t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method
