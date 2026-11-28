.class public final LU5/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LU5/w;


# instance fields
.field public final a:Landroidx/room/w;

.field public final b:LU5/y$a;


# direct methods
.method public constructor <init>(Landroidx/room/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU5/y;->a:Landroidx/room/w;

    .line 5
    .line 6
    new-instance p1, LU5/y$a;

    .line 7
    .line 8
    invoke-direct {p1}, Landroidx/room/f;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LU5/y;->b:LU5/y$a;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "workSpecId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LK/w0;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p1, v1}, LK/w0;-><init>(Ljava/lang/String;I)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, LU5/y;->a:Landroidx/room/w;

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-static {p0, p1, v1, v0}, Lue/a;->j(Landroidx/room/w;ZZLoi/l;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final b()V
    .locals 3

    .line 1
    new-instance v0, LSa/D;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LSa/D;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LU5/y;->a:Landroidx/room/w;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-static {p0, v1, v2, v0}, Lue/a;->j(Landroidx/room/w;ZZLoi/l;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final c(LU5/v;)V
    .locals 2

    .line 1
    new-instance v0, LU5/x;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1, p1}, LU5/x;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LU5/y;->a:Landroidx/room/w;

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
