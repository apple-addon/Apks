.class public final LV0/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/c1;


# instance fields
.field public final a:LV0/I;

.field public final b:LY0/e;


# direct methods
.method public constructor <init>(LV0/I;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV0/J;->a:LV0/I;

    .line 5
    .line 6
    invoke-interface {p1}, LV0/I;->c()LY0/e;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LV0/J;->b:LY0/e;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 0

    .line 1
    return-void
.end method

.method public final e()V
    .locals 1

    .line 1
    iget-object v0, p0, LV0/J;->a:LV0/I;

    .line 2
    .line 3
    iget-object p0, p0, LV0/J;->b:LY0/e;

    .line 4
    .line 5
    invoke-interface {v0, p0}, LV0/I;->a(LY0/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final f()V
    .locals 1

    .line 1
    iget-object v0, p0, LV0/J;->a:LV0/I;

    .line 2
    .line 3
    iget-object p0, p0, LV0/J;->b:LY0/e;

    .line 4
    .line 5
    invoke-interface {v0, p0}, LV0/I;->a(LY0/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
