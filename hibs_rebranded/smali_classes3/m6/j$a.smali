.class public Lm6/j$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/j;->E1()Lc6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lc6/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lm6/j;


# direct methods
.method public constructor <init>(Lm6/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/j$a;->a:Lm6/j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lc6/b;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lc6/b;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_4

    .line 6
    .line 7
    iget-object v0, p0, Lm6/j$a;->a:Lm6/j;

    .line 8
    .line 9
    iget v1, v0, Lm6/j;->f:I

    .line 10
    .line 11
    invoke-virtual {v0, v1, p1}, Lm6/j;->H1(ILc6/b;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lm6/j$a;->a:Lm6/j;

    .line 22
    .line 23
    invoke-static {p1}, Lm6/j;->B1(Lm6/j;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget-object v0, p0, Lm6/j$a;->a:Lm6/j;

    .line 28
    .line 29
    iget v1, v0, Lm6/j;->f:I

    .line 30
    .line 31
    invoke-virtual {v0, v1, p1}, Lm6/j;->G1(ILjava/lang/String;)Lcom/auraudio/music/online/onlinesource/b;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v0, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    if-nez p1, :cond_1

    .line 41
    .line 42
    iget-object v1, p0, Lm6/j$a;->a:Lm6/j;

    .line 43
    .line 44
    invoke-static {v1}, Lm6/j;->B1(Lm6/j;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    const/4 v1, 0x0

    .line 48
    :goto_0
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-ge v1, v2, :cond_2

    .line 53
    .line 54
    invoke-interface {p1, v1}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->create(Lcom/auraudio/music/online/onlinesource/a;)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    add-int/lit8 v1, v1, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_3

    .line 73
    .line 74
    iget-object p1, p0, Lm6/j$a;->a:Lm6/j;

    .line 75
    .line 76
    invoke-static {p1}, Lm6/j;->B1(Lm6/j;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_3
    iget-object v1, p0, Lm6/j$a;->a:Lm6/j;

    .line 81
    .line 82
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/b;->getTotalNumberOfItems()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    invoke-static {v1, p1, v0}, Lm6/j;->C1(Lm6/j;ILjava/util/List;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    iget-object p1, p0, Lm6/j$a;->a:Lm6/j;

    .line 91
    .line 92
    invoke-static {p1}, Lm6/j;->B1(Lm6/j;)V

    .line 93
    .line 94
    .line 95
    :goto_1
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lm6/j$a;->a:Lm6/j;

    .line 2
    .line 3
    invoke-static {p1}, Lm6/j;->B1(Lm6/j;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lm6/j$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
