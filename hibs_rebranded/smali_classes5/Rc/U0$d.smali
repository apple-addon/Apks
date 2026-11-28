.class public final LRc/U0$d;
.super LRc/T0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRc/U0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation


# instance fields
.field public final e:Lcd/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcd/m<",
            "*>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final synthetic f:LRc/U0;


# direct methods
.method public constructor <init>(LRc/U0;Lcd/m;)V
    .locals 0
    .param p1    # LRc/U0;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcd/m<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LRc/U0$d;->f:LRc/U0;

    .line 2
    .line 3
    invoke-direct {p0}, LRc/T0;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LRc/U0$d;->e:Lcd/m;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public W(Ljava/lang/Throwable;)V
    .locals 2
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, LRc/U0$d;->f:LRc/U0;

    .line 2
    .line 3
    invoke-virtual {p1}, LRc/U0;->D0()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    instance-of v0, p1, LRc/D;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p1}, LRc/V0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    iget-object v0, p0, LRc/U0$d;->e:Lcd/m;

    .line 17
    .line 18
    iget-object v1, p0, LRc/U0$d;->f:LRc/U0;

    .line 19
    .line 20
    invoke-interface {v0, v1, p1}, Lcd/m;->n(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LRc/U0$d;->W(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 7
    .line 8
    return-object p1
.end method
