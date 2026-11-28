.class public final LRi/I;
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
    iput-object p1, p0, LRi/I;->a:LRi/L;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lnj/d;->q:Lnj/d;

    .line 2
    .line 3
    iget-object p0, p0, LRi/I;->a:LRi/L;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, LRi/L;->o(Lnj/d;)Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
