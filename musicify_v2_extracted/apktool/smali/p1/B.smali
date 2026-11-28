.class public final Lp1/B;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lp1/B;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lp1/B;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lp1/B;->a:Lp1/B;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p1}, LJ3/X;->b(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final b(Landroid/view/View;)V
    .locals 0

    .line 1
    sget-object p0, Lp1/A;->a:Lp1/A;

    .line 2
    .line 3
    sget-object p0, Lp1/A;->a:Lp1/A;

    .line 4
    .line 5
    sget-object p0, Lp1/A;->a:Lp1/A;

    .line 6
    .line 7
    invoke-static {p1, p0}, LJ3/W;->c(Landroid/view/View;Landroid/view/translation/ViewTranslationCallback;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
