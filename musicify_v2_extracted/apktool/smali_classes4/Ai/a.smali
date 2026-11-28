.class public final LAi/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LWi/u$c;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/B;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAi/a;->a:Lkotlin/jvm/internal/B;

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

.method public final b(Ldj/b;LJi/b;)LWi/u$a;
    .locals 0

    .line 1
    sget-object p2, LNi/A;->b:Ldj/b;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Ldj/b;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, LAi/a;->a:Lkotlin/jvm/internal/B;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 13
    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method
