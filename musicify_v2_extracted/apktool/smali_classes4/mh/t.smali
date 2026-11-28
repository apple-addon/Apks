.class public final synthetic Lmh/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lmh/B;


# instance fields
.field public final synthetic a:Lmh/u;


# direct methods
.method public synthetic constructor <init>(Lmh/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lmh/t;->a:Lmh/u;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()V
    .locals 1

    .line 1
    iget-object p0, p0, Lmh/t;->a:Lmh/u;

    .line 2
    .line 3
    iget-object p0, p0, Lmh/u;->L:Lmh/g;

    .line 4
    .line 5
    iget-object p0, p0, Lmh/g;->e:Ljava/util/LinkedHashSet;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lmh/B;

    .line 22
    .line 23
    invoke-interface {v0}, Lmh/B;->invoke()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method
