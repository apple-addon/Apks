.class public Lcom/auraudio/music/musicinfofetchermaster/glide/CustomGlideModule;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf3/a;


# instance fields
.field public a:Landroid/content/Context;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/musicinfofetchermaster/glide/CustomGlideModule;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/CustomGlideModule;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Landroid/content/Context;LI2/l;)V
    .locals 2

    .line 1
    new-instance p1, Lcom/auraudio/music/musicinfofetchermaster/glide/b$a;

    .line 2
    .line 3
    invoke-direct {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 7
    .line 8
    const-class v1, Ljava/io/InputStream;

    .line 9
    .line 10
    invoke-virtual {p2, v0, v1, p1}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public b(Landroid/content/Context;LI2/m;)V
    .locals 3

    .line 1
    sget v0, Lcom/auraudio/music/musicinfofetchermaster/R$id;->glide_tag_id:I

    .line 2
    .line 3
    invoke-static {v0}, Lcom/bumptech/glide/request/target/n;->setTagId(I)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LM2/a;->b:LM2/a;

    .line 7
    .line 8
    invoke-virtual {p2, v0}, LI2/m;->c(LM2/a;)LI2/m;

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/CustomGlideModule;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Runtime;->maxMemory()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    long-to-int p1, v0

    .line 22
    div-int/lit8 p1, p1, 0x8

    .line 23
    .line 24
    new-instance v0, LQ2/d;

    .line 25
    .line 26
    new-instance v1, Lcom/auraudio/music/musicinfofetchermaster/glide/CustomGlideModule$a;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Lcom/auraudio/music/musicinfofetchermaster/glide/CustomGlideModule$a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/glide/CustomGlideModule;)V

    .line 29
    .line 30
    .line 31
    const/high16 v2, 0x1f400000

    .line 32
    .line 33
    invoke-direct {v0, v1, v2}, LQ2/d;-><init>(LQ2/d$c;I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2, v0}, LI2/m;->d(LQ2/a$a;)LI2/m;

    .line 37
    .line 38
    .line 39
    new-instance v0, LQ2/h;

    .line 40
    .line 41
    invoke-direct {v0, p1}, LQ2/h;-><init>(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, v0}, LI2/m;->h(LQ2/i;)LI2/m;

    .line 45
    .line 46
    .line 47
    new-instance v0, LP2/f;

    .line 48
    .line 49
    invoke-direct {v0, p1}, LP2/f;-><init>(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, v0}, LI2/m;->b(LP2/c;)LI2/m;

    .line 53
    .line 54
    .line 55
    return-void
.end method
