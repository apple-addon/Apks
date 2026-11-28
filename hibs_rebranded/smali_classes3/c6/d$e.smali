.class public Lc6/d$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc6/d;->refreshToken(Ljava/lang/String;Lc6/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Lcom/google/gson/JsonObject;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Loa/c;

.field public final synthetic b:Lc6/a;

.field public final synthetic c:Lc6/d;


# direct methods
.method public constructor <init>(Lc6/d;Lc6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lc6/d$e;->c:Lc6/d;

    .line 2
    .line 3
    iput-object p2, p0, Lc6/d$e;->b:Lc6/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lcom/google/gson/JsonObject;)V
    .locals 3

    .line 1
    const-string v0, "access_token"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/gson/JsonElement;->getAsString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    iget-object v1, p0, Lc6/d$e;->c:Lc6/d;

    .line 19
    .line 20
    invoke-static {v1, v0}, Lc6/d;->d(Lc6/d;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    new-instance v0, Lc6/b;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-direct {v0, v2, p1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    :try_start_0
    const-string v0, "status"

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/google/gson/JsonElement;->getAsInt()I

    .line 40
    .line 41
    .line 42
    move-result v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    goto :goto_0

    .line 44
    :catch_0
    move-exception v0

    .line 45
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    new-instance v0, Lc6/b;

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-direct {v0, v2, p1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :goto_1
    iget-object p1, p0, Lc6/d$e;->b:Lc6/a;

    .line 58
    .line 59
    invoke-interface {p1, v0}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lc6/d$e;->a:Loa/c;

    .line 63
    .line 64
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lc6/d$e;->a:Loa/c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc6/d$e;->c:Lc6/d;

    .line 2
    .line 3
    iget-object v1, p0, Lc6/d$e;->b:Lc6/a;

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, Lc6/d;->e(Lc6/d;Ljava/lang/Throwable;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lc6/d$e;->a:Loa/c;

    .line 9
    .line 10
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/google/gson/JsonObject;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc6/d$e;->a(Lcom/google/gson/JsonObject;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc6/d$e;->a:Loa/c;

    .line 2
    .line 3
    return-void
.end method
