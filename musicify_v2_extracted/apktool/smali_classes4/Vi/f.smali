.class public final LVi/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LFi/g;


# instance fields
.field public final a:Ldj/c;


# direct methods
.method public constructor <init>(Ldj/c;)V
    .locals 1

    .line 1
    const-string v0, "fqNameToMatch"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LVi/f;->a:Ldj/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final c0(Ldj/c;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, LFi/g$b;->b(LFi/g;Ldj/c;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final isEmpty()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "LFi/b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/w;->a:Lbi/w;

    .line 2
    .line 3
    return-object p0
.end method

.method public final x(Ldj/c;)LFi/b;
    .locals 1

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LVi/f;->a:Ldj/c;

    .line 7
    .line 8
    invoke-virtual {p1, p0}, Ldj/c;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    sget-object p0, LVi/e;->a:LVi/e;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method
