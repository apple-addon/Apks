.class public Lcom/android/billingclient/api/n$c$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/android/billingclient/api/n$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Z

.field public d:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/android/billingclient/api/n$c$a;->d:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/android/billingclient/api/T0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    iput p1, p0, Lcom/android/billingclient/api/n$c$a;->d:I

    return-void
.end method

.method public static synthetic e(Lcom/android/billingclient/api/n$c$a;)Lcom/android/billingclient/api/n$c$a;
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/android/billingclient/api/n$c$a;->c:Z

    return-object p0
.end method


# virtual methods
.method public a()Lcom/android/billingclient/api/n$c;
    .locals 4
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/n$c$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    :cond_0
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    :goto_0
    iget-object v3, p0, Lcom/android/billingclient/api/n$c$a;->b:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    xor-int/2addr v2, v3

    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    if-nez v2, :cond_2

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 33
    .line 34
    const-string v1, "Please provide Old SKU purchase information(token/id) or original external transaction id, not both."

    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v0

    .line 40
    :cond_3
    :goto_1
    iget-boolean v3, p0, Lcom/android/billingclient/api/n$c$a;->c:Z

    .line 41
    .line 42
    if-nez v3, :cond_5

    .line 43
    .line 44
    if-nez v0, :cond_5

    .line 45
    .line 46
    if-eqz v2, :cond_4

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 50
    .line 51
    const-string v1, "Old SKU purchase information(token/id) or original external transaction id must be provided."

    .line 52
    .line 53
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw v0

    .line 57
    :cond_5
    :goto_2
    new-instance v0, Lcom/android/billingclient/api/n$c;

    .line 58
    .line 59
    invoke-direct {v0, v1}, Lcom/android/billingclient/api/n$c;-><init>(Lcom/android/billingclient/api/T0;)V

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, Lcom/android/billingclient/api/n$c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {v0, v1}, Lcom/android/billingclient/api/n$c;->f(Lcom/android/billingclient/api/n$c;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iget v1, p0, Lcom/android/billingclient/api/n$c$a;->d:I

    .line 68
    .line 69
    invoke-static {v0, v1}, Lcom/android/billingclient/api/n$c;->h(Lcom/android/billingclient/api/n$c;I)V

    .line 70
    .line 71
    .line 72
    iget-object v1, p0, Lcom/android/billingclient/api/n$c$a;->b:Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {v0, v1}, Lcom/android/billingclient/api/n$c;->g(Lcom/android/billingclient/api/n$c;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    return-object v0
.end method

.method public b(Ljava/lang/String;)Lcom/android/billingclient/api/n$c$a;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/android/billingclient/api/n$c$a;->a:Ljava/lang/String;

    return-object p0
.end method

.method public c(Ljava/lang/String;)Lcom/android/billingclient/api/n$c$a;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lcom/android/billingclient/api/s1;
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/android/billingclient/api/n$c$a;->b:Ljava/lang/String;

    return-object p0
.end method

.method public d(I)Lcom/android/billingclient/api/n$c$a;
    .locals 0
    .annotation build Lf/O;
    .end annotation

    .line 1
    iput p1, p0, Lcom/android/billingclient/api/n$c$a;->d:I

    return-object p0
.end method

.method public final f(Ljava/lang/String;)Lcom/android/billingclient/api/n$c$a;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/android/billingclient/api/n$c$a;->a:Ljava/lang/String;

    return-object p0
.end method
