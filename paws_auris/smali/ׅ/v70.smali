.class public final Lׅ/v70;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final synthetic A:Landroidx/fragment/app/A;

.field public final B:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public А:Lkotlin/jvm/internal/FunctionReferenceImpl;

.field public В:Z


# direct methods
.method public constructor <init>(Landroidx/fragment/app/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/v70;->A:Landroidx/fragment/app/A;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lׅ/v70;->В:Z

    .line 8
    .line 9
    new-instance p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lׅ/v70;->B:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final В()V
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    iget-object v2, p0, Lׅ/v70;->A:Landroidx/fragment/app/A;

    .line 7
    .line 8
    const-string v3, "FragmentManager"

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v4, "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager "

    .line 15
    .line 16
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v3, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :cond_0
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string v1, "cancelBackStackTransition for transition "

    .line 38
    .line 39
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, v2, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    :cond_1
    iget-object v0, v2, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 55
    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    iput-boolean v1, v0, Lׅ/cc;->О:Z

    .line 60
    .line 61
    invoke-virtual {v0}, Lׅ/cc;->Х()V

    .line 62
    .line 63
    .line 64
    iget-object v0, v2, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 65
    .line 66
    new-instance v3, Lׅ/u70;

    .line 67
    .line 68
    const/4 v4, 0x0

    .line 69
    invoke-direct {v3, v4, v2}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-object v4, v0, Lׅ/m80;->р:Ljava/util/ArrayList;

    .line 73
    .line 74
    if-nez v4, :cond_2

    .line 75
    .line 76
    new-instance v4, Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object v4, v0, Lׅ/m80;->р:Ljava/util/ArrayList;

    .line 82
    .line 83
    :cond_2
    iget-object v0, v0, Lׅ/m80;->р:Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    iget-object v0, v2, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 89
    .line 90
    const/4 v3, 0x1

    .line 91
    invoke-virtual {v0, v1, v3}, Lׅ/cc;->X(ZZ)I

    .line 92
    .line 93
    .line 94
    iput-boolean v3, v2, Landroidx/fragment/app/A;->y:Z

    .line 95
    .line 96
    invoke-virtual {v2, v3}, Landroidx/fragment/app/A;->с(Z)Z

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2}, Landroidx/fragment/app/A;->f()V

    .line 100
    .line 101
    .line 102
    iput-boolean v1, v2, Landroidx/fragment/app/A;->y:Z

    .line 103
    .line 104
    const/4 v0, 0x0

    .line 105
    iput-object v0, v2, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 106
    .line 107
    :cond_3
    return-void
.end method
