.class public final LCk/c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LCk/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LCk/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:LCk/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LCk/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LCk/c$a;->a:LCk/c$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Li1/E;LCk/f;LCk/g;LCk/h;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget p0, LO/S;->a:F

    .line 2
    .line 3
    new-instance v0, LO/O;

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v1, p2

    .line 7
    move-object v2, p3

    .line 8
    move-object v3, p4

    .line 9
    move-object v4, p5

    .line 10
    invoke-direct/range {v0 .. v5}, LO/O;-><init>(Loi/l;Loi/a;Loi/a;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1, v0, p6}, LO/i0;->b(Li1/E;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 18
    .line 19
    if-ne p0, p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    :goto_0
    if-ne p0, p1, :cond_1

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
