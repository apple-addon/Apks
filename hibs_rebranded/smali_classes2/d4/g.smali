.class public Ld4/g;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld4/g$b;,
        Ld4/g$c;
    }
.end annotation


# instance fields
.field public a:Ly1/n;

.field public final b:Landroid/content/BroadcastReceiver;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ld4/g$b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ld4/g$a;

    invoke-direct {v0, p0}, Ld4/g$a;-><init>(Ld4/g;)V

    iput-object v0, p0, Ld4/g;->b:Landroid/content/BroadcastReceiver;

    return-void
.end method

.method public synthetic constructor <init>(Ld4/g$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ld4/g;-><init>()V

    return-void
.end method

.method public static synthetic a(Lac/T0;)V
    .locals 0

    .line 1
    invoke-static {p0}, Ld4/g;->t(Lac/T0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Ly1/w;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ld4/g;->u(Ly1/w;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ly1/w;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ld4/g;->s(Ly1/w;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ld4/g;Ly1/w;Ly1/z;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ld4/g;->r(Ly1/w;Ly1/z;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Ly1/w;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ld4/g;->w(Ly1/w;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Ly1/w;Lz1/d;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ld4/g;->v(Ly1/w;Lz1/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Ld4/g;)Ld4/g$b;
    .locals 0

    .line 1
    iget-object p0, p0, Ld4/g;->e:Ld4/g$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static p()Ld4/g;
    .locals 1

    .line 1
    invoke-static {}, Ld4/g$c;->a()Ld4/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic s(Ly1/w;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public static synthetic t(Lac/T0;)V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic u(Ly1/w;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public static synthetic v(Ly1/w;Lz1/d;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public static synthetic w(Ly1/w;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method


# virtual methods
.method public A(Landroid/content/Context;Ly1/w;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ly1/w<",
            "Ljava/lang/Exception;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Ld4/g;->a:Ly1/n;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ld4/e;

    .line 7
    .line 8
    invoke-direct {v0}, Ld4/e;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Ld4/f;

    .line 12
    .line 13
    invoke-direct {v1, p2}, Ld4/f;-><init>(Ly1/w;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0, v1}, Ly1/n;->C(Ly1/w;Ly1/w;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public B(Landroid/content/Context;Ly1/w;Ly1/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ly1/w<",
            "Lz1/d;",
            ">;",
            "Ly1/w<",
            "Ljava/lang/Exception;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Ld4/g;->a:Ly1/n;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ld4/a;

    .line 7
    .line 8
    invoke-direct {v0, p2}, Ld4/a;-><init>(Ly1/w;)V

    .line 9
    .line 10
    .line 11
    new-instance p2, Ld4/b;

    .line 12
    .line 13
    invoke-direct {p2, p3}, Ld4/b;-><init>(Ly1/w;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0, p2}, Ly1/n;->G(Ly1/w;Ly1/w;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public C()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public D(Landroid/content/Context;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ld4/g;->b:Landroid/content/BroadcastReceiver;

    .line 2
    .line 3
    invoke-static {p1, v0}, Ly1/c;->d(Landroid/content/Context;Landroid/content/BroadcastReceiver;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Ld4/g;->a:Ly1/n;

    .line 8
    .line 9
    return-void
.end method

.method public h(Ljava/lang/String;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "path:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "AliyunpanClientManager"

    .line 19
    .line 20
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    const-string v0, "/"

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const-string v2, ""

    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    add-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move-object p1, v2

    .line 45
    :goto_0
    iget-object v0, p0, Ld4/g;->a:Ly1/n;

    .line 46
    .line 47
    new-instance v1, LD1/a$e;

    .line 48
    .line 49
    iget-object v3, p0, Ld4/g;->c:Ljava/lang/String;

    .line 50
    .line 51
    invoke-direct {v1, v3, p1}, LD1/a$e;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ly1/n;->P(Ly1/s;)Ly1/z;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Ly1/z;->b()Ly1/z$a;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Ly1/z$a;->a()Lorg/json/JSONObject;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    return p1
.end method

.method public i(Ljava/lang/String;Ljava/util/Map;)Ljava/io/InputStream;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/io/InputStream;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public j(Landroid/app/Activity;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ld4/g;->a:Ly1/n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ly1/n;->b(Landroid/app/Activity;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public k(Ljava/lang/String;Ljava/util/List;)Le4/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Le4/a;",
            ">;)",
            "Le4/a;"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Le4/a;

    .line 16
    .line 17
    invoke-virtual {v0}, Le4/a;->d()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    return-object p1
.end method

.method public l()Ly1/n;
    .locals 1

    .line 1
    iget-object v0, p0, Ld4/g;->a:Ly1/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ld4/g;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public n(Ljava/lang/String;)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld4/g;->a:Ly1/n;

    .line 2
    .line 3
    new-instance v1, LD1/a$i;

    .line 4
    .line 5
    iget-object v2, p0, Ld4/g;->c:Ljava/lang/String;

    .line 6
    .line 7
    const/16 v3, 0x7e90

    .line 8
    .line 9
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-direct {v1, v2, p1, v3}, LD1/a$i;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ly1/n;->P(Ly1/s;)Ly1/z;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Ly1/z;->b()Ly1/z$a;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Ly1/z$a;->a()Lorg/json/JSONObject;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v0, "url"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public o(Ly1/w;Ly1/w;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly1/w<",
            "Ly1/z;",
            ">;",
            "Ly1/w<",
            "Ljava/lang/Exception;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld4/g;->a:Ly1/n;

    .line 2
    .line 3
    new-instance v1, LD1/b$a;

    .line 4
    .line 5
    invoke-direct {v1}, LD1/b$a;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, Ld4/c;

    .line 9
    .line 10
    invoke-direct {v2, p0, p1}, Ld4/c;-><init>(Ld4/g;Ly1/w;)V

    .line 11
    .line 12
    .line 13
    new-instance p1, Ld4/d;

    .line 14
    .line 15
    invoke-direct {p1, p2}, Ld4/d;-><init>(Ly1/w;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1, v2, p1}, Ly1/n;->N(Ly1/s;Ly1/w;Ly1/w;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public q(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ld4/g;->b:Landroid/content/BroadcastReceiver;

    .line 2
    .line 3
    invoke-static {p1, v0}, Ly1/c;->a(Landroid/content/Context;Landroid/content/BroadcastReceiver;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ly1/o$a;

    .line 7
    .line 8
    const-string v1, "f241db700a0c497ca3d7e1de78b53f8a"

    .line 9
    .line 10
    invoke-direct {v0, p1, v1}, Ly1/o$a;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ly1/o$a;->a()Ly1/o;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Ly1/n;->B(Ly1/o;)Ly1/n;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Ld4/g;->a:Ly1/n;

    .line 22
    .line 23
    return-void
.end method

.method public final synthetic r(Ly1/w;Ly1/z;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Ly1/z;->b()Ly1/z$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ly1/z$a;->a()Lorg/json/JSONObject;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "default_drive_id"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Ld4/g;->c:Ljava/lang/String;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-interface {p1, p2}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public x(Ljava/lang/String;)Ljava/util/List;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Le4/a;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    iget-object v4, v1, Ld4/g;->c:Ljava/lang/String;

    .line 6
    .line 7
    const-string v0, "/"

    .line 8
    .line 9
    invoke-virtual {v2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    add-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    invoke-virtual {v2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :goto_0
    move-object v15, v0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    const-string v0, "root"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :goto_1
    iget-object v0, v1, Ld4/g;->a:Ly1/n;

    .line 31
    .line 32
    new-instance v14, LD1/a$j;

    .line 33
    .line 34
    const/16 v3, 0x64

    .line 35
    .line 36
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    const-wide/16 v6, 0x0

    .line 41
    .line 42
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object v12

    .line 46
    const-wide/16 v8, 0x1

    .line 47
    .line 48
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 49
    .line 50
    .line 51
    move-result-object v13

    .line 52
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object v16

    .line 56
    const-string v6, ""

    .line 57
    .line 58
    const-string v7, ""

    .line 59
    .line 60
    const-string v8, ""

    .line 61
    .line 62
    const-string v10, ""

    .line 63
    .line 64
    const-string v11, "all"

    .line 65
    .line 66
    const-string v17, "*"

    .line 67
    .line 68
    move-object v3, v14

    .line 69
    move-object v9, v15

    .line 70
    move-object v1, v14

    .line 71
    move-object/from16 v14, v16

    .line 72
    .line 73
    move-object/from16 v18, v15

    .line 74
    .line 75
    move-object/from16 v15, v17

    .line 76
    .line 77
    invoke-direct/range {v3 .. v15}, LD1/a$j;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ly1/n;->P(Ly1/s;)Ly1/z;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Ly1/z;->b()Ly1/z$a;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v0}, Ly1/z$a;->a()Lorg/json/JSONObject;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const-string v1, "items"

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-nez v1, :cond_1

    .line 99
    .line 100
    new-instance v0, Ljava/util/ArrayList;

    .line 101
    .line 102
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 103
    .line 104
    .line 105
    return-object v0

    .line 106
    :cond_1
    new-instance v3, Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    invoke-direct {v3, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    const/4 v0, 0x0

    .line 120
    const/4 v5, 0x0

    .line 121
    :goto_2
    if-ge v5, v4, :cond_3

    .line 122
    .line 123
    :try_start_0
    invoke-virtual {v1, v5}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 124
    .line 125
    .line 126
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 127
    if-nez v0, :cond_2

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_2
    new-instance v6, Le4/a;

    .line 131
    .line 132
    invoke-direct {v6}, Le4/a;-><init>()V

    .line 133
    .line 134
    .line 135
    const-string v7, "name"

    .line 136
    .line 137
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    invoke-virtual {v6, v7}, Le4/a;->p(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    const-string v7, "file_id"

    .line 145
    .line 146
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    invoke-virtual {v6, v7}, Le4/a;->m(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    const-string v7, "file_extension"

    .line 154
    .line 155
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v7

    .line 159
    invoke-virtual {v6, v7}, Le4/a;->n(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    const-string v7, "type"

    .line 163
    .line 164
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    invoke-virtual {v6, v7}, Le4/a;->s(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    const-string v7, "url"

    .line 172
    .line 173
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    invoke-virtual {v6, v7}, Le4/a;->u(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    const-string v7, "parent_file_id"

    .line 181
    .line 182
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v7

    .line 186
    invoke-virtual {v6, v7}, Le4/a;->q(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    const-string v7, "size"

    .line 190
    .line 191
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 192
    .line 193
    .line 194
    move-result v7

    .line 195
    invoke-virtual {v6, v7}, Le4/a;->r(I)V

    .line 196
    .line 197
    .line 198
    const-string v7, "created_at"

    .line 199
    .line 200
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v7

    .line 204
    invoke-virtual {v6, v7}, Le4/a;->l(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    const-string v7, "updated_at"

    .line 208
    .line 209
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {v6, v0}, Le4/a;->t(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v6, v2}, Le4/a;->o(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    goto :goto_3

    .line 223
    :catch_0
    move-exception v0

    .line 224
    move-object v6, v0

    .line 225
    invoke-virtual {v6}, Ljava/lang/Throwable;->printStackTrace()V

    .line 226
    .line 227
    .line 228
    :goto_3
    add-int/lit8 v5, v5, 0x1

    .line 229
    .line 230
    goto :goto_2

    .line 231
    :cond_3
    move-object/from16 v5, p0

    .line 232
    .line 233
    move-object/from16 v6, v18

    .line 234
    .line 235
    iput-object v6, v5, Ld4/g;->d:Ljava/lang/String;

    .line 236
    .line 237
    return-object v3
.end method

.method public y(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public z(Ld4/g$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld4/g;->e:Ld4/g$b;

    .line 2
    .line 3
    return-void
.end method
