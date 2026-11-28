.class public final Ljf/e$b;
.super Landroid/util/Property;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ljf/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Ljf/e;",
        "Ljf/e$d;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Ljf/e$b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljf/e$b;

    .line 2
    .line 3
    const-class v1, Ljf/e$d;

    .line 4
    .line 5
    const-string v2, "circularReveal"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Ljf/e$b;->a:Ljf/e$b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljf/e;

    .line 2
    .line 3
    invoke-interface {p1}, Ljf/e;->getRevealInfo()Ljf/e$d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final set(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljf/e;

    .line 2
    .line 3
    check-cast p2, Ljf/e$d;

    .line 4
    .line 5
    invoke-interface {p1, p2}, Ljf/e;->setRevealInfo(Ljf/e$d;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
