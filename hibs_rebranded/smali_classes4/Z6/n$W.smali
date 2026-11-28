.class public LZ6/n$W;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ6/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "W"
.end annotation


# instance fields
.field public a:I

.field public b:[B

.field public c:[B

.field public d:LZ6/q;

.field public e:I

.field public f:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(I[B[BLZ6/q;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 3
    iput v0, p0, LZ6/n$W;->e:I

    .line 4
    iput p1, p0, LZ6/n$W;->a:I

    .line 5
    iput-object p2, p0, LZ6/n$W;->b:[B

    .line 6
    iput-object p3, p0, LZ6/n$W;->c:[B

    .line 7
    iput-object p4, p0, LZ6/n$W;->d:LZ6/q;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Runnable;)V
    .locals 1

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 9
    iput v0, p0, LZ6/n$W;->e:I

    .line 10
    iput-object p1, p0, LZ6/n$W;->f:Ljava/lang/Runnable;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Runnable;LZ6/n$k;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LZ6/n$W;-><init>(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static synthetic a(LZ6/n$W;)I
    .locals 0

    .line 1
    iget p0, p0, LZ6/n$W;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic b(LZ6/n$W;I)I
    .locals 0

    .line 1
    iput p1, p0, LZ6/n$W;->e:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic c(LZ6/n$W;)[B
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n$W;->b:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(LZ6/n$W;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n$W;->f:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(LZ6/n$W;)LZ6/q;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n$W;->d:LZ6/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(LZ6/n$W;)I
    .locals 0

    .line 1
    iget p0, p0, LZ6/n$W;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic g(LZ6/n$W;)[B
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n$W;->c:[B

    .line 2
    .line 3
    return-object p0
.end method
