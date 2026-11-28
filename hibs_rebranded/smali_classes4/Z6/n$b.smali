.class public LZ6/n$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n;->m1(I[B[BZIILZ6/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:[B

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:[B

.field public final synthetic f:I

.field public final synthetic g:LZ6/d;

.field public final synthetic h:LZ6/n;


# direct methods
.method public constructor <init>(LZ6/n;Z[BII[BILZ6/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/n$b;->h:LZ6/n;

    .line 2
    .line 3
    iput-boolean p2, p0, LZ6/n$b;->a:Z

    .line 4
    .line 5
    iput-object p3, p0, LZ6/n$b;->b:[B

    .line 6
    .line 7
    iput p4, p0, LZ6/n$b;->c:I

    .line 8
    .line 9
    iput p5, p0, LZ6/n$b;->d:I

    .line 10
    .line 11
    iput-object p6, p0, LZ6/n$b;->e:[B

    .line 12
    .line 13
    iput p7, p0, LZ6/n$b;->f:I

    .line 14
    .line 15
    iput-object p8, p0, LZ6/n$b;->g:LZ6/d;

    .line 16
    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic a(LZ6/n$b;Z[BII[BILZ6/d;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p7}, LZ6/n$b;->b(Z[BII[BILZ6/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic b(Z[BII[BILZ6/d;)V
    .locals 12

    .line 1
    move-object v9, p0

    .line 2
    iget-object v10, v9, LZ6/n$b;->h:LZ6/n;

    .line 3
    .line 4
    new-instance v11, LZ6/n$b$a;

    .line 5
    .line 6
    move-object v0, v11

    .line 7
    move-object v1, p0

    .line 8
    move v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move/from16 v5, p4

    .line 12
    .line 13
    move-object/from16 v6, p5

    .line 14
    .line 15
    move/from16 v7, p6

    .line 16
    .line 17
    move-object/from16 v8, p7

    .line 18
    .line 19
    invoke-direct/range {v0 .. v8}, LZ6/n$b$a;-><init>(LZ6/n$b;Z[BII[BILZ6/d;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v10, v11}, LZ6/n;->c1(LZ6/d;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onFaild(Ljava/lang/String;)V
    .locals 10

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "sendCommand write failed (attempt "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, LZ6/n$b;->c:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "): "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "UsbHidDeviceManager"

    .line 29
    .line 30
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget v0, p0, LZ6/n$b;->c:I

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    if-ge v0, v2, :cond_0

    .line 37
    .line 38
    const-string p1, "sendCommand retrying after write failure..."

    .line 39
    .line 40
    invoke-static {v1, p1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object v2, p0, LZ6/n$b;->h:LZ6/n;

    .line 44
    .line 45
    iget v3, p0, LZ6/n$b;->d:I

    .line 46
    .line 47
    iget-object v4, p0, LZ6/n$b;->b:[B

    .line 48
    .line 49
    iget-object v5, p0, LZ6/n$b;->e:[B

    .line 50
    .line 51
    iget-boolean v6, p0, LZ6/n$b;->a:Z

    .line 52
    .line 53
    iget p1, p0, LZ6/n$b;->c:I

    .line 54
    .line 55
    add-int/lit8 v7, p1, 0x1

    .line 56
    .line 57
    iget v8, p0, LZ6/n$b;->f:I

    .line 58
    .line 59
    iget-object v9, p0, LZ6/n$b;->g:LZ6/d;

    .line 60
    .line 61
    invoke-static/range {v2 .. v9}, LZ6/n;->k(LZ6/n;I[B[BZIILZ6/d;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    iget-object v0, p0, LZ6/n$b;->g:LZ6/d;

    .line 66
    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    new-instance v1, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v2, "Write failed after 3 retries: "

    .line 75
    .line 76
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-interface {v0, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :cond_1
    :goto_0
    return-void
.end method

.method public onSuccess()V
    .locals 10

    .line 1
    iget-boolean v2, p0, LZ6/n$b;->a:Z

    .line 2
    .line 3
    iget-object v3, p0, LZ6/n$b;->b:[B

    .line 4
    .line 5
    iget v4, p0, LZ6/n$b;->c:I

    .line 6
    .line 7
    iget v5, p0, LZ6/n$b;->d:I

    .line 8
    .line 9
    iget-object v6, p0, LZ6/n$b;->e:[B

    .line 10
    .line 11
    iget v7, p0, LZ6/n$b;->f:I

    .line 12
    .line 13
    iget-object v8, p0, LZ6/n$b;->g:LZ6/d;

    .line 14
    .line 15
    new-instance v9, LZ6/o;

    .line 16
    .line 17
    move-object v0, v9

    .line 18
    move-object v1, p0

    .line 19
    invoke-direct/range {v0 .. v8}, LZ6/o;-><init>(LZ6/n$b;Z[BII[BILZ6/d;)V

    .line 20
    .line 21
    .line 22
    iget v0, p0, LZ6/n$b;->f:I

    .line 23
    .line 24
    if-lez v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, LZ6/n$b;->h:LZ6/n;

    .line 27
    .line 28
    invoke-static {v0}, LZ6/n;->v(LZ6/n;)Landroid/os/Handler;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget v1, p0, LZ6/n$b;->f:I

    .line 33
    .line 34
    int-to-long v1, v1

    .line 35
    invoke-virtual {v0, v9, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-interface {v9}, Ljava/lang/Runnable;->run()V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void
.end method
