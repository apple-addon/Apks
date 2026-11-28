.class public Lw7/o$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw7/o;->s(Lr7/I;Ls7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/G;

.field public final synthetic b:Ls7/a;

.field public final synthetic c:Lw7/o;


# direct methods
.method public constructor <init>(Lw7/o;Lr7/G;Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw7/o$b;->c:Lw7/o;

    .line 2
    .line 3
    iput-object p2, p0, Lw7/o$b;->a:Lr7/G;

    .line 4
    .line 5
    iput-object p3, p0, Lw7/o$b;->b:Ls7/a;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    iget-object p1, p0, Lw7/o$b;->c:Lw7/o;

    .line 4
    .line 5
    iget-object v0, p0, Lw7/o$b;->a:Lr7/G;

    .line 6
    .line 7
    invoke-virtual {v0}, Lr7/G;->K()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lv7/G;->t(Ljava/lang/String;)Lv7/G;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, v0}, Lw7/o;->a(Lw7/o;Lv7/G;)Lv7/G;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lw7/o$b;->b:Ls7/a;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-interface {p1, v0}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catch_0
    move-exception p1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    :try_start_1
    throw p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 28
    :goto_0
    iget-object v0, p0, Lw7/o$b;->b:Ls7/a;

    .line 29
    .line 30
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
