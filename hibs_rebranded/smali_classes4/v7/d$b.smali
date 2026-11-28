.class public Lv7/d$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/d;->t(Lv7/m;ILv7/d$l;Ly7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lv7/g$g;

.field public final synthetic b:Lv7/d$l;

.field public final synthetic c:Lv7/m;

.field public final synthetic d:Ly7/a;

.field public final synthetic e:Lv7/d;


# direct methods
.method public constructor <init>(Lv7/d;Lv7/g$g;Lv7/d$l;Lv7/m;Ly7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/d$b;->e:Lv7/d;

    .line 2
    .line 3
    iput-object p2, p0, Lv7/d$b;->a:Lv7/g$g;

    .line 4
    .line 5
    iput-object p3, p0, Lv7/d$b;->b:Lv7/d$l;

    .line 6
    .line 7
    iput-object p4, p0, Lv7/d$b;->c:Lv7/m;

    .line 8
    .line 9
    iput-object p5, p0, Lv7/d$b;->d:Ly7/a;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lv7/d$b;->a:Lv7/g$g;

    .line 2
    .line 3
    iget-object v0, v0, Lv7/g$a;->d:Lu7/a;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Lu7/a;->cancel()Z

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lv7/d$b;->a:Lv7/g$g;

    .line 11
    .line 12
    iget-object v0, v0, Lv7/g$c;->f:Lr7/A;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {v0}, Lr7/I;->close()V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v1, p0, Lv7/d$b;->e:Lv7/d;

    .line 20
    .line 21
    iget-object v2, p0, Lv7/d$b;->b:Lv7/d$l;

    .line 22
    .line 23
    new-instance v3, Ljava/util/concurrent/TimeoutException;

    .line 24
    .line 25
    invoke-direct {v3}, Ljava/util/concurrent/TimeoutException;-><init>()V

    .line 26
    .line 27
    .line 28
    iget-object v5, p0, Lv7/d$b;->c:Lv7/m;

    .line 29
    .line 30
    iget-object v6, p0, Lv7/d$b;->d:Ly7/a;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    invoke-static/range {v1 .. v6}, Lv7/d;->g(Lv7/d;Lv7/d$l;Ljava/lang/Exception;Lv7/o;Lv7/m;Ly7/a;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
