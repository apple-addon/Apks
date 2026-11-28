.class public abstract LPc/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPc/s$c;


# annotations
.annotation build LPc/l;
.end annotation

.annotation build Lac/h0;
    version = "1.3"
.end annotation

.annotation runtime Lac/k;
    message = "Using AbstractDoubleTimeSource is no longer recommended, use AbstractLongTimeSource instead."
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LPc/a$a;
    }
.end annotation


# instance fields
.field public final b:LPc/h;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LPc/h;)V
    .locals 1
    .param p1    # LPc/h;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "unit"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LPc/a;->b:LPc/h;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()LPc/d;
    .locals 8
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 2
    new-instance v7, LPc/a$a;

    invoke-virtual {p0}, LPc/a;->c()D

    move-result-wide v1

    sget-object v0, LPc/e;->b:LPc/e$a;

    invoke-virtual {v0}, LPc/e$a;->W()J

    move-result-wide v4

    const/4 v6, 0x0

    move-object v0, v7

    move-object v3, p0

    invoke-direct/range {v0 .. v6}, LPc/a$a;-><init>(DLPc/a;JLzc/w;)V

    return-object v7
.end method

.method public bridge synthetic a()LPc/r;
    .locals 1

    .line 1
    invoke-virtual {p0}, LPc/a;->a()LPc/d;

    move-result-object v0

    return-object v0
.end method

.method public final b()LPc/h;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LPc/a;->b:LPc/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract c()D
.end method
