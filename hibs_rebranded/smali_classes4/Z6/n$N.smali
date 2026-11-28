.class public LZ6/n$N;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n;->f0(IILZ6/q;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/q;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:LZ6/n;


# direct methods
.method public constructor <init>(LZ6/n;LZ6/q;III)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/n$N;->e:LZ6/n;

    .line 2
    .line 3
    iput-object p2, p0, LZ6/n$N;->a:LZ6/q;

    .line 4
    .line 5
    iput p3, p0, LZ6/n$N;->b:I

    .line 6
    .line 7
    iput p4, p0, LZ6/n$N;->c:I

    .line 8
    .line 9
    iput p5, p0, LZ6/n$N;->d:I

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onFaild(Ljava/lang/String;)V
    .locals 6

    .line 1
    iget-object v0, p0, LZ6/n$N;->e:LZ6/n;

    .line 2
    .line 3
    iget v1, p0, LZ6/n$N;->b:I

    .line 4
    .line 5
    iget v2, p0, LZ6/n$N;->c:I

    .line 6
    .line 7
    new-instance v3, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v4, "write failed: "

    .line 13
    .line 14
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    iget-object v4, p0, LZ6/n$N;->a:LZ6/q;

    .line 25
    .line 26
    iget v5, p0, LZ6/n$N;->d:I

    .line 27
    .line 28
    invoke-static/range {v0 .. v5}, LZ6/n;->P(LZ6/n;IILjava/lang/String;LZ6/q;I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onSuccess()V
    .locals 4

    .line 1
    iget-object v0, p0, LZ6/n$N;->e:LZ6/n;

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
    new-instance v3, LZ6/n$N$a;

    .line 11
    .line 12
    invoke-direct {v3, p0}, LZ6/n$N$a;-><init>(LZ6/n$N;)V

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
        0x25t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method
