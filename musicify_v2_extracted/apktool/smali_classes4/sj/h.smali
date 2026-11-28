.class public final Lsj/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lsj/j$a;


# direct methods
.method public constructor <init>(Lsj/j$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsj/h;->a:Lsj/j$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lnj/d;->m:Lnj/d;

    .line 2
    .line 3
    sget-object v1, Lnj/l;->a:Lnj/l$a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v1, Lnj/k;->a:Lnj/k;

    .line 9
    .line 10
    sget-object v2, LMi/c;->WHEN_GET_ALL_DESCRIPTORS:LMi/c;

    .line 11
    .line 12
    iget-object p0, p0, Lsj/h;->a:Lsj/j$a;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1, v2}, Lsj/q;->i(Lnj/d;Loi/l;LMi/c;)Ljava/util/Collection;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
