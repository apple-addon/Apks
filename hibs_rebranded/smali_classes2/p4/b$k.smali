.class public Lp4/b$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb9/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp4/b;->e(Lp4/b$l;Lp4/b$p;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lp4/b$p;

.field public final synthetic b:Lp4/b$l;

.field public final synthetic c:Lp4/b;


# direct methods
.method public constructor <init>(Lp4/b;Lp4/b$p;Lp4/b$l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lp4/b$k;->c:Lp4/b;

    .line 2
    .line 3
    iput-object p2, p0, Lp4/b$k;->a:Lp4/b$p;

    .line 4
    .line 5
    iput-object p3, p0, Lp4/b$k;->b:Lp4/b$l;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onFailure(Lb9/y;Ljava/io/IOException;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lp4/b$k;->a:Lp4/b$p;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, p2}, Lp4/b$p;->onFailure(Ljava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onResponse(Lb9/A;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Lb9/A;->k()Lb9/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    iget-object v0, p0, Lp4/b$k;->a:Lp4/b$p;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    :try_start_0
    iget-object v0, p0, Lp4/b$k;->c:Lp4/b;

    .line 15
    .line 16
    invoke-static {v0}, Lp4/b;->b(Lp4/b;)Lq4/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lp4/b$k;->b:Lp4/b$l;

    .line 21
    .line 22
    invoke-interface {v1}, Lp4/b$l;->b()Ljava/lang/reflect/Type;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, p1, v1}, Lq4/e;->C(Lb9/A;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0
    :try_end_0
    .catch Lq4/f; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    :try_start_1
    invoke-virtual {p1}, Lb9/A;->k()Lb9/B;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Lb9/B;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 35
    .line 36
    .line 37
    :catch_0
    iget-object p1, p0, Lp4/b$k;->a:Lp4/b$p;

    .line 38
    .line 39
    invoke-interface {p1, v0}, Lp4/b$p;->onResponse(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    goto :goto_0

    .line 45
    :catch_1
    move-exception v0

    .line 46
    :try_start_2
    iget-object v1, p0, Lp4/b$k;->a:Lp4/b$p;

    .line 47
    .line 48
    invoke-interface {v1, v0}, Lp4/b$p;->onFailure(Ljava/lang/Exception;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 49
    .line 50
    .line 51
    :try_start_3
    invoke-virtual {p1}, Lb9/A;->k()Lb9/B;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Lb9/B;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 56
    .line 57
    .line 58
    :catch_2
    return-void

    .line 59
    :goto_0
    :try_start_4
    invoke-virtual {p1}, Lb9/A;->k()Lb9/B;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Lb9/B;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    .line 64
    .line 65
    .line 66
    :catch_3
    throw v0

    .line 67
    :cond_1
    :goto_1
    return-void

    .line 68
    :cond_2
    :goto_2
    iget-object p1, p0, Lp4/b$k;->a:Lp4/b$p;

    .line 69
    .line 70
    if-eqz p1, :cond_3

    .line 71
    .line 72
    new-instance v0, Ljava/lang/Exception;

    .line 73
    .line 74
    const-string v1, ""

    .line 75
    .line 76
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p1, v0}, Lp4/b$p;->onFailure(Ljava/lang/Exception;)V

    .line 80
    .line 81
    .line 82
    :cond_3
    return-void
.end method
