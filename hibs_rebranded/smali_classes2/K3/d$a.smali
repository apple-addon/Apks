.class public final LK3/d$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK3/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LO3/l;

.field public final b:LO3/s;

.field public final c:Lv3/d$a;


# direct methods
.method public constructor <init>(LO3/l;LO3/s;Lv3/d$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/d$a;->a:LO3/l;

    .line 5
    .line 6
    iput-object p2, p0, LK3/d$a;->b:LO3/s;

    .line 7
    .line 8
    iput-object p3, p0, LK3/d$a;->c:Lv3/d$a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()LG3/y;
    .locals 1

    .line 1
    iget-object v0, p0, LK3/d$a;->b:LO3/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-virtual {v0}, LO3/s;->c()LG3/y;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public b()Z
    .locals 1

    .line 1
    iget-object v0, p0, LK3/d$a;->b:LO3/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {v0}, LO3/s;->c()LG3/y;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, LG3/y;->f()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method
