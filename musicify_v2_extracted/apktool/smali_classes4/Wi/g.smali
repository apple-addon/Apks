.class public final LWi/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LWi/u$c;


# instance fields
.field public final synthetic a:LWi/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWi/f<",
            "Ljava/lang/Object;",
            "LWi/f$a<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LWi/f;Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWi/f<",
            "Ljava/lang/Object;",
            "LWi/f$a<",
            "Ljava/lang/Object;",
            ">;>;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWi/g;->a:LWi/f;

    .line 5
    .line 6
    iput-object p2, p0, LWi/g;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    return-void
.end method

.method public final b(Ldj/b;LJi/b;)LWi/u$a;
    .locals 1

    .line 1
    iget-object v0, p0, LWi/g;->b:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object p0, p0, LWi/g;->a:LWi/f;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, v0}, LWi/f;->q(Ldj/b;LJi/b;Ljava/util/List;)LWi/k;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
