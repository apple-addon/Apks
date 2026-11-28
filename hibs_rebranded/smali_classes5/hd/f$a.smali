.class public Lhd/f$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhd/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Lhd/c;Ljava/util/Collection;Ljava/lang/Object;)Lhd/f;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lhd/c;",
            "Ljava/util/Collection<",
            "Lqd/e;",
            ">;",
            "Ljava/lang/Object;",
            ")",
            "Lhd/f;"
        }
    .end annotation

    .line 1
    new-instance v0, Lhd/f;

    .line 2
    .line 3
    sget-object v1, Lhd/f$b;->a:Lhd/f$b;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2, p3, v1}, Lhd/f;-><init>(Lhd/c;Ljava/util/Collection;Ljava/lang/Object;Lhd/f$b;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
