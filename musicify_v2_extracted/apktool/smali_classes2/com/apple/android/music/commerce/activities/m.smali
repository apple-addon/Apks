.class public final synthetic Lcom/apple/android/music/commerce/activities/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LVe/e;


# instance fields
.field public final synthetic a:Landroid/content/ContextWrapper;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/content/ContextWrapper;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/m;->a:Landroid/content/ContextWrapper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/activities/m;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 2
    .line 3
    sget v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/m;->a:Landroid/content/ContextWrapper;

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "content-type"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "Content-Type"

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    :cond_0
    if-eqz v1, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const-string v1, ""

    .line 38
    .line 39
    :goto_0
    const-string v2, "text/html"

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    iget-object v1, v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->j0:Lcom/apple/android/music/utils/J0;

    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {p1}, Lcom/apple/android/music/utils/J0;->a(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/HashMap;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    iget-object v1, v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->j0:Lcom/apple/android/music/utils/J0;

    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-static {p1}, Lcom/apple/android/music/utils/J0;->a(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/HashMap;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const/4 v1, 0x1

    .line 69
    iget-object p0, p0, Lcom/apple/android/music/commerce/activities/m;->b:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p0, Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v0, p0, v1, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->r0(Ljava/lang/String;ZLjava/util/HashMap;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    if-eqz p0, :cond_3

    .line 82
    .line 83
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-nez p1, :cond_3

    .line 88
    .line 89
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    new-instance v1, Ljava/util/HashMap;

    .line 94
    .line 95
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 96
    .line 97
    .line 98
    const/4 v2, 0x0

    .line 99
    invoke-static {p1, v1, p0, v2}, Lxb/c;->b(Llb/b;Ljava/util/Map;Ljava/lang/String;Lcom/apple/android/music/commerce/fragments/J;)LNj/r0;

    .line 100
    .line 101
    .line 102
    const/4 p0, 0x0

    .line 103
    invoke-virtual {v0, p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 104
    .line 105
    .line 106
    :cond_3
    return-void
.end method

.method public b(LVe/k;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/m;->a:Landroid/content/ContextWrapper;

    .line 2
    .line 3
    check-cast v0, Lcom/google/firebase/messaging/EnhancedIntentService;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/commerce/activities/m;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Landroid/content/Intent;

    .line 8
    .line 9
    invoke-static {v0, p0, p1}, Lcom/google/firebase/messaging/EnhancedIntentService;->b(Lcom/google/firebase/messaging/EnhancedIntentService;Landroid/content/Intent;LVe/k;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
