.class public final synthetic LO3/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO3/y$d;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lz3/r;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lz3/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO3/w;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, LO3/w;->b:Lz3/r;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getScore(Ljava/lang/Object;)I
    .locals 5

    .line 1
    check-cast p1, LO3/r;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO3/w;->b:Lz3/r;

    .line 7
    .line 8
    iget-object v1, v0, Lz3/r;->o:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, p1, LO3/r;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v3, 0x1

    .line 17
    const/4 v4, 0x0

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    invoke-static {v0}, LO3/y;->c(Lz3/r;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v1, v4

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    move v1, v3

    .line 34
    :goto_1
    if-eqz v1, :cond_2

    .line 35
    .line 36
    iget-object p0, p0, LO3/w;->a:Landroid/content/Context;

    .line 37
    .line 38
    invoke-virtual {p1, p0, v0, v4}, LO3/r;->c(Landroid/content/Context;Lz3/r;Z)Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    invoke-virtual {p1, v0}, LO3/r;->d(Lz3/r;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    return v3

    .line 51
    :cond_2
    return v4
.end method
