.class public final Lcom/bumptech/glide/e;
.super Landroid/content/ContextWrapper;
.source "MusicApp"


# static fields
.field public static final k:Lcom/bumptech/glide/b;


# instance fields
.field public final a:LLc/g;

.field public final b:Led/f;

.field public final c:LE1/s;

.field public final d:Lcom/bumptech/glide/d$a;

.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lad/g<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public final f:LF/a;

.field public final g:LKc/m;

.field public final h:Lcom/bumptech/glide/f;

.field public final i:I

.field public j:Lad/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/bumptech/glide/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/bumptech/glide/m;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/bumptech/glide/e;->k:Lcom/bumptech/glide/b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LLc/g;Lcom/bumptech/glide/i;LE1/s;Lcom/bumptech/glide/d$a;LF/a;Ljava/util/List;LKc/m;Lcom/bumptech/glide/f;I)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Landroid/content/ContextWrapper;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p0, Lcom/bumptech/glide/e;->a:LLc/g;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/bumptech/glide/e;->c:LE1/s;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/bumptech/glide/e;->d:Lcom/bumptech/glide/d$a;

    .line 13
    .line 14
    iput-object p7, p0, Lcom/bumptech/glide/e;->e:Ljava/util/List;

    .line 15
    .line 16
    iput-object p6, p0, Lcom/bumptech/glide/e;->f:LF/a;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/bumptech/glide/e;->g:LKc/m;

    .line 19
    .line 20
    iput-object p9, p0, Lcom/bumptech/glide/e;->h:Lcom/bumptech/glide/f;

    .line 21
    .line 22
    iput p10, p0, Lcom/bumptech/glide/e;->i:I

    .line 23
    .line 24
    new-instance p1, Led/f;

    .line 25
    .line 26
    invoke-direct {p1, p3}, Led/f;-><init>(Led/g;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/bumptech/glide/e;->b:Led/f;

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final a()Lcom/bumptech/glide/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/bumptech/glide/e;->b:Led/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Led/f;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/bumptech/glide/h;

    .line 8
    .line 9
    return-object p0
.end method
