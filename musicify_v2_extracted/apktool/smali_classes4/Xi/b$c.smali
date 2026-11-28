.class public final LXi/b$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LWi/u$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LXi/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:LXi/b;


# direct methods
.method public constructor <init>(LXi/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LXi/b$c;->a:LXi/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    return-void
.end method

.method public final b(Ldj/f;Lij/f;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(Ldj/f;Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final d(Ldj/f;Ldj/b;Ldj/f;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(Ldj/b;Ldj/f;)LWi/u$a;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final f(Ldj/f;)LWi/u$b;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ldj/f;->e()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "b"

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    new-instance p1, LXi/e;

    .line 14
    .line 15
    invoke-direct {p1, p0}, LXi/e;-><init>(LXi/b$c;)V

    .line 16
    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method
