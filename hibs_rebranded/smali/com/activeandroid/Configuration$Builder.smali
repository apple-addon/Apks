.class public Lcom/activeandroid/Configuration$Builder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/activeandroid/Configuration;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# static fields
.field private static final AA_DB_NAME:Ljava/lang/String; = "AA_DB_NAME"

.field private static final AA_DB_VERSION:Ljava/lang/String; = "AA_DB_VERSION"

.field private static final AA_MODELS:Ljava/lang/String; = "AA_MODELS"

.field private static final AA_SERIALIZERS:Ljava/lang/String; = "AA_SERIALIZERS"

.field private static final AA_SQL_PARSER:Ljava/lang/String; = "AA_SQL_PARSER"

.field private static final DEFAULT_CACHE_SIZE:I = 0x400

.field private static final DEFAULT_DB_NAME:Ljava/lang/String; = "Application.db"

.field private static final DEFAULT_SQL_PARSER:Ljava/lang/String; = "legacy"


# instance fields
.field private mCacheSize:Ljava/lang/Integer;

.field private mContext:Landroid/content/Context;

.field private mDatabaseName:Ljava/lang/String;

.field private mDatabaseVersion:Ljava/lang/Integer;

.field private mModelClasses:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/Model;",
            ">;>;"
        }
    .end annotation
.end field

.field private mSqlParser:Ljava/lang/String;

.field private mTypeSerializers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/serializer/TypeSerializer;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/activeandroid/Configuration$Builder;->mContext:Landroid/content/Context;

    .line 9
    .line 10
    const/16 p1, 0x400

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/activeandroid/Configuration$Builder;->mCacheSize:Ljava/lang/Integer;

    .line 17
    .line 18
    return-void
.end method

