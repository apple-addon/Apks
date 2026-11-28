.class public final LKc/m$b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfd/a$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKc/m$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfd/a$b<",
        "LKc/n<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LKc/m$b;


# direct methods
.method public constructor <init>(LKc/m$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKc/m$b$a;->a:LKc/m$b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 8

    .line 1
    new-instance v0, LKc/n;

    .line 2
    .line 3
    iget-object p0, p0, LKc/m$b$a;->a:LKc/m$b;

    .line 4
    .line 5
    iget-object v1, p0, LKc/m$b;->a:LNc/a;

    .line 6
    .line 7
    iget-object v5, p0, LKc/m$b;->e:LKc/m;

    .line 8
    .line 9
    iget-object v6, p0, LKc/m$b;->f:LKc/m;

    .line 10
    .line 11
    iget-object v2, p0, LKc/m$b;->b:LNc/a;

    .line 12
    .line 13
    iget-object v3, p0, LKc/m$b;->c:LNc/a;

    .line 14
    .line 15
    iget-object v4, p0, LKc/m$b;->d:LNc/a;

    .line 16
    .line 17
    iget-object v7, p0, LKc/m$b;->g:Lfd/a$c;

    .line 18
    .line 19
    invoke-direct/range {v0 .. v7}, LKc/n;-><init>(LNc/a;LNc/a;LNc/a;LNc/a;LKc/m;LKc/m;Lfd/a$c;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method
