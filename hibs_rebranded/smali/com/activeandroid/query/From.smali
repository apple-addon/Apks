.class public final Lcom/activeandroid/query/From;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/activeandroid/query/Sqlable;


# static fields
.field private static cachedExecuteResult:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "+",
            "Lcom/activeandroid/Model;",
            ">;>;"
        }
    .end annotation
.end field


# instance fields
.field private mAlias:Ljava/lang/String;

.field private mArguments:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private mGroupBy:Ljava/lang/String;

.field private mHaving:Ljava/lang/String;

.field private mJoins:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/activeandroid/query/Join;",
            ">;"
        }
    .end annotation
.end field

.field private mLimit:Ljava/lang/String;

.field private mOffset:Ljava/lang/String;

.field private mOrderBy:Ljava/lang/String;

.field private mQueryBase:Lcom/activeandroid/query/Sqlable;

.field private mType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/Model;",
            ">;"
        }
    .end annotation
.end field

.field private final mWhere:Ljava/lang/StringBuilder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/util/LruCache;

    .line 2
    .line 3
    const/16 v1, 0xbb8

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/activeandroid/query/From;->cachedExecuteResult:Landroid/util/LruCache;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;Lcom/activeandroid/query/Sqlable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/Model;",
            ">;",
            "Lcom/activeandroid/query/Sqlable;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/activeandroid/query/From;->mWhere:Ljava/lang/StringBuilder;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/activeandroid/query/From;->mType:Ljava/lang/Class;

    .line 12
    .line 13
    new-instance p1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lcom/activeandroid/query/From;->mJoins:Ljava/util/List;

    .line 19
    .line 20
    iput-object p2, p0, Lcom/activeandroid/query/From;->mQueryBase:Lcom/activeandroid/query/Sqlable;

    .line 21
    .line 22
    new-instance p1, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lcom/activeandroid/query/From;->mJoins:Ljava/util/List;

    .line 28
    .line 29
    new-instance p1, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/activeandroid/query/From;->mArguments:Ljava/util/List;

    .line 35
    .line 36
    return-void
.end method

