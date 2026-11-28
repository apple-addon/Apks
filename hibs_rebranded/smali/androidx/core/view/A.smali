.class public final Landroidx/core/view/A;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/A$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/view/DragAndDropPermissions;


# direct methods
.method public constructor <init>(Landroid/view/DragAndDropPermissions;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/core/view/A;->a:Landroid/view/DragAndDropPermissions;

    .line 5
    .line 6
    return-void
.end method

.method public static b(Landroid/app/Activity;Landroid/view/DragEvent;)Landroidx/core/view/A;
    .locals 2
    .param p0    # Landroid/app/Activity;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p1    # Landroid/view/DragEvent;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p0, p1}, Landroidx/core/view/A$a;->b(Landroid/app/Activity;Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    new-instance p1, Landroidx/core/view/A;

    .line 14
    .line 15
    invoke-direct {p1, p0}, Landroidx/core/view/A;-><init>(Landroid/view/DragAndDropPermissions;)V

    .line 16
    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Landroidx/core/view/A;->a:Landroid/view/DragAndDropPermissions;

    .line 8
    .line 9
    invoke-static {v0}, Landroidx/core/view/A$a;->a(Landroid/view/DragAndDropPermissions;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
