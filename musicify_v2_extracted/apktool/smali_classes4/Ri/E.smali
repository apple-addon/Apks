.class public final LRi/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:LRi/L;

.field public final b:LUi/n;

.field public final c:Lkotlin/jvm/internal/F;


# direct methods
.method public constructor <init>(LRi/L;LUi/n;Lkotlin/jvm/internal/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRi/E;->a:LRi/L;

    .line 5
    .line 6
    iput-object p2, p0, LRi/E;->b:LUi/n;

    .line 7
    .line 8
    iput-object p3, p0, LRi/E;->c:Lkotlin/jvm/internal/F;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LRi/E;->a:LRi/L;

    .line 2
    .line 3
    iget-object v0, v0, LRi/L;->b:LQi/i;

    .line 4
    .line 5
    iget-object v0, v0, LQi/i;->a:LQi/c;

    .line 6
    .line 7
    iget-object p0, p0, LRi/E;->c:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, LEi/U;

    .line 12
    .line 13
    iget-object v0, v0, LQi/c;->h:LOi/i;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const-string v0, "descriptor"

    .line 19
    .line 20
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method
