.class public LF3/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:C

.field public final b:C

.field public final c:C


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/16 v0, 0x3a

    const/16 v1, 0x2c

    .line 2
    invoke-direct {p0, v0, v1, v1}, LF3/m;-><init>(CCC)V

    return-void
.end method

.method public constructor <init>(CCC)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-char p1, p0, LF3/m;->a:C

    .line 5
    iput-char p2, p0, LF3/m;->b:C

    .line 6
    iput-char p3, p0, LF3/m;->c:C

    return-void
.end method

.method public static a()LF3/m;
    .locals 1

    .line 1
    new-instance v0, LF3/m;

    .line 2
    .line 3
    invoke-direct {v0}, LF3/m;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public b()C
    .locals 1

    .line 1
    iget-char v0, p0, LF3/m;->c:C

    .line 2
    .line 3
    return v0
.end method

.method public c()C
    .locals 1

    .line 1
    iget-char v0, p0, LF3/m;->b:C

    .line 2
    .line 3
    return v0
.end method

.method public d()C
    .locals 1

    .line 1
    iget-char v0, p0, LF3/m;->a:C

    .line 2
    .line 3
    return v0
.end method

.method public e(C)LF3/m;
    .locals 3

    .line 1
    iget-char v0, p0, LF3/m;->c:C

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LF3/m;

    .line 8
    .line 9
    iget-char v1, p0, LF3/m;->a:C

    .line 10
    .line 11
    iget-char v2, p0, LF3/m;->b:C

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, p1}, LF3/m;-><init>(CCC)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-object v0
.end method

.method public f(C)LF3/m;
    .locals 3

    .line 1
    iget-char v0, p0, LF3/m;->b:C

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LF3/m;

    .line 8
    .line 9
    iget-char v1, p0, LF3/m;->a:C

    .line 10
    .line 11
    iget-char v2, p0, LF3/m;->c:C

    .line 12
    .line 13
    invoke-direct {v0, v1, p1, v2}, LF3/m;-><init>(CCC)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-object v0
.end method

.method public g(C)LF3/m;
    .locals 3

    .line 1
    iget-char v0, p0, LF3/m;->a:C

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LF3/m;

    .line 8
    .line 9
    iget-char v1, p0, LF3/m;->b:C

    .line 10
    .line 11
    iget-char v2, p0, LF3/m;->c:C

    .line 12
    .line 13
    invoke-direct {v0, p1, v1, v2}, LF3/m;-><init>(CCC)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-object v0
.end method
