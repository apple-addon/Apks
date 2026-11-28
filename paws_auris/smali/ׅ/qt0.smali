.class public final synthetic Lׅ/qt0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/nk0;


# instance fields
.field public final synthetic A:Lׅ/jk0;

.field public final synthetic B:Lׅ/ft0;

.field public final synthetic X:Lׅ/hu0;


# direct methods
.method public synthetic constructor <init>(Lׅ/ft0;Lׅ/jk0;Lׅ/hu0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/qt0;->B:Lׅ/ft0;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/qt0;->A:Lׅ/jk0;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/qt0;->X:Lׅ/hu0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final В(Lׅ/qk0;Lׅ/ik0;)V
    .locals 9

    .line 1
    iget-object p1, p0, Lׅ/qt0;->B:Lׅ/ft0;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/lang/Runnable;

    .line 9
    .line 10
    iget-object v1, p1, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 13
    .line 14
    sget-object v2, Lׅ/ik0;->Companion:Lׅ/gk0;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    const-string v2, "state"

    .line 20
    .line 21
    iget-object v3, p0, Lׅ/qt0;->A:Lׅ/jk0;

    .line 22
    .line 23
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/4 v4, 0x0

    .line 31
    const/4 v5, 0x4

    .line 32
    const/4 v6, 0x3

    .line 33
    const/4 v7, 0x2

    .line 34
    if-eq v2, v7, :cond_2

    .line 35
    .line 36
    if-eq v2, v6, :cond_1

    .line 37
    .line 38
    if-eq v2, v5, :cond_0

    .line 39
    .line 40
    move-object v2, v4

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    sget-object v2, Lׅ/ik0;->ON_RESUME:Lׅ/ik0;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    sget-object v2, Lׅ/ik0;->ON_START:Lׅ/ik0;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    sget-object v2, Lׅ/ik0;->ON_CREATE:Lׅ/ik0;

    .line 49
    .line 50
    :goto_0
    iget-object v8, p0, Lׅ/qt0;->X:Lׅ/hu0;

    .line 51
    .line 52
    if-ne p2, v2, :cond_3

    .line 53
    .line 54
    invoke-virtual {v1, v8}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_3
    sget-object v2, Lׅ/ik0;->ON_DESTROY:Lׅ/ik0;

    .line 62
    .line 63
    if-ne p2, v2, :cond_4

    .line 64
    .line 65
    invoke-virtual {p1, v8}, Lׅ/ft0;->v(Lׅ/hu0;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_4
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eq p1, v7, :cond_7

    .line 74
    .line 75
    if-eq p1, v6, :cond_6

    .line 76
    .line 77
    if-eq p1, v5, :cond_5

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_5
    sget-object v4, Lׅ/ik0;->ON_PAUSE:Lׅ/ik0;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_6
    sget-object v4, Lׅ/ik0;->ON_STOP:Lׅ/ik0;

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_7
    move-object v4, v2

    .line 87
    :goto_1
    if-ne p2, v4, :cond_8

    .line 88
    .line 89
    invoke-virtual {v1, v8}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 93
    .line 94
    .line 95
    :cond_8
    return-void
.end method
