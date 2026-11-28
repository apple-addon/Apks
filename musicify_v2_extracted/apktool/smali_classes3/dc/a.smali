.class public final Ldc/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LUj/d;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    const-string v1, "dispatcher"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Ldc/a;->a:LUj/d;

    .line 16
    .line 17
    return-void
.end method
