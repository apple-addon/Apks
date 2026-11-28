.class public final Le7/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amsfacade/ICloudConfig;


# instance fields
.field public final synthetic a:Le7/a;


# direct methods
.method public constructor <init>(Le7/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le7/b;->a:Le7/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getICloudBagUrl(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object p0, Lvb/c;->a:Lvb/c;

    .line 2
    .line 3
    const-string v0, "loginOrCreateAccount"

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1}, Lvb/c;->b(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final getIdmsEnvironment()Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;
    .locals 0

    .line 1
    iget-object p0, p0, Le7/b;->a:Le7/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->Production:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 7
    .line 8
    return-object p0
.end method
