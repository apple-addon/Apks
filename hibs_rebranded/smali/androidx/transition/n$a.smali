.class public Landroidx/transition/n$a;
.super Landroidx/transition/F$f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/transition/n;->r(Ljava/lang/Object;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/graphics/Rect;

.field public final synthetic b:Landroidx/transition/n;


# direct methods
.method public constructor <init>(Landroidx/transition/n;Landroid/graphics/Rect;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/transition/n$a;->b:Landroidx/transition/n;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/transition/n$a;->a:Landroid/graphics/Rect;

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/transition/F$f;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroidx/transition/F;)Landroid/graphics/Rect;
    .locals 0
    .param p1    # Landroidx/transition/F;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Landroidx/transition/n$a;->a:Landroid/graphics/Rect;

    .line 2
    .line 3
    return-object p1
.end method
