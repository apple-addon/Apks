.class public final Landroidx/activity/C;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/activity/C$a;
    }
.end annotation


# static fields
.field public static final e:Landroidx/activity/C$a;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:Lyc/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/l<",
            "Landroid/content/res/Resources;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroidx/activity/C$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroidx/activity/C$a;-><init>(Lzc/w;)V

    sput-object v0, Landroidx/activity/C;->e:Landroidx/activity/C$a;

    return-void
.end method

.method public constructor <init>(IIILyc/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III",
            "Lyc/l<",
            "-",
            "Landroid/content/res/Resources;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/activity/C;->a:I

    .line 4
    iput p2, p0, Landroidx/activity/C;->b:I

    .line 5
    iput p3, p0, Landroidx/activity/C;->c:I

    .line 6
    iput-object p4, p0, Landroidx/activity/C;->d:Lyc/l;

    return-void
.end method

.method public synthetic constructor <init>(IIILyc/l;Lzc/w;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/activity/C;-><init>(IIILyc/l;)V

    return-void
.end method

.method public static final a(II)Landroidx/activity/C;
    .locals 1
    .param p0    # I
        .annotation build Lf/l;
        .end annotation
    .end param
    .param p1    # I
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
    sget-object v0, Landroidx/activity/C;->e:Landroidx/activity/C$a;

    invoke-virtual {v0, p0, p1}, Landroidx/activity/C$a;->a(II)Landroidx/activity/C;

    move-result-object p0

    return-object p0
.end method

.method public static final b(IILyc/l;)Landroidx/activity/C;
    .locals 1
    .param p0    # I
        .annotation build Lf/l;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lf/l;
        .end annotation
    .end param
    .param p2    # Lyc/l;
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
    sget-object v0, Landroidx/activity/C;->e:Landroidx/activity/C$a;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2}, Landroidx/activity/C$a;->b(IILyc/l;)Landroidx/activity/C;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final c(I)Landroidx/activity/C;
    .locals 1
    .param p0    # I
        .annotation build Lf/l;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    sget-object v0, Landroidx/activity/C;->e:Landroidx/activity/C$a;

    invoke-virtual {v0, p0}, Landroidx/activity/C$a;->d(I)Landroidx/activity/C;

    move-result-object p0

    return-object p0
.end method

.method public static final i(II)Landroidx/activity/C;
    .locals 1
    .param p0    # I
        .annotation build Lf/l;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lf/l;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    sget-object v0, Landroidx/activity/C;->e:Landroidx/activity/C$a;

    invoke-virtual {v0, p0, p1}, Landroidx/activity/C$a;->e(II)Landroidx/activity/C;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final d()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/activity/C;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public final e()Lyc/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lyc/l<",
            "Landroid/content/res/Resources;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/C;->d:Lyc/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/activity/C;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public final g(Z)I
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget p1, p0, Landroidx/activity/C;->b:I

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget p1, p0, Landroidx/activity/C;->a:I

    .line 7
    .line 8
    :goto_0
    return p1
.end method

.method public final h(Z)I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/activity/C;->c:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    if-eqz p1, :cond_1

    .line 8
    .line 9
    iget p1, p0, Landroidx/activity/C;->b:I

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    iget p1, p0, Landroidx/activity/C;->a:I

    .line 13
    .line 14
    :goto_0
    return p1
.end method
