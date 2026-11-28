.class public final LRf/o;
.super LRf/m;
.source "MusicApp"


# static fields
.field public static final f:[Ljava/lang/Object;

.field public static final g:LRf/o;


# instance fields
.field public final transient d:[Ljava/lang/Object;

.field public final transient e:[Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    sput-object v0, LRf/o;->f:[Ljava/lang/Object;

    .line 5
    .line 6
    new-instance v1, LRf/o;

    .line 7
    .line 8
    invoke-direct {v1, v0, v0}, LRf/o;-><init>([Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    sput-object v1, LRf/o;->g:LRf/o;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>([Ljava/lang/Object;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LRf/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRf/o;->d:[Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LRf/o;->e:[Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, LRf/o;->e:[Ljava/lang/Object;

    .line 4
    .line 5
    array-length p0, p0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method public final d([Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p0, p0, LRf/o;->d:[Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p0, v0, p1, v0, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final e()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final f()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final g()[Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LRf/o;->d:[Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    iget-object v0, p0, LRf/m;->b:LRf/l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LRf/l;->b:LRf/j;

    .line 6
    .line 7
    sget-object v0, LRf/n;->d:LRf/n;

    .line 8
    .line 9
    iput-object v0, p0, LRf/m;->b:LRf/l;

    .line 10
    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    invoke-virtual {v0, p0}, LRf/l;->q(I)LRf/j;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final n()LRf/j;
    .locals 1

    .line 1
    iget-object v0, p0, LRf/m;->b:LRf/l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LRf/l;->b:LRf/j;

    .line 6
    .line 7
    sget-object v0, LRf/n;->d:LRf/n;

    .line 8
    .line 9
    iput-object v0, p0, LRf/m;->b:LRf/l;

    .line 10
    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    invoke-virtual {v0, p0}, LRf/l;->q(I)LRf/j;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final q()V
    .locals 0

    .line 1
    return-void
.end method

.method public final size()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
