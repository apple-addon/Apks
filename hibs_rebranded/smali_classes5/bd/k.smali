.class public abstract Lbd/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public a:J
    .annotation build Lxc/e;
    .end annotation
.end field

.field public b:Lbd/l;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation build Lxc/e;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    sget-object v2, Lbd/o;->i:Lbd/l;

    invoke-direct {p0, v0, v1, v2}, Lbd/k;-><init>(JLbd/l;)V

    return-void
.end method

.method public constructor <init>(JLbd/l;)V
    .locals 0
    .param p3    # Lbd/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Lbd/k;->a:J

    .line 5
    iput-object p3, p0, Lbd/k;->b:Lbd/l;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    .line 1
    iget-object v0, p0, Lbd/k;->b:Lbd/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lbd/l;->t0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
