.class public LO2/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Ljava/lang/String; = "CacheLoader"


# instance fields
.field public final a:LQ2/a;


# direct methods
.method public constructor <init>(LQ2/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO2/a;->a:LQ2/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LM2/c;LM2/e;II)LO2/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Z:",
            "Ljava/lang/Object;",
            ">(",
            "LM2/c;",
            "LM2/e<",
            "Ljava/io/File;",
            "TZ;>;II)",
            "LO2/l<",
            "TZ;>;"
        }
    .end annotation

    .line 1
    const-string v0, "CacheLoader"

    .line 2
    .line 3
    iget-object v1, p0, LO2/a;->a:LQ2/a;

    .line 4
    .line 5
    invoke-interface {v1, p1}, LQ2/a;->b(LM2/c;)Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    return-object v2

    .line 13
    :cond_0
    const/4 v3, 0x3

    .line 14
    :try_start_0
    invoke-interface {p2, v1, p3, p4}, LM2/e;->a(Ljava/lang/Object;II)LO2/l;

    .line 15
    .line 16
    .line 17
    move-result-object v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception p2

    .line 20
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    if-eqz p3, :cond_1

    .line 25
    .line 26
    const-string p3, "Exception decoding image from cache"

    .line 27
    .line 28
    invoke-static {v0, p3, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    if-nez v2, :cond_3

    .line 32
    .line 33
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    if-eqz p2, :cond_2

    .line 38
    .line 39
    const-string p2, "Failed to decode image from cache or not present in cache"

    .line 40
    .line 41
    invoke-static {v0, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-object p2, p0, LO2/a;->a:LQ2/a;

    .line 45
    .line 46
    invoke-interface {p2, p1}, LQ2/a;->c(LM2/c;)V

    .line 47
    .line 48
    .line 49
    :cond_3
    return-object v2
.end method
