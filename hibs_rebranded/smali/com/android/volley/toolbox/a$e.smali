.class public Lcom/android/volley/toolbox/a$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/android/volley/toolbox/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final a:LG2/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG2/m<",
            "*>;"
        }
    .end annotation
.end field

.field public b:Landroid/graphics/Bitmap;

.field public c:LG2/t;

.field public final d:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Lcom/android/volley/toolbox/a$g;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lcom/android/volley/toolbox/a;


# direct methods
.method public constructor <init>(Lcom/android/volley/toolbox/a;LG2/m;Lcom/android/volley/toolbox/a$g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG2/m<",
            "*>;",
            "Lcom/android/volley/toolbox/a$g;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/android/volley/toolbox/a$e;->e:Lcom/android/volley/toolbox/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/LinkedList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/android/volley/toolbox/a$e;->d:Ljava/util/LinkedList;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/android/volley/toolbox/a$e;->a:LG2/m;

    .line 14
    .line 15
    invoke-virtual {p1, p3}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Lcom/android/volley/toolbox/a$e;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/volley/toolbox/a$e;->b:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/android/volley/toolbox/a$e;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/volley/toolbox/a$e;->b:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic c(Lcom/android/volley/toolbox/a$e;)Ljava/util/LinkedList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/volley/toolbox/a$e;->d:Ljava/util/LinkedList;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public d(Lcom/android/volley/toolbox/a$g;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/android/volley/toolbox/a$e;->d:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e()LG2/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/android/volley/toolbox/a$e;->c:LG2/t;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Lcom/android/volley/toolbox/a$g;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/android/volley/toolbox/a$e;->d:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/android/volley/toolbox/a$e;->d:Ljava/util/LinkedList;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/util/LinkedList;->size()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/android/volley/toolbox/a$e;->a:LG2/m;

    .line 15
    .line 16
    invoke-virtual {p1}, LG2/m;->cancel()V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return p1
.end method

.method public g(LG2/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/volley/toolbox/a$e;->c:LG2/t;

    .line 2
    .line 3
    return-void
.end method
