.class public final LU5/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LU5/h;


# instance fields
.field public final a:Landroidx/room/w;

.field public final b:LU5/j$a;


# direct methods
.method public constructor <init>(Landroidx/room/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU5/j;->a:Landroidx/room/w;

    .line 5
    .line 6
    new-instance p1, LU5/j$a;

    .line 7
    .line 8
    invoke-direct {p1}, Landroidx/room/f;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LU5/j;->b:LU5/j$a;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LU5/g;)V
    .locals 2

    .line 1
    new-instance v0, LU5/i;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1, p1}, LU5/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LU5/j;->a:Landroidx/room/w;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-static {p0, p1, v1, v0}, Lue/a;->j(Landroidx/room/w;ZZLoi/l;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final b(Ljava/lang/String;)Ljava/lang/Long;
    .locals 2

    .line 1
    new-instance v0, LSb/e5;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p1, v1}, LSb/e5;-><init>(Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LU5/j;->a:Landroidx/room/w;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {p0, p1, v1, v0}, Lue/a;->j(Landroidx/room/w;ZZLoi/l;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Long;

    .line 16
    .line 17
    return-object p0
.end method
