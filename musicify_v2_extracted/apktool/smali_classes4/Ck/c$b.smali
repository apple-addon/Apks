.class public final LCk/c$b;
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
    name = "b"
.end annotation


# static fields
.field public static final a:LCk/c$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LCk/c$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LCk/c$b;->a:LCk/c$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Li1/E;LCk/f;LCk/g;LCk/h;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static/range {p1 .. p6}, LO/S;->e(Li1/E;Loi/l;Loi/a;Loi/a;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 6
    .line 7
    if-ne p0, p1, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
