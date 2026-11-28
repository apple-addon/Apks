.class public final LRi/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:LRi/L;


# direct methods
.method public constructor <init>(LRi/L;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRi/H;->a:LRi/L;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lnj/d;->p:Lnj/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object p0, p0, LRi/H;->a:LRi/L;

    .line 5
    .line 6
    invoke-virtual {p0, v0, v1}, LRi/L;->i(Lnj/d;Lnj/k;)Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
