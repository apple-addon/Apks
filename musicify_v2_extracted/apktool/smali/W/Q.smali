.class public final synthetic LW/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LW/f0;

.field public final synthetic b:LW/H;

.field public final synthetic c:Lm1/M0;

.field public final synthetic d:LW/G0;


# direct methods
.method public synthetic constructor <init>(LW/f0;LW/H;Lm1/M0;LW/G0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/Q;->a:LW/f0;

    .line 5
    .line 6
    iput-object p2, p0, LW/Q;->b:LW/H;

    .line 7
    .line 8
    iput-object p3, p0, LW/Q;->c:Lm1/M0;

    .line 9
    .line 10
    iput-object p4, p0, LW/Q;->d:LW/G0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    new-instance p1, LW/D0;

    .line 4
    .line 5
    iget-object v0, p0, LW/Q;->c:Lm1/M0;

    .line 6
    .line 7
    iget-object v1, p0, LW/Q;->d:LW/G0;

    .line 8
    .line 9
    iget-object v2, p0, LW/Q;->b:LW/H;

    .line 10
    .line 11
    invoke-direct {p1, v2, v0, v1}, LW/D0;-><init>(LW/H;Lm1/M0;LW/G0;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, LW/Q;->a:LW/f0;

    .line 15
    .line 16
    iput-object p1, p0, LW/f0;->d:LW/D0;

    .line 17
    .line 18
    new-instance p1, LW/T;

    .line 19
    .line 20
    invoke-direct {p1, p0}, LW/T;-><init>(LW/f0;)V

    .line 21
    .line 22
    .line 23
    return-object p1
.end method
