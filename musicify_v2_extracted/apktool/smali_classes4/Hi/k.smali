.class public final LHi/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Luj/Y;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ltj/l;

.field public final synthetic b:LEi/e0$a;

.field public final synthetic c:LHi/n;


# direct methods
.method public constructor <init>(LHi/n;Ltj/l;LEi/e0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LHi/k;->c:LHi/n;

    .line 5
    .line 6
    iput-object p2, p0, LHi/k;->a:Ltj/l;

    .line 7
    .line 8
    iput-object p3, p0, LHi/k;->b:LEi/e0$a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, LHi/n$a;

    .line 2
    .line 3
    iget-object v1, p0, LHi/k;->c:LHi/n;

    .line 4
    .line 5
    iget-object v2, p0, LHi/k;->a:Ltj/l;

    .line 6
    .line 7
    iget-object p0, p0, LHi/k;->b:LEi/e0$a;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p0}, LHi/n$a;-><init>(LHi/n;Ltj/l;LEi/e0$a;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
