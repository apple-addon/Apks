.class public LLb/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ldb/g<",
        "Ldb/F;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:Lorg/slf4j/Logger;


# instance fields
.field public final a:Ljava/util/Iterator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Iterator<",
            "LLb/k;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ldb/v;

.field public final c:Ldb/F;

.field public d:Ldb/F;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/J;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/J;->e:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/F;Ljava/util/Iterator;Ldb/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/F;",
            "Ljava/util/Iterator<",
            "LLb/k;",
            ">;",
            "Ldb/v;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LLb/J;->c:Ldb/F;

    .line 5
    .line 6
    iput-object p2, p0, LLb/J;->a:Ljava/util/Iterator;

    .line 7
    .line 8
    iput-object p3, p0, LLb/J;->b:Ldb/v;

    .line 9
    .line 10
    invoke-direct {p0}, LLb/J;->e()Ldb/F;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, LLb/J;->d:Ldb/F;

    .line 15
    .line 16
    return-void
.end method

.method private c(LLb/k;)Ldb/F;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 1
    new-instance v14, LLb/P;

    .line 2
    .line 3
    move-object/from16 v15, p0

    .line 4
    .line 5
    iget-object v1, v15, LLb/J;->c:Ldb/F;

    .line 6
    .line 7
    invoke-interface/range {p1 .. p1}, LLb/k;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-interface/range {p1 .. p1}, LLb/k;->getType()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    const-wide/16 v10, 0x0

    .line 16
    .line 17
    const-wide/16 v12, 0x0

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const/16 v5, 0x11

    .line 21
    .line 22
    const-wide/16 v6, 0x0

    .line 23
    .line 24
    const-wide/16 v8, 0x0

    .line 25
    .line 26
    move-object v0, v14

    .line 27
    invoke-direct/range {v0 .. v13}, LLb/P;-><init>(Ldb/F;Ljava/lang/String;ZIIJJJJ)V

    .line 28
    .line 29
    .line 30
    return-object v14
.end method

.method private e()Ldb/F;
    .locals 4

    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, LLb/J;->a:Ljava/util/Iterator;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_5

    .line 8
    .line 9
    iget-object v0, p0, LLb/J;->a:Ljava/util/Iterator;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LLb/k;

    .line 16
    .line 17
    iget-object v1, p0, LLb/J;->b:Ldb/v;

    .line 18
    .line 19
    const-string v2, "Failed to create child URL"

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    :try_start_0
    invoke-direct {p0, v0}, LLb/J;->c(LLb/k;)Ldb/F;

    .line 24
    .line 25
    .line 26
    move-result-object v0
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    return-object v0

    .line 28
    :catch_0
    move-exception v0

    .line 29
    sget-object v1, LLb/J;->e:Lorg/slf4j/Logger;

    .line 30
    .line 31
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    :try_start_1
    invoke-direct {p0, v0}, LLb/J;->c(LLb/k;)Ldb/F;

    .line 36
    .line 37
    .line 38
    move-result-object v0
    :try_end_1
    .catch Ldb/e; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_1

    .line 39
    :try_start_2
    iget-object v1, p0, LLb/J;->b:Ldb/v;

    .line 40
    .line 41
    invoke-interface {v1, v0}, Ldb/v;->a(Ldb/F;)Z

    .line 42
    .line 43
    .line 44
    move-result v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    if-nez v1, :cond_2

    .line 46
    .line 47
    if-eqz v0, :cond_0

    .line 48
    .line 49
    :try_start_3
    invoke-interface {v0}, Ldb/F;->close()V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catch_1
    move-exception v0

    .line 54
    goto :goto_2

    .line 55
    :catch_2
    move-exception v0

    .line 56
    goto :goto_3

    .line 57
    :cond_2
    if-eqz v0, :cond_3

    .line 58
    .line 59
    invoke-interface {v0}, Ldb/F;->close()V
    :try_end_3
    .catch Ldb/e; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/net/MalformedURLException; {:try_start_3 .. :try_end_3} :catch_1

    .line 60
    .line 61
    .line 62
    :cond_3
    return-object v0

    .line 63
    :catchall_0
    move-exception v1

    .line 64
    :try_start_4
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 65
    :catchall_1
    move-exception v3

    .line 66
    if-eqz v0, :cond_4

    .line 67
    .line 68
    :try_start_5
    invoke-interface {v0}, Ldb/F;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :catchall_2
    move-exception v0

    .line 73
    :try_start_6
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :cond_4
    :goto_1
    throw v3
    :try_end_6
    .catch Ldb/e; {:try_start_6 .. :try_end_6} :catch_2
    .catch Ljava/net/MalformedURLException; {:try_start_6 .. :try_end_6} :catch_1

    .line 77
    :goto_2
    sget-object v1, LLb/J;->e:Lorg/slf4j/Logger;

    .line 78
    .line 79
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :goto_3
    sget-object v1, LLb/J;->e:Lorg/slf4j/Logger;

    .line 84
    .line 85
    const-string v2, "Failed to apply filter"

    .line 86
    .line 87
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_5
    const/4 v0, 0x0

    .line 92
    return-object v0
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LLb/J;->d:Ldb/F;

    .line 3
    .line 4
    return-void
.end method

.method public f()Ldb/F;
    .locals 2

    .line 1
    iget-object v0, p0, LLb/J;->d:Ldb/F;

    .line 2
    .line 3
    invoke-direct {p0}, LLb/J;->e()Ldb/F;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iput-object v1, p0, LLb/J;->d:Ldb/F;

    .line 8
    .line 9
    return-object v0
.end method

.method public hasNext()Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/J;->d:Ldb/F;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/J;->f()Ldb/F;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public remove()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "remove"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method
