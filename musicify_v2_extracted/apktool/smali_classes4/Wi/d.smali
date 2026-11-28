.class public final LWi/d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LWi/d$a;,
        LWi/d$b;
    }
.end annotation


# instance fields
.field public final synthetic a:LWi/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWi/e<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "LWi/x;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic c:LWi/u;


# direct methods
.method public constructor <init>(LWi/e;Ljava/util/HashMap;LWi/u;Ljava/util/HashMap;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWi/d;->a:LWi/e;

    .line 5
    .line 6
    iput-object p2, p0, LWi/d;->b:Ljava/util/HashMap;

    .line 7
    .line 8
    iput-object p3, p0, LWi/d;->c:LWi/u;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ldj/f;Ljava/lang/String;)LWi/d$a;
    .locals 2

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LWi/d$a;

    .line 7
    .line 8
    invoke-virtual {p1}, Ldj/f;->e()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-string v1, "asString(...)"

    .line 13
    .line 14
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, LWi/x;

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {v1, p1}, LWi/x;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v0, p0, v1}, LWi/d$a;-><init>(LWi/d;LWi/x;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method
