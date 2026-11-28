.class public final LHi/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Luj/H;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ldj/f;

.field public final synthetic b:LHi/n;


# direct methods
.method public constructor <init>(LHi/n;Ldj/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LHi/m;->b:LHi/n;

    .line 5
    .line 6
    iput-object p2, p0, LHi/m;->a:Ldj/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Luj/W;->b:Luj/W$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v0, Luj/W;->c:Luj/W;

    .line 7
    .line 8
    iget-object v1, p0, LHi/m;->b:LHi/n;

    .line 9
    .line 10
    invoke-virtual {v1}, LHi/n;->i()Luj/Y;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 15
    .line 16
    new-instance v3, Lnj/j;

    .line 17
    .line 18
    new-instance v4, LHi/l;

    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    invoke-direct {v4, p0, v5}, LHi/l;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Ltj/c;->e:Ltj/c$a;

    .line 25
    .line 26
    invoke-direct {v3, p0, v4}, Lnj/j;-><init>(Ltj/l;Loi/a;)V

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x0

    .line 30
    invoke-static {v2, v3, v0, v1, p0}, Luj/C;->d(Ljava/util/List;Lnj/l;Luj/W;Luj/Y;Z)Luj/H;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method
