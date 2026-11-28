.class public final Lz0/e1$a;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz0/e1;->getCoroutineContext()Lei/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:LN0/h;

.field public final synthetic b:Lz0/e1;


# direct methods
.method public constructor <init>(LN0/h;Lz0/e1;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lz0/e1$a;->a:LN0/h;

    .line 4
    .line 5
    iput-object p2, p0, Lz0/e1$a;->b:Lz0/e1;

    .line 6
    .line 7
    invoke-direct {p0, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/e1$a;->a:LN0/h;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/e1$a;->b:Lz0/e1;

    .line 4
    .line 5
    invoke-virtual {v0, p0, p2}, LN0/h;->e(Ljava/lang/Object;Ljava/lang/Throwable;)Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 12
    .line 13
    iget-object p0, p0, Lz0/e1;->a:Lei/e;

    .line 14
    .line 15
    invoke-interface {p0, v0}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, LNj/D;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-interface {p0, p1, p2}, LNj/D;->handleException(Lei/e;Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    throw p2
.end method
