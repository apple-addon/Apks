.class public final Lja/f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LO2/a;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.preferences.AppStatePreferencesManager$clearAllPreferencesInternal$2"
    f = "AppStatePreferencesManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:J

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:I


# direct methods
.method public constructor <init>(JZZZZZLjava/lang/String;ILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JZZZZZ",
            "Ljava/lang/String;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lja/f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, Lja/f;->b:J

    .line 2
    .line 3
    iput-boolean p3, p0, Lja/f;->c:Z

    .line 4
    .line 5
    iput-boolean p4, p0, Lja/f;->d:Z

    .line 6
    .line 7
    iput-boolean p5, p0, Lja/f;->e:Z

    .line 8
    .line 9
    iput-boolean p6, p0, Lja/f;->f:Z

    .line 10
    .line 11
    iput-boolean p7, p0, Lja/f;->g:Z

    .line 12
    .line 13
    iput-object p8, p0, Lja/f;->h:Ljava/lang/String;

    .line 14
    .line 15
    iput p9, p0, Lja/f;->j:I

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1, p10}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lja/f;

    .line 2
    .line 3
    iget-object v8, p0, Lja/f;->h:Ljava/lang/String;

    .line 4
    .line 5
    iget v9, p0, Lja/f;->j:I

    .line 6
    .line 7
    iget-wide v1, p0, Lja/f;->b:J

    .line 8
    .line 9
    iget-boolean v3, p0, Lja/f;->c:Z

    .line 10
    .line 11
    iget-boolean v4, p0, Lja/f;->d:Z

    .line 12
    .line 13
    iget-boolean v5, p0, Lja/f;->e:Z

    .line 14
    .line 15
    iget-boolean v6, p0, Lja/f;->f:Z

    .line 16
    .line 17
    iget-boolean v7, p0, Lja/f;->g:Z

    .line 18
    .line 19
    move-object v10, p2

    .line 20
    invoke-direct/range {v0 .. v10}, Lja/f;-><init>(JZZZZZLjava/lang/String;ILkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, v0, Lja/f;->a:Ljava/lang/Object;

    .line 24
    .line 25
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LO2/a;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lja/f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lja/f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lja/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lja/f;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LO2/a;

    .line 9
    .line 10
    invoke-virtual {p1}, LO2/a;->f()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p1, LO2/a;->a:Ljava/util/LinkedHashMap;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 16
    .line 17
    .line 18
    sget-object v0, Lja/c;->h:LO2/e$a;

    .line 19
    .line 20
    new-instance v1, Ljava/lang/Long;

    .line 21
    .line 22
    iget-wide v2, p0, Lja/f;->b:J

    .line 23
    .line 24
    invoke-direct {v1, v2, v3}, Ljava/lang/Long;-><init>(J)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    sget-object v0, Lja/c;->K:LO2/e$a;

    .line 31
    .line 32
    iget-boolean v1, p0, Lja/f;->c:Z

    .line 33
    .line 34
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    sget-object v0, Lja/c;->y:LO2/e$a;

    .line 42
    .line 43
    iget-boolean v1, p0, Lja/f;->d:Z

    .line 44
    .line 45
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    sget-object v0, Lja/c;->L:LO2/e$a;

    .line 53
    .line 54
    iget-boolean v1, p0, Lja/f;->e:Z

    .line 55
    .line 56
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    sget-object v0, Lja/c;->a:Lja/c;

    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    sget-object v0, Lja/c;->J:LO2/e$a;

    .line 69
    .line 70
    iget-boolean v1, p0, Lja/f;->f:Z

    .line 71
    .line 72
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    sget-object v0, Lja/c;->t:LO2/e$a;

    .line 80
    .line 81
    iget-boolean v1, p0, Lja/f;->g:Z

    .line 82
    .line 83
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    sget-object v0, Lja/c;->j:LO2/e$a;

    .line 91
    .line 92
    iget-object v1, p0, Lja/f;->h:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    iget p0, p0, Lja/f;->j:I

    .line 103
    .line 104
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    sget-object v0, Lja/Y;->F:LO2/e$a;

    .line 109
    .line 110
    invoke-virtual {p1, v0, p0}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object p0
.end method