.method private addFrom(Ljava/lang/StringBuilder;)V
    .locals 2

    .line 1
    const-string v0, "FROM "

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/activeandroid/query/From;->mType:Ljava/lang/Class;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/activeandroid/Cache;->getTableName(Ljava/lang/Class;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, " "

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/activeandroid/query/From;->mAlias:Ljava/lang/String;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    const-string v1, "AS "

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/activeandroid/query/From;->mAlias:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method private addGroupBy(Ljava/lang/StringBuilder;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/activeandroid/query/From;->mGroupBy:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "GROUP BY "

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/activeandroid/query/From;->mGroupBy:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, " "

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private addHaving(Ljava/lang/StringBuilder;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/activeandroid/query/From;->mHaving:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "HAVING "

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/activeandroid/query/From;->mHaving:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, " "

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private addJoins(Ljava/lang/StringBuilder;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/activeandroid/query/From;->mJoins:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/activeandroid/query/Join;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/activeandroid/query/Join;->toSql()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method private addLimit(Ljava/lang/StringBuilder;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/activeandroid/query/From;->mLimit:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "LIMIT "

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/activeandroid/query/From;->mLimit:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, " "

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private addOffset(Ljava/lang/StringBuilder;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/activeandroid/query/From;->mOffset:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "OFFSET "

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/activeandroid/query/From;->mOffset:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, " "

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private addOrderBy(Ljava/lang/StringBuilder;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/activeandroid/query/From;->mOrderBy:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "ORDER BY "

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/activeandroid/query/From;->mOrderBy:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, " "

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private addWhere(Ljava/lang/StringBuilder;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/activeandroid/query/From;->mWhere:Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "WHERE "

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/activeandroid/query/From;->mWhere:Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v0, " "

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method private sqlString(Ljava/lang/StringBuilder;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {}, Lcom/activeandroid/util/Log;->isEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, " "

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v1, ","

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->getArguments()[Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v1, v2}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;[Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Lcom/activeandroid/util/Log;->v(Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    :cond_0
    return-object p1
.end method


# virtual methods
.method public addArguments([Ljava/lang/Object;)V
    .locals 5

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_2

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 12
    .line 13
    if-eq v3, v4, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const-class v4, Ljava/lang/Boolean;

    .line 20
    .line 21
    if-ne v3, v4, :cond_1

    .line 22
    .line 23
    :cond_0
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    :cond_1
    iget-object v3, p0, Lcom/activeandroid/query/From;->mArguments:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    return-void
.end method

.method public and(Ljava/lang/String;)Lcom/activeandroid/query/From;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;)Lcom/activeandroid/query/From;

    move-result-object p1

    return-object p1
.end method

.method public varargs and(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    move-result-object p1

    return-object p1
.end method

.method public as(Ljava/lang/String;)Lcom/activeandroid/query/From;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/activeandroid/query/From;->mAlias:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public count()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->toCountSql()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->getArguments()[Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lcom/activeandroid/util/SQLiteUtils;->intQuery(Ljava/lang/String;[Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public crossJoin(Ljava/lang/Class;)Lcom/activeandroid/query/Join;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/Model;",
            ">;)",
            "Lcom/activeandroid/query/Join;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/activeandroid/query/Join;

    .line 2
    .line 3
    sget-object v1, Lcom/activeandroid/query/Join$JoinType;->CROSS:Lcom/activeandroid/query/Join$JoinType;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1}, Lcom/activeandroid/query/Join;-><init>(Lcom/activeandroid/query/From;Ljava/lang/Class;Lcom/activeandroid/query/Join$JoinType;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/activeandroid/query/From;->mJoins:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public disposeCache()V
    .locals 1

    .line 1
    sget-object v0, Lcom/activeandroid/query/From;->cachedExecuteResult:Landroid/util/LruCache;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public execute()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/activeandroid/Model;",
            ">()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/activeandroid/query/From;->mQueryBase:Lcom/activeandroid/query/Sqlable;

    .line 2
    .line 3
    instance-of v0, v0, Lcom/activeandroid/query/Select;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->toSql()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->getArguments()[Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sget-object v1, Lcom/activeandroid/query/From;->cachedExecuteResult:Landroid/util/LruCache;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    sget-object v1, Lcom/activeandroid/query/From;->cachedExecuteResult:Landroid/util/LruCache;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Ljava/util/List;

    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 52
    .line 53
    .line 54
    iget-object v1, p0, Lcom/activeandroid/query/From;->mType:Ljava/lang/Class;

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->toSql()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->getArguments()[Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-static {v1, v2, v3}, Lcom/activeandroid/util/SQLiteUtils;->rawQuery(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    sget-object v2, Lcom/activeandroid/query/From;->cachedExecuteResult:Landroid/util/LruCache;

    .line 69
    .line 70
    invoke-virtual {v2, v0, v1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_1
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->toSql()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->getArguments()[Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-static {v0, v1}, Lcom/activeandroid/util/SQLiteUtils;->execSql(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-static {}, Lcom/activeandroid/Cache;->getContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object v1, p0, Lcom/activeandroid/query/From;->mType:Ljava/lang/Class;

    .line 94
    .line 95
    const/4 v2, 0x0

    .line 96
    invoke-static {v1, v2}, Lcom/activeandroid/content/ContentProvider;->createUri(Ljava/lang/Class;Ljava/lang/Long;)Landroid/net/Uri;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentResolver;->notifyChange(Landroid/net/Uri;Landroid/database/ContentObserver;)V

    .line 101
    .line 102
    .line 103
    return-object v2
.end method

.method public executeSingle()Lcom/activeandroid/Model;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/activeandroid/Model;",
            ">()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/activeandroid/query/From;->mQueryBase:Lcom/activeandroid/query/Sqlable;

    .line 2
    .line 3
    instance-of v0, v0, Lcom/activeandroid/query/Select;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/activeandroid/query/From;->mType:Ljava/lang/Class;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->toSql()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->getArguments()[Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v0, v1, v2}, Lcom/activeandroid/util/SQLiteUtils;->rawQuerySingle(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/String;)Lcom/activeandroid/Model;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0

    .line 26
    :cond_0
    invoke-virtual {p0, v1}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/activeandroid/query/From;->mType:Ljava/lang/Class;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->toSql()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->getArguments()[Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-static {v0, v1, v2}, Lcom/activeandroid/util/SQLiteUtils;->rawQuerySingle(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/String;)Lcom/activeandroid/Model;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lcom/activeandroid/Model;->delete()V

    .line 44
    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    return-object v0
.end method

.method public exists()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->toExistsSql()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->getArguments()[Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lcom/activeandroid/util/SQLiteUtils;->intQuery(Ljava/lang/String;[Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    return v0
.end method

.method public getArguments()[Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/activeandroid/query/From;->mArguments:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-array v1, v0, [Ljava/lang/String;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v0, :cond_0

    .line 11
    .line 12
    iget-object v3, p0, Lcom/activeandroid/query/From;->mArguments:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    aput-object v3, v1, v2

    .line 23
    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-object v1
.end method

.method public groupBy(Ljava/lang/String;)Lcom/activeandroid/query/From;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/activeandroid/query/From;->mGroupBy:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public having(Ljava/lang/String;)Lcom/activeandroid/query/From;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/activeandroid/query/From;->mHaving:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public innerJoin(Ljava/lang/Class;)Lcom/activeandroid/query/Join;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/Model;",
            ">;)",
            "Lcom/activeandroid/query/Join;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/activeandroid/query/Join;

    .line 2
    .line 3
    sget-object v1, Lcom/activeandroid/query/Join$JoinType;->INNER:Lcom/activeandroid/query/Join$JoinType;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1}, Lcom/activeandroid/query/Join;-><init>(Lcom/activeandroid/query/From;Ljava/lang/Class;Lcom/activeandroid/query/Join$JoinType;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/activeandroid/query/From;->mJoins:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public join(Ljava/lang/Class;)Lcom/activeandroid/query/Join;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/Model;",
            ">;)",
            "Lcom/activeandroid/query/Join;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/activeandroid/query/Join;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lcom/activeandroid/query/Join;-><init>(Lcom/activeandroid/query/From;Ljava/lang/Class;Lcom/activeandroid/query/Join$JoinType;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/activeandroid/query/From;->mJoins:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public leftJoin(Ljava/lang/Class;)Lcom/activeandroid/query/Join;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/Model;",
            ">;)",
            "Lcom/activeandroid/query/Join;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/activeandroid/query/Join;

    .line 2
    .line 3
    sget-object v1, Lcom/activeandroid/query/Join$JoinType;->LEFT:Lcom/activeandroid/query/Join$JoinType;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1}, Lcom/activeandroid/query/Join;-><init>(Lcom/activeandroid/query/From;Ljava/lang/Class;Lcom/activeandroid/query/Join$JoinType;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/activeandroid/query/From;->mJoins:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public limit(I)Lcom/activeandroid/query/From;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/activeandroid/query/From;->limit(Ljava/lang/String;)Lcom/activeandroid/query/From;

    move-result-object p1

    return-object p1
.end method

.method public limit(Ljava/lang/String;)Lcom/activeandroid/query/From;
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/activeandroid/query/From;->mLimit:Ljava/lang/String;

    return-object p0
.end method

.method public offset(I)Lcom/activeandroid/query/From;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/activeandroid/query/From;->offset(Ljava/lang/String;)Lcom/activeandroid/query/From;

    move-result-object p1

    return-object p1
.end method

.method public offset(Ljava/lang/String;)Lcom/activeandroid/query/From;
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/activeandroid/query/From;->mOffset:Ljava/lang/String;

    return-object p0
.end method

.method public or(Ljava/lang/String;)Lcom/activeandroid/query/From;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/activeandroid/query/From;->mWhere:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    if-lez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/activeandroid/query/From;->mWhere:Ljava/lang/StringBuilder;

    const-string v1, " OR "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/activeandroid/query/From;->mWhere:Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-object p0
.end method

.method public varargs or(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;
    .locals 0

    .line 4
    invoke-virtual {p0, p1}, Lcom/activeandroid/query/From;->or(Ljava/lang/String;)Lcom/activeandroid/query/From;

    move-result-object p1

    invoke-virtual {p1, p2}, Lcom/activeandroid/query/From;->addArguments([Ljava/lang/Object;)V

    return-object p0
.end method

.method public orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/activeandroid/query/From;->mOrderBy:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public outerJoin(Ljava/lang/Class;)Lcom/activeandroid/query/Join;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/Model;",
            ">;)",
            "Lcom/activeandroid/query/Join;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/activeandroid/query/Join;

    .line 2
    .line 3
    sget-object v1, Lcom/activeandroid/query/Join$JoinType;->OUTER:Lcom/activeandroid/query/Join$JoinType;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1}, Lcom/activeandroid/query/Join;-><init>(Lcom/activeandroid/query/From;Ljava/lang/Class;Lcom/activeandroid/query/Join$JoinType;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/activeandroid/query/From;->mJoins:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public toCountSql()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SELECT COUNT(*) "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addFrom(Ljava/lang/StringBuilder;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addJoins(Ljava/lang/StringBuilder;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addWhere(Ljava/lang/StringBuilder;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addGroupBy(Ljava/lang/StringBuilder;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addHaving(Ljava/lang/StringBuilder;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addLimit(Ljava/lang/StringBuilder;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addOffset(Ljava/lang/StringBuilder;)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->sqlString(Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method

.method public toExistsSql()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SELECT EXISTS(SELECT 1 "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addFrom(Ljava/lang/StringBuilder;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addJoins(Ljava/lang/StringBuilder;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addWhere(Ljava/lang/StringBuilder;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addGroupBy(Ljava/lang/StringBuilder;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addHaving(Ljava/lang/StringBuilder;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addLimit(Ljava/lang/StringBuilder;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addOffset(Ljava/lang/StringBuilder;)V

    .line 30
    .line 31
    .line 32
    const-string v1, ")"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->sqlString(Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    return-object v0
.end method

.method public toSql()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/activeandroid/query/From;->mQueryBase:Lcom/activeandroid/query/Sqlable;

    .line 7
    .line 8
    invoke-interface {v1}, Lcom/activeandroid/query/Sqlable;->toSql()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addFrom(Ljava/lang/StringBuilder;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addJoins(Ljava/lang/StringBuilder;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addWhere(Ljava/lang/StringBuilder;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addGroupBy(Ljava/lang/StringBuilder;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addHaving(Ljava/lang/StringBuilder;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addOrderBy(Ljava/lang/StringBuilder;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addLimit(Ljava/lang/StringBuilder;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->addOffset(Ljava/lang/StringBuilder;)V

    .line 37
    .line 38
    .line 39
    invoke-direct {p0, v0}, Lcom/activeandroid/query/From;->sqlString(Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0
.end method

.method public where(Ljava/lang/String;)Lcom/activeandroid/query/From;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/activeandroid/query/From;->mWhere:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    if-lez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/activeandroid/query/From;->mWhere:Ljava/lang/StringBuilder;

    const-string v1, " AND "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/activeandroid/query/From;->mWhere:Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-object p0
.end method

.method public varargs where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;
    .locals 0

    .line 4
    invoke-virtual {p0, p1}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;)Lcom/activeandroid/query/From;

    move-result-object p1

    invoke-virtual {p1, p2}, Lcom/activeandroid/query/From;->addArguments([Ljava/lang/Object;)V

    return-object p0
.end method
