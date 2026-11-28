.class public final LQ5/j$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ5/j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:LQ5/g;

.field public final synthetic b:LU5/z;


# direct methods
.method public constructor <init>(LQ5/g;LU5/z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ5/j$a;->a:LQ5/g;

    .line 5
    .line 6
    iput-object p2, p0, LQ5/j$a;->b:LU5/z;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQ5/b;

    .line 2
    .line 3
    iget-object p2, p0, LQ5/j$a;->b:LU5/z;

    .line 4
    .line 5
    iget-object p0, p0, LQ5/j$a;->a:LQ5/g;

    .line 6
    .line 7
    invoke-interface {p0, p2, p1}, LQ5/g;->c(LU5/z;LQ5/b;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
