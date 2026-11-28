.class public Ld6/f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld6/f;->N1()Lc6/a;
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
.field public final synthetic a:Ld6/f;


# direct methods
.method public constructor <init>(Ld6/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld6/f$a;->a:Ld6/f;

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
    iget-object v0, p0, Ld6/f$a;->a:Ld6/f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Ld6/f;->C1(Ld6/f;Z)Z

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lc6/b;->b()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_4

    .line 12
    .line 13
    iget-object v0, p0, Ld6/f$a;->a:Ld6/f;

    .line 14
    .line 15
    iget v2, v0, Ld6/f;->f:I

    .line 16
    .line 17
    invoke-virtual {v0, v2, p1}, Ld6/f;->Q1(ILc6/b;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, Ld6/f$a;->a:Ld6/f;

    .line 28
    .line 29
    invoke-static {p1}, Ld6/f;->E1(Ld6/f;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iget-object v0, p0, Ld6/f$a;->a:Ld6/f;

    .line 34
    .line 35
    iget v2, v0, Ld6/f;->f:I

    .line 36
    .line 37
    invoke-virtual {v0, v2, p1}, Ld6/f;->O1(ILjava/lang/String;)Lcom/auraudio/music/online/onlinesource/b;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance v0, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    if-nez p1, :cond_1

    .line 47
    .line 48
    iget-object v2, p0, Ld6/f$a;->a:Ld6/f;

    .line 49
    .line 50
    invoke-static {v2}, Ld6/f;->E1(Ld6/f;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-ge v1, v2, :cond_2

    .line 58
    .line 59
    invoke-interface {p1, v1}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->create(Lcom/auraudio/music/online/onlinesource/a;)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    add-int/lit8 v1, v1, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-nez v1, :cond_3

    .line 78
    .line 79
    iget-object p1, p0, Ld6/f$a;->a:Ld6/f;

    .line 80
    .line 81
    invoke-static {p1}, Ld6/f;->E1(Ld6/f;)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    iget-object v1, p0, Ld6/f$a;->a:Ld6/f;

    .line 86
    .line 87
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/b;->getTotalNumberOfItems()I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    invoke-static {v1, p1, v0}, Ld6/f;->F1(Ld6/f;ILjava/util/List;)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_4
    iget-object p1, p0, Ld6/f$a;->a:Ld6/f;

    .line 96
    .line 97
    invoke-static {p1}, Ld6/f;->E1(Ld6/f;)V

    .line 98
    .line 99
    .line 100
    :goto_1
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Ld6/f$a;->a:Ld6/f;

    .line 2
    .line 3
    invoke-static {p1}, Ld6/f;->E1(Ld6/f;)V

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
    invoke-virtual {p0, p1}, Ld6/f$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
