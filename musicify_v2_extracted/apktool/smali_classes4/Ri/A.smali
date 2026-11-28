.class public final LRi/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:LQi/i;

.field public final b:LRi/C;


# direct methods
.method public constructor <init>(LQi/i;LRi/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRi/A;->a:LQi/i;

    .line 5
    .line 6
    iput-object p2, p0, LRi/A;->b:LRi/C;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LRi/A;->a:LQi/i;

    .line 2
    .line 3
    iget-object v0, v0, LQi/i;->a:LQi/c;

    .line 4
    .line 5
    iget-object p0, p0, LRi/A;->b:LRi/C;

    .line 6
    .line 7
    iget-object p0, p0, LRi/C;->o:LRi/z;

    .line 8
    .line 9
    iget-object p0, p0, LHi/P;->e:Ldj/c;

    .line 10
    .line 11
    iget-object v0, v0, LQi/c;->b:LJi/d;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    const-string v0, "packageFqName"

    .line 17
    .line 18
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method
