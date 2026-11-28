.class public final Le7/c$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le7/c;->presentAuthDialog(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LQj/g<",
        "Lcom/apple/android/music/storeapi/model/Error;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQj/D;


# direct methods
.method public constructor <init>(LQj/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le7/c$b;->a:LQj/D;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Le7/c$b$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Le7/c$b$a;-><init>(LQj/h;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Le7/c$b;->a:LQj/D;

    .line 7
    .line 8
    invoke-virtual {p0, v0, p2}, LQj/D;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 13
    .line 14
    if-ne p0, p1, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method
