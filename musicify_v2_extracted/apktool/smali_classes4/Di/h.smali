.class public final LDi/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:LDi/k;

.field public final b:Ltj/c;


# direct methods
.method public constructor <init>(LDi/k;Ltj/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LDi/h;->a:LDi/k;

    .line 5
    .line 6
    iput-object p2, p0, LDi/h;->b:Ltj/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    new-instance v0, LDi/t;

    .line 2
    .line 3
    iget-object v1, p0, LDi/h;->a:LDi/k;

    .line 4
    .line 5
    invoke-virtual {v1}, LBi/m;->l()LHi/N;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "getBuiltInsModule(...)"

    .line 10
    .line 11
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v3, LDi/j;

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-direct {v3, v1, v4}, LDi/j;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, LDi/h;->b:Ltj/c;

    .line 21
    .line 22
    invoke-direct {v0, v2, p0, v3}, LDi/t;-><init>(LHi/N;Ltj/c;LDi/j;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method
