.class public final Landroidx/activity/C$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/activity/C;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lzc/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/activity/C$a;-><init>()V

    return-void
.end method

.method public static synthetic c(Landroidx/activity/C$a;IILyc/l;ILjava/lang/Object;)Landroidx/activity/C;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    sget-object p3, Landroidx/activity/C$a$a;->a:Landroidx/activity/C$a$a;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/activity/C$a;->b(IILyc/l;)Landroidx/activity/C;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final a(II)Landroidx/activity/C;
    .locals 6
    .param p1    # I
        .annotation build Lf/l;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lf/l;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation build Lxc/i;
    .end annotation

    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    invoke-static/range {v0 .. v5}, Landroidx/activity/C$a;->c(Landroidx/activity/C$a;IILyc/l;ILjava/lang/Object;)Landroidx/activity/C;

    move-result-object p1

    return-object p1
.end method

.method public final b(IILyc/l;)Landroidx/activity/C;
    .locals 7
    .param p1    # I
        .annotation build Lf/l;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lf/l;
        .end annotation
    .end param
    .param p3    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lyc/l<",
            "-",
            "Landroid/content/res/Resources;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/activity/C;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation build Lxc/i;
    .end annotation

    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    const-string v0, "detectDarkMode"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroidx/activity/C;

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    move-object v1, v0

    .line 11
    move v2, p1

    .line 12
    move v3, p2

    .line 13
    move-object v5, p3

    .line 14
    invoke-direct/range {v1 .. v6}, Landroidx/activity/C;-><init>(IIILyc/l;Lzc/w;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final d(I)Landroidx/activity/C;
    .locals 7
    .param p1    # I
        .annotation build Lf/l;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    new-instance v6, Landroidx/activity/C;

    .line 2
    .line 3
    sget-object v4, Landroidx/activity/C$a$b;->a:Landroidx/activity/C$a$b;

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    move-object v0, v6

    .line 8
    move v1, p1

    .line 9
    move v2, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/activity/C;-><init>(IIILyc/l;Lzc/w;)V

    .line 11
    .line 12
    .line 13
    return-object v6
.end method

.method public final e(II)Landroidx/activity/C;
    .locals 7
    .param p1    # I
        .annotation build Lf/l;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lf/l;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    new-instance v6, Landroidx/activity/C;

    .line 2
    .line 3
    sget-object v4, Landroidx/activity/C$a$c;->a:Landroidx/activity/C$a$c;

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    move-object v0, v6

    .line 8
    move v1, p1

    .line 9
    move v2, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/activity/C;-><init>(IIILyc/l;Lzc/w;)V

    .line 11
    .line 12
    .line 13
    return-object v6
.end method
