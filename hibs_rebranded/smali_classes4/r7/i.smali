.class public final synthetic Lr7/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lr7/m$l;

.field public final synthetic d:Lr7/y;

.field public final synthetic e:Ljava/net/InetAddress;

.field public final synthetic f:I

.field public final synthetic g:Ls7/e;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Ljava/lang/String;Lr7/m$l;Lr7/y;Ljava/net/InetAddress;ILs7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr7/i;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lr7/i;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lr7/i;->c:Lr7/m$l;

    .line 9
    .line 10
    iput-object p4, p0, Lr7/i;->d:Lr7/y;

    .line 11
    .line 12
    iput-object p5, p0, Lr7/i;->e:Ljava/net/InetAddress;

    .line 13
    .line 14
    iput p6, p0, Lr7/i;->f:I

    .line 15
    .line 16
    iput-object p7, p0, Lr7/i;->g:Ls7/e;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lr7/i;->a:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/i;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lr7/i;->c:Lr7/m$l;

    .line 6
    .line 7
    iget-object v3, p0, Lr7/i;->d:Lr7/y;

    .line 8
    .line 9
    iget-object v4, p0, Lr7/i;->e:Ljava/net/InetAddress;

    .line 10
    .line 11
    iget v5, p0, Lr7/i;->f:I

    .line 12
    .line 13
    iget-object v6, p0, Lr7/i;->g:Ls7/e;

    .line 14
    .line 15
    invoke-static/range {v0 .. v6}, Lr7/m;->e(Landroid/content/Context;Ljava/lang/String;Lr7/m$l;Lr7/y;Ljava/net/InetAddress;ILs7/e;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
