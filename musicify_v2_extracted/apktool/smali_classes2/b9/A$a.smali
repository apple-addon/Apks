.class public final Lb9/A$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb9/A;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field public final synthetic a:Lw0/W4;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lw0/W4;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb9/A$a;->a:Lw0/W4;

    .line 5
    .line 6
    iput-object p2, p0, Lb9/A$a;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;

    .line 2
    .line 3
    sget-object p1, Lw0/O4;->Short:Lw0/O4;

    .line 4
    .line 5
    iget-object v0, p0, Lb9/A$a;->a:Lw0/W4;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lw0/W4$b;

    .line 11
    .line 12
    iget-object p0, p0, Lb9/A$a;->b:Ljava/lang/String;

    .line 13
    .line 14
    invoke-direct {v1, p0, p1}, Lw0/W4$b;-><init>(Ljava/lang/String;Lw0/O4;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1, p2}, Lw0/W4;->a(Lw0/W4$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 22
    .line 23
    if-ne p0, p1, :cond_0

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
