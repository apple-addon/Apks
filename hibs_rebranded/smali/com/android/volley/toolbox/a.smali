.class public Lcom/android/volley/toolbox/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/android/volley/toolbox/a$e;,
        Lcom/android/volley/toolbox/a$g;,
        Lcom/android/volley/toolbox/a$h;,
        Lcom/android/volley/toolbox/a$f;
    }
.end annotation


# instance fields
.field public final a:LG2/n;

.field public b:I

.field public final c:Lcom/android/volley/toolbox/a$f;

.field public final d:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/android/volley/toolbox/a$e;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/android/volley/toolbox/a$e;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Landroid/os/Handler;

.field public g:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(LG2/n;Lcom/android/volley/toolbox/a$f;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x64

    .line 5
    .line 6
    iput v0, p0, Lcom/android/volley/toolbox/a;->b:I

    .line 7
    .line 8
    new-instance v0, Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/android/volley/toolbox/a;->d:Ljava/util/HashMap;

    .line 14
    .line 15
    new-instance v0, Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/android/volley/toolbox/a;->e:Ljava/util/HashMap;

    .line 21
    .line 22
    new-instance v0, Landroid/os/Handler;

    .line 23
    .line 24
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/android/volley/toolbox/a;->f:Landroid/os/Handler;

    .line 32
    .line 33
    iput-object p1, p0, Lcom/android/volley/toolbox/a;->a:LG2/n;

    .line 34
    .line 35
    iput-object p2, p0, Lcom/android/volley/toolbox/a;->c:Lcom/android/volley/toolbox/a$f;

    .line 36
    .line 37
    return-void
.end method

.method public static synthetic a(Lcom/android/volley/toolbox/a;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/volley/toolbox/a;->d:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/android/volley/toolbox/a;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/volley/toolbox/a;->e:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lcom/android/volley/toolbox/a;Ljava/lang/Runnable;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/volley/toolbox/a;->g:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object p1
.end method

.method public static g(Ljava/lang/String;II)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, 0xc

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const-string v1, "#W"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p1, "#H"

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static h(Landroid/widget/ImageView;II)Lcom/android/volley/toolbox/a$h;
    .locals 1

    .line 1
    new-instance v0, Lcom/android/volley/toolbox/a$a;

    .line 2
    .line 3
    invoke-direct {v0, p2, p0, p1}, Lcom/android/volley/toolbox/a$a;-><init>(ILandroid/widget/ImageView;I)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public final d(Ljava/lang/String;Lcom/android/volley/toolbox/a$e;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/android/volley/toolbox/a;->e:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/android/volley/toolbox/a;->g:Ljava/lang/Runnable;

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    new-instance p1, Lcom/android/volley/toolbox/a$d;

    .line 11
    .line 12
    invoke-direct {p1, p0}, Lcom/android/volley/toolbox/a$d;-><init>(Lcom/android/volley/toolbox/a;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/android/volley/toolbox/a;->g:Ljava/lang/Runnable;

    .line 16
    .line 17
    iget-object p2, p0, Lcom/android/volley/toolbox/a;->f:Landroid/os/Handler;

    .line 18
    .line 19
    iget v0, p0, Lcom/android/volley/toolbox/a;->b:I

    .line 20
    .line 21
    int-to-long v0, v0

    .line 22
    invoke-virtual {p2, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public e(Ljava/lang/String;Lcom/android/volley/toolbox/a$h;)Lcom/android/volley/toolbox/a$g;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0, v0}, Lcom/android/volley/toolbox/a;->f(Ljava/lang/String;Lcom/android/volley/toolbox/a$h;II)Lcom/android/volley/toolbox/a$g;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public f(Ljava/lang/String;Lcom/android/volley/toolbox/a$h;II)Lcom/android/volley/toolbox/a$g;
    .locals 14

    .line 1
    move-object v6, p0

    .line 2
    move-object v7, p1

    .line 3
    move-object/from16 v8, p2

    .line 4
    .line 5
    move/from16 v9, p3

    .line 6
    .line 7
    move/from16 v10, p4

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/android/volley/toolbox/a;->n()V

    .line 10
    .line 11
    .line 12
    invoke-static {p1, v9, v10}, Lcom/android/volley/toolbox/a;->g(Ljava/lang/String;II)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v11

    .line 16
    iget-object v0, v6, Lcom/android/volley/toolbox/a;->c:Lcom/android/volley/toolbox/a$f;

    .line 17
    .line 18
    invoke-interface {v0, v11}, Lcom/android/volley/toolbox/a$f;->b(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const/4 v12, 0x1

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    new-instance v9, Lcom/android/volley/toolbox/a$g;

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    move-object v0, v9

    .line 30
    move-object v1, p0

    .line 31
    move-object v3, p1

    .line 32
    invoke-direct/range {v0 .. v5}, Lcom/android/volley/toolbox/a$g;-><init>(Lcom/android/volley/toolbox/a;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Lcom/android/volley/toolbox/a$h;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v8, v9, v12}, Lcom/android/volley/toolbox/a$h;->a(Lcom/android/volley/toolbox/a$g;Z)V

    .line 36
    .line 37
    .line 38
    return-object v9

    .line 39
    :cond_0
    new-instance v13, Lcom/android/volley/toolbox/a$g;

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    move-object v0, v13

    .line 43
    move-object v1, p0

    .line 44
    move-object v3, p1

    .line 45
    move-object v4, v11

    .line 46
    move-object/from16 v5, p2

    .line 47
    .line 48
    invoke-direct/range {v0 .. v5}, Lcom/android/volley/toolbox/a$g;-><init>(Lcom/android/volley/toolbox/a;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Lcom/android/volley/toolbox/a$h;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v8, v13, v12}, Lcom/android/volley/toolbox/a$h;->a(Lcom/android/volley/toolbox/a$g;Z)V

    .line 52
    .line 53
    .line 54
    iget-object v0, v6, Lcom/android/volley/toolbox/a;->d:Ljava/util/HashMap;

    .line 55
    .line 56
    invoke-virtual {v0, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lcom/android/volley/toolbox/a$e;

    .line 61
    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    invoke-virtual {v0, v13}, Lcom/android/volley/toolbox/a$e;->d(Lcom/android/volley/toolbox/a$g;)V

    .line 65
    .line 66
    .line 67
    return-object v13

    .line 68
    :cond_1
    invoke-virtual {p0, p1, v9, v10, v11}, Lcom/android/volley/toolbox/a;->j(Ljava/lang/String;IILjava/lang/String;)LG2/m;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget-object v1, v6, Lcom/android/volley/toolbox/a;->a:LG2/n;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, LG2/n;->a(LG2/m;)LG2/m;

    .line 75
    .line 76
    .line 77
    iget-object v1, v6, Lcom/android/volley/toolbox/a;->d:Ljava/util/HashMap;

    .line 78
    .line 79
    new-instance v2, Lcom/android/volley/toolbox/a$e;

    .line 80
    .line 81
    invoke-direct {v2, p0, v0, v13}, Lcom/android/volley/toolbox/a$e;-><init>(Lcom/android/volley/toolbox/a;LG2/m;Lcom/android/volley/toolbox/a$g;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v11, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    return-object v13
.end method

.method public i(Ljava/lang/String;II)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/android/volley/toolbox/a;->n()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2, p3}, Lcom/android/volley/toolbox/a;->g(Ljava/lang/String;II)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object p2, p0, Lcom/android/volley/toolbox/a;->c:Lcom/android/volley/toolbox/a$f;

    .line 9
    .line 10
    invoke-interface {p2, p1}, Lcom/android/volley/toolbox/a$f;->b(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    return p1
.end method

.method public j(Ljava/lang/String;IILjava/lang/String;)LG2/m;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "II",
            "Ljava/lang/String;",
            ")",
            "LG2/m<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v7, LH2/k;

    .line 2
    .line 3
    new-instance v2, Lcom/android/volley/toolbox/a$b;

    .line 4
    .line 5
    invoke-direct {v2, p0, p4}, Lcom/android/volley/toolbox/a$b;-><init>(Lcom/android/volley/toolbox/a;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v5, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 9
    .line 10
    new-instance v6, Lcom/android/volley/toolbox/a$c;

    .line 11
    .line 12
    invoke-direct {v6, p0, p4}, Lcom/android/volley/toolbox/a$c;-><init>(Lcom/android/volley/toolbox/a;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    move-object v0, v7

    .line 16
    move-object v1, p1

    .line 17
    move v3, p2

    .line 18
    move v4, p3

    .line 19
    invoke-direct/range {v0 .. v6}, LH2/k;-><init>(Ljava/lang/String;LG2/o$b;IILandroid/graphics/Bitmap$Config;LG2/o$a;)V

    .line 20
    .line 21
    .line 22
    return-object v7
.end method

.method public k(Ljava/lang/String;LG2/t;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/android/volley/toolbox/a;->d:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/android/volley/toolbox/a$e;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, p2}, Lcom/android/volley/toolbox/a$e;->g(LG2/t;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1, v0}, Lcom/android/volley/toolbox/a;->d(Ljava/lang/String;Lcom/android/volley/toolbox/a$e;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public l(Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/android/volley/toolbox/a;->c:Lcom/android/volley/toolbox/a$f;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/android/volley/toolbox/a$f;->a(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/android/volley/toolbox/a;->d:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/android/volley/toolbox/a$e;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {v0, p2}, Lcom/android/volley/toolbox/a$e;->b(Lcom/android/volley/toolbox/a$e;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1, v0}, Lcom/android/volley/toolbox/a;->d(Ljava/lang/String;Lcom/android/volley/toolbox/a$e;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public m(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/android/volley/toolbox/a;->b:I

    .line 2
    .line 3
    return-void
.end method

.method public final n()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v1, "ImageLoader must be invoked from the main thread."

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw v0
.end method
