.class public final LO7/g$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO7/g;->f()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lzh/o<",
        "Ljava/util/List<",
        "Lv6/a$a;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LO7/g;


# direct methods
.method public constructor <init>(LO7/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO7/g$a;->a:LO7/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 0

    .line 1
    iget-object p0, p0, LO7/g$a;->a:LO7/g;

    .line 2
    .line 3
    iput-object p1, p0, LO7/g;->b:LAh/b;

    .line 4
    .line 5
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LO7/g$a;->a:LO7/g;

    .line 5
    .line 6
    invoke-virtual {p0}, LO7/g;->g()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LO7/g$a;->a:LO7/g;

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    iput v0, p0, LO7/g;->d:I

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    new-instance v0, LO7/b;

    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string v2, "FOUND "

    .line 22
    .line 23
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v2, " corrupted artwork instances"

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    iget-object v0, p0, LO7/g;->e:LXh/b;

    .line 49
    .line 50
    new-instance v1, LO7/d;

    .line 51
    .line 52
    iget p0, p0, LO7/g;->d:I

    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 59
    .line 60
    .line 61
    invoke-direct {v1, p0, v2, p1}, LO7/d;-><init>(IILjava/util/List;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method
