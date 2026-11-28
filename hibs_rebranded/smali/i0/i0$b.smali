.class public Li0/i0$b;
.super Li0/i0$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li0/i0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation build Lf/X;
    value = 0x1a
.end annotation


# direct methods
.method public constructor <init>(Li0/i0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Li0/i0$a;-><init>(Li0/i0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addExtraDataToAccessibilityNodeInfo(ILandroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object v0, p0, Li0/i0$a;->a:Li0/i0;

    .line 2
    .line 3
    invoke-static {p2}, Li0/d0;->r2(Landroid/view/accessibility/AccessibilityNodeInfo;)Li0/d0;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {v0, p1, p2, p3, p4}, Li0/i0;->a(ILi0/d0;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
