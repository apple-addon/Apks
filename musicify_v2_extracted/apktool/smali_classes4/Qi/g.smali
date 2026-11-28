.class public final LQi/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:LQi/h;

.field public final b:LUi/t;


# direct methods
.method public constructor <init>(LQi/h;LUi/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQi/g;->a:LQi/h;

    .line 5
    .line 6
    iput-object p2, p0, LQi/g;->b:LUi/t;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LRi/z;

    .line 2
    .line 3
    iget-object v1, p0, LQi/g;->a:LQi/h;

    .line 4
    .line 5
    iget-object v1, v1, LQi/h;->a:LQi/i;

    .line 6
    .line 7
    iget-object p0, p0, LQi/g;->b:LUi/t;

    .line 8
    .line 9
    invoke-direct {v0, v1, p0}, LRi/z;-><init>(LQi/i;LUi/t;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
