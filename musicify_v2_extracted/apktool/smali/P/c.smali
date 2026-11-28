.class public final LP/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/s0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LRe/c4;Ljava/lang/String;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LP/c;->a:Ljava/lang/Object;

    iput-object p3, p0, LP/c;->b:Ljava/lang/Object;

    iput-object p1, p0, LP/c;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LX/d;LX/r;LX/O;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LP/c;->a:Ljava/lang/Object;

    iput-object p2, p0, LP/c;->b:Ljava/lang/Object;

    iput-object p3, p0, LP/c;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;ILjava/io/IOException;[BLjava/util/Map;)V
    .locals 7

    .line 1
    iget-object p1, p0, LP/c;->b:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v6, p1

    .line 4
    check-cast v6, Ljava/util/ArrayList;

    .line 5
    .line 6
    iget-object p1, p0, LP/c;->c:Ljava/lang/Object;

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, LRe/c4;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    iget-object p0, p0, LP/c;->a:Ljava/lang/Object;

    .line 13
    .line 14
    move-object v5, p0

    .line 15
    check-cast v5, Ljava/lang/String;

    .line 16
    .line 17
    move v2, p2

    .line 18
    move-object v3, p3

    .line 19
    move-object v4, p4

    .line 20
    invoke-virtual/range {v0 .. v6}, LRe/c4;->C(ZILjava/io/IOException;[BLjava/lang/String;Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
