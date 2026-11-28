.class public final LOh/b$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LOh/m;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LOh/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:I

.field public final b:[LOh/b$c;

.field public c:J


# direct methods
.method public constructor <init>(ILOh/i;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LOh/b$b;->a:I

    .line 5
    .line 6
    new-array v0, p1, [LOh/b$c;

    .line 7
    .line 8
    iput-object v0, p0, LOh/b$b;->b:[LOh/b$c;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-ge v0, p1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, LOh/b$b;->b:[LOh/b$c;

    .line 14
    .line 15
    new-instance v2, LOh/b$c;

    .line 16
    .line 17
    invoke-direct {v2, p2}, LOh/h;-><init>(LOh/i;)V

    .line 18
    .line 19
    .line 20
    aput-object v2, v1, v0

    .line 21
    .line 22
    add-int/lit8 v0, v0, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method


# virtual methods
.method public final a(ILLh/c$b;)V
    .locals 8

    .line 1
    iget-object v0, p2, LLh/c$b;->c:LLh/c;

    .line 2
    .line 3
    iget-object v1, p2, LLh/c$b;->b:[Lzk/b;

    .line 4
    .line 5
    iget-object p2, p2, LLh/c$b;->a:[Lzk/b;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    iget v3, p0, LOh/b$b;->a:I

    .line 9
    .line 10
    if-nez v3, :cond_1

    .line 11
    .line 12
    :goto_0
    if-ge v2, p1, :cond_0

    .line 13
    .line 14
    sget-object p0, LOh/b;->g:LOh/b$c;

    .line 15
    .line 16
    invoke-virtual {v0, v2, p2, v1, p0}, LLh/c;->h1(I[Lzk/b;[Lzk/b;Lzh/l$b;)V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void

    .line 23
    :cond_1
    iget-wide v4, p0, LOh/b$b;->c:J

    .line 24
    .line 25
    long-to-int v4, v4

    .line 26
    rem-int/2addr v4, v3

    .line 27
    move v5, v2

    .line 28
    :goto_1
    if-ge v5, p1, :cond_3

    .line 29
    .line 30
    new-instance v6, LOh/b$a;

    .line 31
    .line 32
    iget-object v7, p0, LOh/b$b;->b:[LOh/b$c;

    .line 33
    .line 34
    aget-object v7, v7, v4

    .line 35
    .line 36
    invoke-direct {v6, v7}, LOh/b$a;-><init>(LOh/b$c;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v5, p2, v1, v6}, LLh/c;->h1(I[Lzk/b;[Lzk/b;Lzh/l$b;)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v4, v4, 0x1

    .line 43
    .line 44
    if-ne v4, v3, :cond_2

    .line 45
    .line 46
    move v4, v2

    .line 47
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    int-to-long p1, v4

    .line 51
    iput-wide p1, p0, LOh/b$b;->c:J

    .line 52
    .line 53
    return-void
.end method

.method public final b()LOh/b$c;
    .locals 5

    .line 1
    iget v0, p0, LOh/b$b;->a:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p0, LOh/b;->g:LOh/b$c;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-wide v1, p0, LOh/b$b;->c:J

    .line 9
    .line 10
    const-wide/16 v3, 0x1

    .line 11
    .line 12
    add-long/2addr v3, v1

    .line 13
    iput-wide v3, p0, LOh/b$b;->c:J

    .line 14
    .line 15
    int-to-long v3, v0

    .line 16
    rem-long/2addr v1, v3

    .line 17
    long-to-int v0, v1

    .line 18
    iget-object p0, p0, LOh/b$b;->b:[LOh/b$c;

    .line 19
    .line 20
    aget-object p0, p0, v0

    .line 21
    .line 22
    return-object p0
.end method
