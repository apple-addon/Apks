.class public final Lb0/F1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:LQ/k;


# direct methods
.method public constructor <init>(LQ/k;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lb0/F1;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p1, p0, Lb0/F1;->b:LQ/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 3

    .line 1
    iget-object v0, p0, Lb0/F1;->a:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, LQ/m$b;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    new-instance v2, LQ/m$a;

    .line 12
    .line 13
    invoke-direct {v2, v1}, LQ/m$a;-><init>(LQ/m$b;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lb0/F1;->b:LQ/k;

    .line 17
    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-interface {p0, v2}, LQ/k;->a(LQ/j;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    invoke-interface {v0, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method
