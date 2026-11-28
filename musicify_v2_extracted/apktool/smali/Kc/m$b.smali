.class public final LKc/m$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKc/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:LNc/a;

.field public final b:LNc/a;

.field public final c:LNc/a;

.field public final d:LNc/a;

.field public final e:LKc/m;

.field public final f:LKc/m;

.field public final g:Lfd/a$c;


# direct methods
.method public constructor <init>(LNc/a;LNc/a;LNc/a;LNc/a;LKc/m;LKc/m;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LKc/m$b$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LKc/m$b$a;-><init>(LKc/m$b;)V

    .line 7
    .line 8
    .line 9
    const/16 v1, 0x96

    .line 10
    .line 11
    invoke-static {v1, v0}, Lfd/a;->a(ILfd/a$b;)Lfd/a$c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LKc/m$b;->g:Lfd/a$c;

    .line 16
    .line 17
    iput-object p1, p0, LKc/m$b;->a:LNc/a;

    .line 18
    .line 19
    iput-object p2, p0, LKc/m$b;->b:LNc/a;

    .line 20
    .line 21
    iput-object p3, p0, LKc/m$b;->c:LNc/a;

    .line 22
    .line 23
    iput-object p4, p0, LKc/m$b;->d:LNc/a;

    .line 24
    .line 25
    iput-object p5, p0, LKc/m$b;->e:LKc/m;

    .line 26
    .line 27
    iput-object p6, p0, LKc/m$b;->f:LKc/m;

    .line 28
    .line 29
    return-void
.end method
