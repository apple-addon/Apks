.class public Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf3/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c;,
        Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$b;
    }
.end annotation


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


# virtual methods
.method public a(Landroid/content/Context;LI2/l;)V
    .locals 1

    .line 1
    new-instance p1, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c$b;

    .line 2
    .line 3
    invoke-direct {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v0, Ljava/io/InputStream;

    .line 7
    .line 8
    invoke-virtual {p2, v0, v0, p1}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public b(Landroid/content/Context;LI2/m;)V
    .locals 3

    .line 1
    sget-object v0, LM2/a;->b:LM2/a;

    .line 2
    .line 3
    invoke-virtual {p2, v0}, LI2/m;->c(LM2/a;)LI2/m;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Runtime;->maxMemory()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    long-to-int v1, v0

    .line 15
    div-int/lit8 v1, v1, 0x8

    .line 16
    .line 17
    new-instance v0, LQ2/d;

    .line 18
    .line 19
    new-instance v2, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$a;

    .line 20
    .line 21
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule;Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    const/high16 p1, 0x1f400000

    .line 25
    .line 26
    invoke-direct {v0, v2, p1}, LQ2/d;-><init>(LQ2/d$c;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v0}, LI2/m;->d(LQ2/a$a;)LI2/m;

    .line 30
    .line 31
    .line 32
    new-instance p1, LQ2/h;

    .line 33
    .line 34
    invoke-direct {p1, v1}, LQ2/h;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p1}, LI2/m;->h(LQ2/i;)LI2/m;

    .line 38
    .line 39
    .line 40
    new-instance p1, LP2/f;

    .line 41
    .line 42
    invoke-direct {p1, v1}, LP2/f;-><init>(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2, p1}, LI2/m;->b(LP2/c;)LI2/m;

    .line 46
    .line 47
    .line 48
    return-void
.end method
