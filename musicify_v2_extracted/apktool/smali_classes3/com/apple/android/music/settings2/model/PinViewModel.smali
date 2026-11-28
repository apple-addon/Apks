.class public final Lcom/apple/android/music/settings2/model/PinViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/model/PinViewModel$a;,
        Lcom/apple/android/music/settings2/model/PinViewModel$b;,
        Lcom/apple/android/music/settings2/model/PinViewModel$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0003J#\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00040\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\r\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\r\u0010\u0003R\u001a\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u00128\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0018\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/model/PinViewModel;",
        "Landroidx/lifecycle/b0;",
        "<init>",
        "()V",
        "",
        "close",
        "open",
        "",
        "pin",
        "Lkotlin/Function0;",
        "onUnlocked",
        "onPinEntered",
        "(Ljava/lang/String;Loi/a;)V",
        "dismiss",
        "LQj/j0;",
        "Lcom/apple/android/music/settings2/model/PinViewModel$a;",
        "_uiState",
        "LQj/j0;",
        "LQj/x0;",
        "uiState",
        "LQj/x0;",
        "getUiState",
        "()LQj/x0;",
        "storedPin",
        "Ljava/lang/String;",
        "pendingPin",
        "b",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final _uiState:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/settings2/model/PinViewModel$a;",
            ">;"
        }
    .end annotation
.end field

.field private pendingPin:Ljava/lang/String;

.field private storedPin:Ljava/lang/String;

.field private final uiState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/PinViewModel$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/apple/android/music/settings2/model/PinViewModel$a;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->_uiState:LQj/j0;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->uiState:LQj/x0;

    .line 21
    .line 22
    const-string v0, "-1"

    .line 23
    .line 24
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->storedPin:Ljava/lang/String;

    .line 25
    .line 26
    return-void
.end method

.method public static final synthetic access$get_uiState$p(Lcom/apple/android/music/settings2/model/PinViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->_uiState:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$setStoredPin$p(Lcom/apple/android/music/settings2/model/PinViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->storedPin:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method private final close()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->pendingPin:Ljava/lang/String;

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->_uiState:LQj/j0;

    .line 5
    .line 6
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    move-object v2, v1

    .line 11
    check-cast v2, Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 12
    .line 13
    const/16 v3, 0xa

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    invoke-static {v2, v0, v4, v4, v3}, Lcom/apple/android/music/settings2/model/PinViewModel$a;->a(Lcom/apple/android/music/settings2/model/PinViewModel$a;Lcom/apple/android/music/settings2/model/PinViewModel$b;ZII)Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {p0, v1, v2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final dismiss()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/PinViewModel;->close()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final getUiState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/PinViewModel$a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->uiState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onPinEntered(Ljava/lang/String;Loi/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "pin"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onUnlocked"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->_uiState:LQj/j0;

    .line 12
    .line 13
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 18
    .line 19
    iget-object v0, v0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->b:Lcom/apple/android/music/settings2/model/PinViewModel$b;

    .line 20
    .line 21
    sget-object v1, Lcom/apple/android/music/settings2/model/PinViewModel$c;->a:[I

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    aget v0, v1, v0

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    if-eq v0, v1, :cond_6

    .line 31
    .line 32
    const/4 v2, 0x2

    .line 33
    const/4 v3, 0x0

    .line 34
    if-eq v0, v2, :cond_3

    .line 35
    .line 36
    const/4 v2, 0x3

    .line 37
    if-ne v0, v2, :cond_2

    .line 38
    .line 39
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->storedPin:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_0

    .line 46
    .line 47
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/PinViewModel;->close()V

    .line 48
    .line 49
    .line 50
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->_uiState:LQj/j0;

    .line 55
    .line 56
    :cond_1
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    move-object p2, p1

    .line 61
    check-cast p2, Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 62
    .line 63
    iget v0, p2, Lcom/apple/android/music/settings2/model/PinViewModel$a;->d:I

    .line 64
    .line 65
    add-int/2addr v0, v1

    .line 66
    invoke-static {p2, v3, v1, v0, v2}, Lcom/apple/android/music/settings2/model/PinViewModel$a;->a(Lcom/apple/android/music/settings2/model/PinViewModel$a;Lcom/apple/android/music/settings2/model/PinViewModel$b;ZII)Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-interface {p0, p1, p2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    new-instance p0, Lai/n;

    .line 78
    .line 79
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 80
    .line 81
    .line 82
    throw p0

    .line 83
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->pendingPin:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_4

    .line 90
    .line 91
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sget-object v1, Lja/L0;->e:LO2/e$a;

    .line 96
    .line 97
    invoke-virtual {v0, v1, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/PinViewModel;->close()V

    .line 101
    .line 102
    .line 103
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_4
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->pendingPin:Ljava/lang/String;

    .line 108
    .line 109
    iget-object p2, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->_uiState:LQj/j0;

    .line 110
    .line 111
    :cond_5
    invoke-interface {p2}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    move-object p1, p0

    .line 116
    check-cast p1, Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 117
    .line 118
    sget-object v0, Lcom/apple/android/music/settings2/model/PinViewModel$b;->CREATE:Lcom/apple/android/music/settings2/model/PinViewModel$b;

    .line 119
    .line 120
    iget v2, p1, Lcom/apple/android/music/settings2/model/PinViewModel$a;->d:I

    .line 121
    .line 122
    add-int/2addr v2, v1

    .line 123
    invoke-static {p1, v0, v1, v2, v1}, Lcom/apple/android/music/settings2/model/PinViewModel$a;->a(Lcom/apple/android/music/settings2/model/PinViewModel$a;Lcom/apple/android/music/settings2/model/PinViewModel$b;ZII)Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-interface {p2, p0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    if-eqz p0, :cond_5

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_6
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->pendingPin:Ljava/lang/String;

    .line 135
    .line 136
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->_uiState:LQj/j0;

    .line 137
    .line 138
    :cond_7
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    move-object p2, p1

    .line 143
    check-cast p2, Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 144
    .line 145
    sget-object v0, Lcom/apple/android/music/settings2/model/PinViewModel$b;->CONFIRM:Lcom/apple/android/music/settings2/model/PinViewModel$b;

    .line 146
    .line 147
    iget v2, p2, Lcom/apple/android/music/settings2/model/PinViewModel$a;->d:I

    .line 148
    .line 149
    add-int/2addr v2, v1

    .line 150
    const/4 v3, 0x0

    .line 151
    invoke-static {p2, v0, v3, v2, v1}, Lcom/apple/android/music/settings2/model/PinViewModel$a;->a(Lcom/apple/android/music/settings2/model/PinViewModel$a;Lcom/apple/android/music/settings2/model/PinViewModel$b;ZII)Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    invoke-interface {p0, p1, p2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    if-eqz p1, :cond_7

    .line 160
    .line 161
    :goto_0
    return-void
.end method

.method public final open()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/PinViewModel;->pendingPin:Ljava/lang/String;

    .line 3
    .line 4
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    new-instance v2, Lcom/apple/android/music/settings2/model/PinViewModel$d;

    .line 9
    .line 10
    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/settings2/model/PinViewModel$d;-><init>(Lcom/apple/android/music/settings2/model/PinViewModel;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x3

    .line 14
    invoke-static {v1, v0, v0, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 15
    .line 16
    .line 17
    return-void
.end method
