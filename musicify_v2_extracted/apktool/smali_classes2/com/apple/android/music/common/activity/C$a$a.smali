.class public final Lcom/apple/android/music/common/activity/C$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/C$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/activity/C$a$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/ConsumptionOnlyActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/ConsumptionOnlyActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/C$a$a;->a:Lcom/apple/android/music/common/activity/ConsumptionOnlyActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LP9/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/activity/C$a$a;->a:Lcom/apple/android/music/common/activity/ConsumptionOnlyActivity;

    .line 4
    .line 5
    iget-object p2, p1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 6
    .line 7
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    sget-object p2, Lcom/apple/android/music/common/activity/C$a$a$a;->a:[I

    .line 11
    .line 12
    iget-object v0, p1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    aget p2, p2, v0

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    if-eq p2, v0, :cond_3

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    if-eq p2, v0, :cond_0

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_0
    iget-object p1, p1, LP9/a;->b:Ljava/lang/Object;

    .line 28
    .line 29
    instance-of p2, p1, LP9/i;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    if-eqz p2, :cond_1

    .line 33
    .line 34
    check-cast p1, LP9/i;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move-object p1, v0

    .line 38
    :goto_0
    if-eqz p1, :cond_2

    .line 39
    .line 40
    iget-boolean p1, p1, LP9/i;->a:Z

    .line 41
    .line 42
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :cond_2
    if-eqz v0, :cond_6

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-static {p0, p1}, Lcom/apple/android/music/common/activity/ConsumptionOnlyActivity;->Z0(Lcom/apple/android/music/common/activity/ConsumptionOnlyActivity;Z)V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/ConsumptionOnlyActivity;->c0()Lcom/apple/android/music/common/views/Loader;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-eqz p1, :cond_4

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 63
    .line 64
    .line 65
    :cond_4
    const p1, 0x7f0a085d

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 73
    .line 74
    invoke-static {}, LA/b;->g()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_5

    .line 79
    .line 80
    const p1, 0x7f140150

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_5
    const p1, 0x7f140a15

    .line 85
    .line 86
    .line 87
    :goto_1
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 88
    .line 89
    .line 90
    :cond_6
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0
.end method
