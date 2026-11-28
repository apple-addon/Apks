.class public final LX9/r;
.super LX9/b;
.source "SourceFile"


# instance fields
.field public e:LX9/v;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LX9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LX9/v;->e()LX9/v;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, LX9/r;->e:LX9/v;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public f(IILjava/nio/ByteBuffer;)LX9/r;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LX9/b;->b(IILjava/nio/ByteBuffer;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public g(I)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, LX9/b;->a(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, LX9/b;->d:Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    iget-object v1, p0, LX9/r;->e:LX9/v;

    .line 8
    .line 9
    invoke-static {p1, v0, v1}, LX9/t;->i(ILjava/nio/ByteBuffer;LX9/v;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
