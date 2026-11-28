.class public Lcom/activeandroid/Configuration;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/activeandroid/Configuration$Builder;
    }
.end annotation


# static fields
.field public static final SQL_PARSER_DELIMITED:Ljava/lang/String; = "delimited"

.field public static final SQL_PARSER_LEGACY:Ljava/lang/String; = "legacy"


# instance fields
.field private mCacheSize:I

.field private mContext:Landroid/content/Context;

.field private mDatabaseName:Ljava/lang/String;

.field private mDatabaseVersion:I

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
.method private constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/activeandroid/Configuration;->mContext:Landroid/content/Context;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Lcom/activeandroid/Configuration$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/activeandroid/Configuration;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic access$102(Lcom/activeandroid/Configuration;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/activeandroid/Configuration;->mCacheSize:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$202(Lcom/activeandroid/Configuration;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/activeandroid/Configuration;->mDatabaseName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$302(Lcom/activeandroid/Configuration;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/activeandroid/Configuration;->mDatabaseVersion:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$402(Lcom/activeandroid/Configuration;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/activeandroid/Configuration;->mSqlParser:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$502(Lcom/activeandroid/Configuration;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/activeandroid/Configuration;->mModelClasses:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$602(Lcom/activeandroid/Configuration;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/activeandroid/Configuration;->mTypeSerializers:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public getCacheSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/activeandroid/Configuration;->mCacheSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getContext()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/activeandroid/Configuration;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDatabaseName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/activeandroid/Configuration;->mDatabaseName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDatabaseVersion()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/activeandroid/Configuration;->mDatabaseVersion:I

    .line 2
    .line 3
    return v0
.end method

.method public getModelClasses()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/Model;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/activeandroid/Configuration;->mModelClasses:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSqlParser()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/activeandroid/Configuration;->mSqlParser:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTypeSerializers()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "+",
            "Lcom/activeandroid/serializer/TypeSerializer;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/activeandroid/Configuration;->mTypeSerializers:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public isValid()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/activeandroid/Configuration;->mModelClasses:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method