.method private getMetaDataDatabaseNameOrDefault()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "AA_DB_NAME"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/activeandroid/util/ReflectionUtils;->getMetaData(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/String;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const-string v0, "Application.db"

    .line 14
    .line 15
    :cond_0
    return-object v0
.end method

.method private getMetaDataDatabaseVersionOrDefault()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "AA_DB_VERSION"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/activeandroid/util/ReflectionUtils;->getMetaData(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Integer;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    :cond_0
    const/4 v0, 0x1

    .line 20
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    return v0
.end method

.method private getMetaDataSqlParserOrDefault()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "AA_SQL_PARSER"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/activeandroid/util/ReflectionUtils;->getMetaData(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/String;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const-string v0, "legacy"

    .line 14
    .line 15
    :cond_0
    return-object v0
.end method

.method private loadModelList([Ljava/lang/String;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/Model;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/activeandroid/Configuration$Builder;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    array-length v2, p1

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    :goto_0
    if-ge v4, v2, :cond_1

    .line 20
    .line 21
    aget-object v5, p1, v4

    .line 22
    .line 23
    :try_start_0
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-static {v5, v3, v1}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-static {v5}, Lcom/activeandroid/util/ReflectionUtils;->isModel(Ljava/lang/Class;)Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-eqz v6, :cond_0

    .line 36
    .line 37
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :catch_0
    move-exception v5

    .line 42
    const-string v6, "Couldn\'t create class."

    .line 43
    .line 44
    invoke-static {v6, v5}, Lcom/activeandroid/util/Log;->e(Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 45
    .line 46
    .line 47
    :cond_0
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    return-object v0
.end method

.method private loadSerializerList([Ljava/lang/String;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/serializer/TypeSerializer;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/activeandroid/Configuration$Builder;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    array-length v2, p1

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    :goto_0
    if-ge v4, v2, :cond_1

    .line 20
    .line 21
    aget-object v5, p1, v4

    .line 22
    .line 23
    :try_start_0
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-static {v5, v3, v1}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-static {v5}, Lcom/activeandroid/util/ReflectionUtils;->isTypeSerializer(Ljava/lang/Class;)Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-eqz v6, :cond_0

    .line 36
    .line 37
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :catch_0
    move-exception v5

    .line 42
    const-string v6, "Couldn\'t create class."

    .line 43
    .line 44
    invoke-static {v6, v5}, Lcom/activeandroid/util/Log;->e(Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 45
    .line 46
    .line 47
    :cond_0
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    return-object v0
.end method


# virtual methods
.method public addModelClass(Ljava/lang/Class;)Lcom/activeandroid/Configuration$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/Model;",
            ">;)",
            "Lcom/activeandroid/Configuration$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mModelClasses:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mModelClasses:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mModelClasses:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public varargs addModelClasses([Ljava/lang/Class;)Lcom/activeandroid/Configuration$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/Model;",
            ">;)",
            "Lcom/activeandroid/Configuration$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mModelClasses:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mModelClasses:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mModelClasses:Ljava/util/List;

    .line 13
    .line 14
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public addTypeSerializer(Ljava/lang/Class;)Lcom/activeandroid/Configuration$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/serializer/TypeSerializer;",
            ">;)",
            "Lcom/activeandroid/Configuration$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mTypeSerializers:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mTypeSerializers:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mTypeSerializers:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public varargs addTypeSerializers([Ljava/lang/Class;)Lcom/activeandroid/Configuration$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/serializer/TypeSerializer;",
            ">;)",
            "Lcom/activeandroid/Configuration$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mTypeSerializers:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mTypeSerializers:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/activeandroid/Configuration$Builder;->mTypeSerializers:Ljava/util/List;

    .line 13
    .line 14
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public create()Lcom/activeandroid/Configuration;
    .locals 4

    .line 1
    new-instance v0, Lcom/activeandroid/Configuration;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/activeandroid/Configuration$Builder;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/activeandroid/Configuration;-><init>(Landroid/content/Context;Lcom/activeandroid/Configuration$1;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/activeandroid/Configuration$Builder;->mCacheSize:Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v0, v1}, Lcom/activeandroid/Configuration;->access$102(Lcom/activeandroid/Configuration;I)I

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/activeandroid/Configuration$Builder;->mDatabaseName:Ljava/lang/String;

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-static {v0, v1}, Lcom/activeandroid/Configuration;->access$202(Lcom/activeandroid/Configuration;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-direct {p0}, Lcom/activeandroid/Configuration$Builder;->getMetaDataDatabaseNameOrDefault()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v0, v1}, Lcom/activeandroid/Configuration;->access$202(Lcom/activeandroid/Configuration;Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v1, p0, Lcom/activeandroid/Configuration$Builder;->mDatabaseVersion:Ljava/lang/Integer;

    .line 34
    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-static {v0, v1}, Lcom/activeandroid/Configuration;->access$302(Lcom/activeandroid/Configuration;I)I

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    invoke-direct {p0}, Lcom/activeandroid/Configuration$Builder;->getMetaDataDatabaseVersionOrDefault()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-static {v0, v1}, Lcom/activeandroid/Configuration;->access$302(Lcom/activeandroid/Configuration;I)I

    .line 50
    .line 51
    .line 52
    :goto_1
    iget-object v1, p0, Lcom/activeandroid/Configuration$Builder;->mSqlParser:Ljava/lang/String;

    .line 53
    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    invoke-static {v0, v1}, Lcom/activeandroid/Configuration;->access$402(Lcom/activeandroid/Configuration;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    invoke-direct {p0}, Lcom/activeandroid/Configuration$Builder;->getMetaDataSqlParserOrDefault()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {v0, v1}, Lcom/activeandroid/Configuration;->access$402(Lcom/activeandroid/Configuration;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    :goto_2
    iget-object v1, p0, Lcom/activeandroid/Configuration$Builder;->mModelClasses:Ljava/util/List;

    .line 68
    .line 69
    const-string v2, ","

    .line 70
    .line 71
    if-eqz v1, :cond_3

    .line 72
    .line 73
    invoke-static {v0, v1}, Lcom/activeandroid/Configuration;->access$502(Lcom/activeandroid/Configuration;Ljava/util/List;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_3
    iget-object v1, p0, Lcom/activeandroid/Configuration$Builder;->mContext:Landroid/content/Context;

    .line 78
    .line 79
    const-string v3, "AA_MODELS"

    .line 80
    .line 81
    invoke-static {v1, v3}, Lcom/activeandroid/util/ReflectionUtils;->getMetaData(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Ljava/lang/String;

    .line 86
    .line 87
    if-eqz v1, :cond_4

    .line 88
    .line 89
    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-direct {p0, v1}, Lcom/activeandroid/Configuration$Builder;->loadModelList([Ljava/lang/String;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-static {v0, v1}, Lcom/activeandroid/Configuration;->access$502(Lcom/activeandroid/Configuration;Ljava/util/List;)Ljava/util/List;

    .line 98
    .line 99
    .line 100
    :cond_4
    :goto_3
    iget-object v1, p0, Lcom/activeandroid/Configuration$Builder;->mTypeSerializers:Ljava/util/List;

    .line 101
    .line 102
    if-eqz v1, :cond_5

    .line 103
    .line 104
    invoke-static {v0, v1}, Lcom/activeandroid/Configuration;->access$602(Lcom/activeandroid/Configuration;Ljava/util/List;)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_5
    iget-object v1, p0, Lcom/activeandroid/Configuration$Builder;->mContext:Landroid/content/Context;

    .line 109
    .line 110
    const-string v3, "AA_SERIALIZERS"

    .line 111
    .line 112
    invoke-static {v1, v3}, Lcom/activeandroid/util/ReflectionUtils;->getMetaData(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    check-cast v1, Ljava/lang/String;

    .line 117
    .line 118
    if-eqz v1, :cond_6

    .line 119
    .line 120
    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-direct {p0, v1}, Lcom/activeandroid/Configuration$Builder;->loadSerializerList([Ljava/lang/String;)Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-static {v0, v1}, Lcom/activeandroid/Configuration;->access$602(Lcom/activeandroid/Configuration;Ljava/util/List;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    :cond_6
    :goto_4
    return-object v0
.end method

.method public setCacheSize(I)Lcom/activeandroid/Configuration$Builder;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/activeandroid/Configuration$Builder;->mCacheSize:Ljava/lang/Integer;

    .line 6
    .line 7
    return-object p0
.end method

.method public setDatabaseName(Ljava/lang/String;)Lcom/activeandroid/Configuration$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/activeandroid/Configuration$Builder;->mDatabaseName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setDatabaseVersion(I)Lcom/activeandroid/Configuration$Builder;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/activeandroid/Configuration$Builder;->mDatabaseVersion:Ljava/lang/Integer;

    .line 6
    .line 7
    return-object p0
.end method

.method public varargs setModelClasses([Ljava/lang/Class;)Lcom/activeandroid/Configuration$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/Model;",
            ">;)",
            "Lcom/activeandroid/Configuration$Builder;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/activeandroid/Configuration$Builder;->mModelClasses:Ljava/util/List;

    .line 6
    .line 7
    return-object p0
.end method

.method public setSqlParser(Ljava/lang/String;)Lcom/activeandroid/Configuration$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/activeandroid/Configuration$Builder;->mSqlParser:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public varargs setTypeSerializers([Ljava/lang/Class;)Lcom/activeandroid/Configuration$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/serializer/TypeSerializer;",
            ">;)",
            "Lcom/activeandroid/Configuration$Builder;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/activeandroid/Configuration$Builder;->mTypeSerializers:Ljava/util/List;

    .line 6
    .line 7
    return-object p0
.end method
