.class public final Lb0/v0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb0/v0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lb0/U0;

.field public final synthetic b:LE1/N;

.field public final synthetic c:Lp0/p0;

.field public final synthetic d:LE1/q;


# direct methods
.method public constructor <init>(Lb0/U0;LE1/N;Lp0/p0;LE1/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/v0$a;->a:Lb0/U0;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/v0$a;->b:LE1/N;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/v0$a;->c:Lp0/p0;

    .line 9
    .line 10
    iput-object p4, p0, Lb0/v0$a;->d:LE1/q;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object p2, p0, Lb0/v0$a;->a:Lb0/U0;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, Lb0/U0;->b()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lb0/v0$a;->c:Lp0/p0;

    .line 18
    .line 19
    invoke-virtual {p1}, Lp0/p0;->n()LE1/L;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object p1, p1, Lp0/p0;->b:LE1/B;

    .line 24
    .line 25
    iget-object v1, p0, Lb0/v0$a;->b:LE1/N;

    .line 26
    .line 27
    iget-object p0, p0, Lb0/v0$a;->d:LE1/q;

    .line 28
    .line 29
    invoke-static {v1, p2, v0, p0, p1}, Lb0/B0;->g(LE1/N;Lb0/U0;LE1/L;LE1/q;LE1/B;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-static {p2}, Lb0/B0;->e(Lb0/U0;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
