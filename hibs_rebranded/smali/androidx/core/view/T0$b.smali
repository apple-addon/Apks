.class public abstract Landroidx/core/view/T0$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/T0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/T0$b$a;
    }
.end annotation


# static fields
.field public static final DISPATCH_MODE_CONTINUE_ON_SUBTREE:I = 0x1

.field public static final DISPATCH_MODE_STOP:I


# instance fields
.field mDispachedInsets:Landroid/view/WindowInsets;

.field private final mDispatchMode:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Landroidx/core/view/T0$b;->mDispatchMode:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getDispatchMode()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/core/view/T0$b;->mDispatchMode:I

    .line 2
    .line 3
    return v0
.end method

.method public onEnd(Landroidx/core/view/T0;)V
    .locals 0
    .param p1    # Landroidx/core/view/T0;
        .annotation build Lf/O;
        .end annotation
    .end param

    return-void
.end method

.method public onPrepare(Landroidx/core/view/T0;)V
    .locals 0
    .param p1    # Landroidx/core/view/T0;
        .annotation build Lf/O;
        .end annotation
    .end param

    return-void
.end method

.method public abstract onProgress(Landroidx/core/view/t1;Ljava/util/List;)Landroidx/core/view/t1;
    .param p1    # Landroidx/core/view/t1;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/view/t1;",
            "Ljava/util/List<",
            "Landroidx/core/view/T0;",
            ">;)",
            "Landroidx/core/view/t1;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation
.end method

.method public onStart(Landroidx/core/view/T0;Landroidx/core/view/T0$a;)Landroidx/core/view/T0$a;
    .locals 0
    .param p1    # Landroidx/core/view/T0;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroidx/core/view/T0$a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    return-object p2
.end method
