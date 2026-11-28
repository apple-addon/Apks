.class public abstract LPc/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LOc/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Model:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LOc/r<",
        "TModel;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LOc/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOc/r<",
            "LOc/j;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LOc/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LPc/a;->a:LOc/r;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;IILIc/i;)LOc/r$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModel;II",
            "LIc/i;",
            ")",
            "LOc/r$a<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LPc/a;->c(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance v0, LOc/j;

    .line 14
    .line 15
    sget-object v1, LOc/k;->a:LOc/m;

    .line 16
    .line 17
    invoke-direct {v0, p1, v1}, LOc/j;-><init>(Ljava/lang/String;LOc/m;)V

    .line 18
    .line 19
    .line 20
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 21
    .line 22
    iget-object p0, p0, LPc/a;->a:LOc/r;

    .line 23
    .line 24
    invoke-interface {p0, v0, p2, p3, p4}, LOc/r;->b(Ljava/lang/Object;IILIc/i;)LOc/r$a;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_3

    .line 29
    .line 30
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    new-instance p2, LOc/r$a;

    .line 38
    .line 39
    new-instance p3, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 42
    .line 43
    .line 44
    move-result p4

    .line 45
    invoke-direct {p3, p4}, Ljava/util/ArrayList;-><init>(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result p4

    .line 56
    if-eqz p4, :cond_2

    .line 57
    .line 58
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p4

    .line 62
    check-cast p4, Ljava/lang/String;

    .line 63
    .line 64
    new-instance v0, LOc/j;

    .line 65
    .line 66
    invoke-direct {v0, p4}, LOc/j;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    iget-object p1, p0, LOc/r$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 74
    .line 75
    iget-object p0, p0, LOc/r$a;->a:LIc/f;

    .line 76
    .line 77
    invoke-direct {p2, p0, p3, p1}, LOc/r$a;-><init>(LIc/f;Ljava/util/List;Lcom/bumptech/glide/load/data/d;)V

    .line 78
    .line 79
    .line 80
    return-object p2

    .line 81
    :cond_3
    :goto_1
    return-object p0
.end method

.method public abstract c(Ljava/lang/Object;)Ljava/lang/String;
.end method
