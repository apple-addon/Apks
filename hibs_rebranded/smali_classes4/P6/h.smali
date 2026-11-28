.class public LP6/h;
.super Landroid/app/Dialog;
.source "SourceFile"


# static fields
.field public static a:I = 0xa0

.field public static b:I = 0x78


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;IILandroid/view/View;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p5}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 3
    invoke-virtual {p0, p4}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 4
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object p2

    const/16 p3, 0x11

    .line 6
    iput p3, p2, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 7
    invoke-virtual {p1, p2}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/view/View;I)V
    .locals 7

    .line 1
    sget v0, LP6/h;->a:I

    invoke-static {p1, v0}, LP6/L;->b(Landroid/content/Context;I)I

    move-result v3

    sget v0, LP6/h;->b:I

    invoke-static {p1, v0}, LP6/L;->b(Landroid/content/Context;I)I

    move-result v4

    move-object v1, p0

    move-object v2, p1

    move-object v5, p2

    move v6, p3

    invoke-direct/range {v1 .. v6}, LP6/h;-><init>(Landroid/content/Context;IILandroid/view/View;I)V

    return-void
.end method
