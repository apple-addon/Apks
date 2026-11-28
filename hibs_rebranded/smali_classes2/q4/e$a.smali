.class public Lq4/e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb9/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lq4/a;

.field public final synthetic b:Ljava/lang/reflect/Type;

.field public final synthetic c:Lq4/e;


# direct methods
.method public constructor <init>(Lq4/e;Lq4/a;Ljava/lang/reflect/Type;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lq4/e$a;->c:Lq4/e;

    .line 2
    .line 3
    iput-object p2, p0, Lq4/e$a;->a:Lq4/a;

    .line 4
    .line 5
    iput-object p3, p0, Lq4/e$a;->b:Ljava/lang/reflect/Type;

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
    .locals 2

    .line 1
    iget-object p1, p0, Lq4/e$a;->a:Lq4/a;

    .line 2
    .line 3
    new-instance v0, Lq4/f;

    .line 4
    .line 5
    invoke-direct {v0, p2}, Lq4/f;-><init>(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-interface {p1, v0, p2, v1}, Lq4/a;->d(Lq4/f;ILjava/util/Map;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onResponse(Lb9/A;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lq4/e$a;->c:Lq4/e;

    .line 2
    .line 3
    iget-object v1, p0, Lq4/e$a;->b:Ljava/lang/reflect/Type;

    .line 4
    .line 5
    invoke-virtual {v0, p1, v1}, Lq4/e;->C(Lb9/A;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Lq4/f; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    iget-object v1, p0, Lq4/e$a;->a:Lq4/a;

    .line 10
    .line 11
    invoke-virtual {p1}, Lb9/A;->o()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-virtual {p1}, Lb9/A;->s()Lb9/r;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lb9/r;->j()Ljava/util/Map;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-interface {v1, v0, v2, p1}, Lq4/a;->c(Ljava/lang/Object;ILjava/util/Map;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    move-exception v0

    .line 28
    iget-object v1, p0, Lq4/e$a;->a:Lq4/a;

    .line 29
    .line 30
    invoke-virtual {p1}, Lb9/A;->o()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-virtual {p1}, Lb9/A;->s()Lb9/r;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lb9/r;->j()Ljava/util/Map;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-interface {v1, v0, v2, p1}, Lq4/a;->d(Lq4/f;ILjava/util/Map;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method
