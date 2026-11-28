.class public final synthetic Lcom/apple/android/music/common/actionsheet/c0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;

.field public final synthetic b:[Lcom/apple/android/music/common/actionsheet/d0$a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;[Lcom/apple/android/music/common/actionsheet/d0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/c0;->a:Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/c0;->b:[Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/c0;->a:Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/c0;->b:[Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->setData([Lcom/apple/android/music/common/actionsheet/d0$a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
