.class public Lcom/android/volley/toolbox/a$g;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/android/volley/toolbox/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation


# instance fields
.field public a:Landroid/graphics/Bitmap;

.field public final b:Lcom/android/volley/toolbox/a$h;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final synthetic e:Lcom/android/volley/toolbox/a;


# direct methods
.method public constructor <init>(Lcom/android/volley/toolbox/a;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Lcom/android/volley/toolbox/a$h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/volley/toolbox/a$g;->e:Lcom/android/volley/toolbox/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/android/volley/toolbox/a$g;->a:Landroid/graphics/Bitmap;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/android/volley/toolbox/a$g;->d:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/android/volley/toolbox/a$g;->c:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/android/volley/toolbox/a$g;->b:Lcom/android/volley/toolbox/a$h;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic a(Lcom/android/volley/toolbox/a$g;)Lcom/android/volley/toolbox/a$h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/volley/toolbox/a$g;->b:Lcom/android/volley/toolbox/a$h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/android/volley/toolbox/a$g;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/volley/toolbox/a$g;->a:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public c()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/android/volley/toolbox/a$g;->b:Lcom/android/volley/toolbox/a$h;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/android/volley/toolbox/a$g;->e:Lcom/android/volley/toolbox/a;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/android/volley/toolbox/a;->a(Lcom/android/volley/toolbox/a;)Ljava/util/HashMap;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/android/volley/toolbox/a$g;->c:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/android/volley/toolbox/a$e;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0, p0}, Lcom/android/volley/toolbox/a$e;->f(Lcom/android/volley/toolbox/a$g;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, Lcom/android/volley/toolbox/a$g;->e:Lcom/android/volley/toolbox/a;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/android/volley/toolbox/a;->a(Lcom/android/volley/toolbox/a;)Ljava/util/HashMap;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, Lcom/android/volley/toolbox/a$g;->c:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object v0, p0, Lcom/android/volley/toolbox/a$g;->e:Lcom/android/volley/toolbox/a;

    .line 41
    .line 42
    invoke-static {v0}, Lcom/android/volley/toolbox/a;->b(Lcom/android/volley/toolbox/a;)Ljava/util/HashMap;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v1, p0, Lcom/android/volley/toolbox/a$g;->c:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcom/android/volley/toolbox/a$e;

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    invoke-virtual {v0, p0}, Lcom/android/volley/toolbox/a$e;->f(Lcom/android/volley/toolbox/a$g;)Z

    .line 57
    .line 58
    .line 59
    invoke-static {v0}, Lcom/android/volley/toolbox/a$e;->c(Lcom/android/volley/toolbox/a$e;)Ljava/util/LinkedList;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Ljava/util/LinkedList;->size()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_2

    .line 68
    .line 69
    iget-object v0, p0, Lcom/android/volley/toolbox/a$g;->e:Lcom/android/volley/toolbox/a;

    .line 70
    .line 71
    invoke-static {v0}, Lcom/android/volley/toolbox/a;->b(Lcom/android/volley/toolbox/a;)Ljava/util/HashMap;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iget-object v1, p0, Lcom/android/volley/toolbox/a$g;->c:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    :cond_2
    :goto_0
    return-void
.end method

.method public d()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/android/volley/toolbox/a$g;->a:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/android/volley/toolbox/a$g;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
