.class public final LRi/D;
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
    iput-object p1, p0, LRi/D;->a:LRi/L;

    .line 5
    .line 6
    iput-object p2, p0, LRi/D;->b:LUi/n;

    .line 7
    .line 8
    iput-object p3, p0, LRi/D;->c:Lkotlin/jvm/internal/F;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LRi/D;->a:LRi/L;

    .line 2
    .line 3
    iget-object v1, v0, LRi/L;->b:LQi/i;

    .line 4
    .line 5
    iget-object v1, v1, LQi/i;->a:LQi/c;

    .line 6
    .line 7
    iget-object v1, v1, LQi/c;->a:Ltj/c;

    .line 8
    .line 9
    new-instance v2, LRi/E;

    .line 10
    .line 11
    iget-object v3, p0, LRi/D;->b:LUi/n;

    .line 12
    .line 13
    iget-object p0, p0, LRi/D;->c:Lkotlin/jvm/internal/F;

    .line 14
    .line 15
    invoke-direct {v2, v0, v3, p0}, LRi/E;-><init>(LRi/L;LUi/n;Lkotlin/jvm/internal/F;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    new-instance p0, Ltj/c$f;

    .line 22
    .line 23
    invoke-direct {p0, v1, v2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 24
    .line 25
    .line 26
    return-object p0
.end method
