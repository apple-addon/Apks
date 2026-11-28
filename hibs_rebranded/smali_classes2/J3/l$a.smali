.class public LJ3/l$a;
.super Lz3/c$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ3/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic f:LJ3/l;


# direct methods
.method public constructor <init>(LJ3/l;Ljava/io/InputStream;[B)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ3/l$a;->f:LJ3/l;

    .line 2
    invoke-direct {p0, p2, p3}, Lz3/c$a;-><init>(Ljava/io/InputStream;[B)V

    return-void
.end method

.method public constructor <init>(LJ3/l;[B)V
    .locals 0

    .line 3
    iput-object p1, p0, LJ3/l$a;->f:LJ3/l;

    .line 4
    invoke-direct {p0, p2}, Lz3/c$a;-><init>([B)V

    return-void
.end method

.method public constructor <init>(LJ3/l;[BII)V
    .locals 0

    .line 5
    iput-object p1, p0, LJ3/l$a;->f:LJ3/l;

    .line 6
    invoke-direct {p0, p2, p3, p4}, Lz3/c$a;-><init>([BII)V

    return-void
.end method


# virtual methods
.method public d(LG3/v;Lz3/d;)LJ3/l$b;
    .locals 8

    .line 1
    new-instance v7, LJ3/l$b;

    .line 2
    .line 3
    iget-object v1, p0, Lz3/c$a;->a:Ljava/io/InputStream;

    .line 4
    .line 5
    iget-object v2, p0, Lz3/c$a;->b:[B

    .line 6
    .line 7
    iget v3, p0, Lz3/c$a;->c:I

    .line 8
    .line 9
    iget v0, p0, Lz3/c$a;->d:I

    .line 10
    .line 11
    sub-int v4, v0, v3

    .line 12
    .line 13
    move-object v0, v7

    .line 14
    move-object v5, p1

    .line 15
    move-object v6, p2

    .line 16
    invoke-direct/range {v0 .. v6}, LJ3/l$b;-><init>(Ljava/io/InputStream;[BIILG3/v;Lz3/d;)V

    .line 17
    .line 18
    .line 19
    return-object v7
.end method
