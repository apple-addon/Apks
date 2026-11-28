.class public final Lga/p;
.super Lga/h;
.source "MusicApp"


# static fields
.field public static final w:Ljava/lang/String;


# instance fields
.field public final u:Landroid/content/Context;

.field public final v:Lq8/Dd;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lga/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lga/p;->w:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lq8/Dd;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p2}, Lga/h;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lga/p;->u:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p2, p0, Lga/p;->v:Lq8/Dd;

    .line 12
    .line 13
    return-void
.end method
