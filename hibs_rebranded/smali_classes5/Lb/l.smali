.class public abstract LLb/l;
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
.field public final a:Ldb/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldb/g<",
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
    const-class v0, LLb/l;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/l;->e:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/F;Ldb/g;Ldb/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/F;",
            "Ldb/g<",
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
    iput-object p1, p0, LLb/l;->c:Ldb/F;

    .line 5
    .line 6
    iput-object p2, p0, LLb/l;->a:Ldb/g;

    .line 7
    .line 8
    iput-object p3, p0, LLb/l;->b:Ldb/v;

    .line 9
    .line 10
    invoke-virtual {p0}, LLb/l;->e()Ldb/F;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, LLb/l;->d:Ldb/F;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public abstract c(LLb/k;)Ldb/F;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/l;->a:Ldb/g;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/g;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e()Ldb/F;
    .locals 4

    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, LLb/l;->a:Ldb/g;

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
    iget-object v0, p0, LLb/l;->a:Ldb/g;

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
    iget-object v1, p0, LLb/l;->b:Ldb/v;

    .line 18
    .line 19
    const-string v2, "Failed to create child URL"

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    :try_start_0
    invoke-virtual {p0, v0}, LLb/l;->c(LLb/k;)Ldb/F;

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
    sget-object v1, LLb/l;->e:Lorg/slf4j/Logger;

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
    invoke-virtual {p0, v0}, LLb/l;->c(LLb/k;)Ldb/F;

    .line 36
    .line 37
    .line 38
    move-result-object v0
    :try_end_1
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ldb/e; {:try_start_1 .. :try_end_1} :catch_1

    .line 39
    :try_start_2
    iget-object v1, p0, LLb/l;->b:Ldb/v;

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
    if-eqz v1, :cond_3

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    :try_start_3
    invoke-interface {v0}, Ldb/F;->close()V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :catch_1
    move-exception v0

    .line 54
    goto :goto_3

    .line 55
    :catch_2
    move-exception v0

    .line 56
    goto :goto_4

    .line 57
    :cond_2
    :goto_1
    return-object v0

    .line 58
    :cond_3
    if-eqz v0, :cond_0

    .line 59
    .line 60
    invoke-interface {v0}, Ldb/F;->close()V
    :try_end_3
    .catch Ljava/net/MalformedURLException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ldb/e; {:try_start_3 .. :try_end_3} :catch_1

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception v1

    .line 65
    :try_start_4
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 66
    :catchall_1
    move-exception v3

    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    :try_start_5
    invoke-interface {v0}, Ldb/F;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :catchall_2
    move-exception v0

    .line 74
    :try_start_6
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    :cond_4
    :goto_2
    throw v3
    :try_end_6
    .catch Ljava/net/MalformedURLException; {:try_start_6 .. :try_end_6} :catch_2
    .catch Ldb/e; {:try_start_6 .. :try_end_6} :catch_1

    .line 78
    :goto_3
    sget-object v1, LLb/l;->e:Lorg/slf4j/Logger;

    .line 79
    .line 80
    const-string v2, "Filter failed"

    .line 81
    .line 82
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :goto_4
    sget-object v1, LLb/l;->e:Lorg/slf4j/Logger;

    .line 87
    .line 88
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_5
    const/4 v0, 0x0

    .line 93
    return-object v0
.end method

.method public final f()Ldb/F;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/l;->c:Ldb/F;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()Ldb/F;
    .locals 2

    .line 1
    iget-object v0, p0, LLb/l;->d:Ldb/F;

    .line 2
    .line 3
    invoke-virtual {p0}, LLb/l;->e()Ldb/F;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iput-object v1, p0, LLb/l;->d:Ldb/F;

    .line 8
    .line 9
    return-object v0
.end method

.method public hasNext()Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/l;->d:Ldb/F;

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
    invoke-virtual {p0}, LLb/l;->g()Ldb/F;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public remove()V
    .locals 1

    .line 1
    iget-object v0, p0, LLb/l;->a:Ldb/g;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
