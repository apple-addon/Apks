.class public final Lcom/apple/android/music/library3/LibraryComposeContentFragment$c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/LibraryComposeContentFragment$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:LV/Z;


# direct methods
.method public constructor <init>(LV/Z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$c$a;->a:LV/Z;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    sget-object p1, LV/Z;->w:LL0/u;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$c$a;->a:LV/Z;

    .line 6
    .line 7
    new-instance p1, LV/U;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {p1, p0, v0}, LV/U;-><init>(LV/Z;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    sget-object v0, LK/O0;->Default:LK/O0;

    .line 14
    .line 15
    invoke-virtual {p0, v0, p1, p2}, LV/Z;->a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 20
    .line 21
    if-ne p0, p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    :goto_0
    if-ne p0, p1, :cond_1

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method
