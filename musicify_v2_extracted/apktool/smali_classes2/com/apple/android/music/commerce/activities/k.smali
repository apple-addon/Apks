.class public final synthetic Lcom/apple/android/music/commerce/activities/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/k;->a:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/music/utils/StoreListener$c;

    .line 2
    .line 3
    sget v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/commerce/activities/k;->a:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 6
    .line 7
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    iget-boolean v0, p1, Lcom/apple/android/music/utils/StoreListener$c;->b:Z

    .line 14
    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v1, "onChanged: showLoginDialog getStartSignInEventLiveData: "

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, ", this = "

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", "

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-boolean v1, p1, Lcom/apple/android/music/utils/StoreListener$c;->b:Z

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/4 v1, 0x0

    .line 48
    const-string v2, "StoreBaseActivity"

    .line 49
    .line 50
    invoke-static {v2, v0, v1}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 51
    .line 52
    .line 53
    iget-boolean v0, p1, Lcom/apple/android/music/utils/StoreListener$c;->b:Z

    .line 54
    .line 55
    if-nez v0, :cond_0

    .line 56
    .line 57
    const/4 v0, 0x1

    .line 58
    iput-boolean v0, p1, Lcom/apple/android/music/utils/StoreListener$c;->b:Z

    .line 59
    .line 60
    iget-object p1, p1, Lcom/apple/android/music/utils/StoreListener$c;->a:Landroid/os/Bundle;

    .line 61
    .line 62
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->p0(Landroid/os/Bundle;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    return-void
.end method
