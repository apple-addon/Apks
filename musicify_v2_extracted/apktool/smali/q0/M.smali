.class public final Lq0/M;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lq0/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq0/j<",
            "Lq0/N;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lq0/N;Loi/l;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq0/N;",
            "Loi/l<",
            "-",
            "Lq0/N;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v4, Lq0/L;->c:LI/R0;

    .line 5
    .line 6
    new-instance v0, Lq0/j;

    .line 7
    .line 8
    new-instance v2, LSb/N2;

    .line 9
    .line 10
    const/4 v1, 0x7

    .line 11
    invoke-direct {v2, p0, v1}, LSb/N2;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    new-instance v3, LCk/h0;

    .line 15
    .line 16
    const/16 v1, 0xd

    .line 17
    .line 18
    invoke-direct {v3, p0, v1}, LCk/h0;-><init>(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    move-object v1, p1

    .line 22
    move-object v5, p2

    .line 23
    invoke-direct/range {v0 .. v5}, Lq0/j;-><init>(Lq0/N;LSb/N2;LCk/h0;LI/R0;Loi/l;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lq0/M;->a:Lq0/j;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final a()LO1/c;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "The density on DrawerState ("

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p0, ") was not set. Did you use DrawerState with the Drawer composable?"

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0
.end method
