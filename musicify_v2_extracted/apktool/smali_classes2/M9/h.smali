.class public final LM9/h;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final e:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public a:Ljava/lang/String;

.field public final b:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Landroidx/navigation/fragment/NavHostFragment;",
            ">;"
        }
    .end annotation
.end field

.field public c:Ljava/lang/String;

.field public d:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LM9/h;->e:Ljava/util/HashMap;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LM9/h;->b:Ljava/util/HashSet;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, LM9/h;->c:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Landroidx/fragment/app/H;)Landroidx/navigation/fragment/NavHostFragment;
    .locals 3

    .line 1
    iget p0, p0, LM9/h;->d:I

    .line 2
    .line 3
    iget-object v0, p1, Landroidx/fragment/app/G;->y:Landroidx/fragment/app/o;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    instance-of v1, v0, Landroidx/navigation/fragment/NavHostFragment;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Landroidx/navigation/fragment/NavHostFragment;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p1, Landroidx/fragment/app/G;->c:Landroidx/fragment/app/Q;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/fragment/app/Q;->f()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroidx/fragment/app/o;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getId()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-ne v2, p0, :cond_1

    .line 41
    .line 42
    invoke-virtual {v1}, Landroidx/fragment/app/o;->isVisible()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    instance-of v2, v1, Landroidx/navigation/fragment/NavHostFragment;

    .line 49
    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    check-cast v1, Landroidx/navigation/fragment/NavHostFragment;

    .line 53
    .line 54
    return-object v1

    .line 55
    :cond_2
    invoke-virtual {p1}, Landroidx/fragment/app/G;->H()I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    add-int/lit8 p0, p0, -0x1

    .line 60
    .line 61
    :goto_0
    if-ltz p0, :cond_4

    .line 62
    .line 63
    iget-object v0, p1, Landroidx/fragment/app/G;->d:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Landroidx/fragment/app/G$k;

    .line 70
    .line 71
    invoke-interface {v0}, Landroidx/fragment/app/G$k;->getName()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p1, v0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-eqz v0, :cond_3

    .line 80
    .line 81
    instance-of v1, v0, Landroidx/navigation/fragment/NavHostFragment;

    .line 82
    .line 83
    if-eqz v1, :cond_3

    .line 84
    .line 85
    check-cast v0, Landroidx/navigation/fragment/NavHostFragment;

    .line 86
    .line 87
    return-object v0

    .line 88
    :cond_3
    add-int/lit8 p0, p0, -0x1

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_4
    const/4 p0, 0x0

    .line 92
    return-object p0
.end method

.method public final b(Landroidx/fragment/app/H;I)V
    .locals 4

    .line 1
    sget-object v0, LM9/h;->e:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroidx/fragment/app/G;->Q()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    new-instance v0, Landroidx/fragment/app/a;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, LM9/h;->a(Landroidx/fragment/app/H;)Landroidx/navigation/fragment/NavHostFragment;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroidx/fragment/app/a;->l(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p1, p2}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroidx/navigation/fragment/NavHostFragment;

    .line 39
    .line 40
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {v1, v2}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Landroidx/fragment/app/o;->isDetached()Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    new-instance v2, Landroidx/fragment/app/S$a;

    .line 54
    .line 55
    const/4 v3, 0x7

    .line 56
    invoke-direct {v2, v1, v3}, Landroidx/fragment/app/S$a;-><init>(Landroidx/fragment/app/o;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v2}, Landroidx/fragment/app/S;->b(Landroidx/fragment/app/S$a;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    invoke-virtual {v0, v1}, Landroidx/fragment/app/a;->p(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 63
    .line 64
    .line 65
    iget-object p0, p0, LM9/h;->c:Ljava/lang/String;

    .line 66
    .line 67
    if-eqz p0, :cond_3

    .line 68
    .line 69
    invoke-virtual {v0, p2}, Landroidx/fragment/app/S;->c(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    :cond_3
    invoke-virtual {v0, v1}, Landroidx/fragment/app/a;->o(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 73
    .line 74
    .line 75
    const/4 p0, 0x1

    .line 76
    iput-boolean p0, v0, Landroidx/fragment/app/S;->p:Z

    .line 77
    .line 78
    const/4 p0, 0x0

    .line 79
    invoke-virtual {v0, p0}, Landroidx/fragment/app/a;->h(Z)I

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, Landroidx/fragment/app/G;->B()V

    .line 83
    .line 84
    .line 85
    return-void
.end method
