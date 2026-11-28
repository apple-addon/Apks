.class public final Lcom/apple/android/music/common/r$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lkotlin/coroutines/Continuation;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/coroutines/Continuation<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Lcom/apple/android/music/common/r;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/r;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/r$a;->b:Lcom/apple/android/music/common/r;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/r$a;->a:Landroid/view/View;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getContext()Lei/e;
    .locals 0

    .line 1
    sget-object p0, Lei/f;->a:Lei/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/r$a;->b:Lcom/apple/android/music/common/r;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {v0, p1, v1}, Lcom/apple/android/music/utils/c1;->a(Landroid/content/Context;Landroid/net/Uri;Z)LM9/s$a;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/common/r$a;->a:Landroid/view/View;

    .line 19
    .line 20
    invoke-static {p0, p1}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    invoke-static {v0}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-static {}, LM9/i;->a()LM9/i;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iget-object p0, p1, LM9/s$a;->b:Landroid/content/Intent;

    .line 38
    .line 39
    if-eqz p0, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    instance-of p0, v0, LM9/m;

    .line 43
    .line 44
    if-eqz p0, :cond_3

    .line 45
    .line 46
    iget-object p0, p1, LM9/s$a;->a:Landroid/os/Bundle;

    .line 47
    .line 48
    const-string p1, "dialog_overlay"

    .line 49
    .line 50
    const-class v2, Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;

    .line 51
    .line 52
    invoke-static {p0, p1, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->l(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;->getFragmentForRequestCode(Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;)Landroidx/fragment/app/o;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    new-instance v2, LM9/q;

    .line 63
    .line 64
    invoke-direct {v2, v1}, LM9/q;-><init>(Z)V

    .line 65
    .line 66
    .line 67
    invoke-static {v0, p1, p0, v2}, LM9/i;->b(Landroid/content/Context;Landroidx/fragment/app/o;Landroid/os/Bundle;LM9/q;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    iget-object p0, p1, LM9/s$a;->b:Landroid/content/Intent;

    .line 72
    .line 73
    if-eqz p0, :cond_2

    .line 74
    .line 75
    const/16 p1, 0x22

    .line 76
    .line 77
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->s0(Landroid/content/Intent;I)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    :cond_3
    :goto_0
    return-void
.end method
