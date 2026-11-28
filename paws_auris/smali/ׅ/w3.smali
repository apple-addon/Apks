.class public final Lׅ/w3;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Ljava/lang/CharSequence;

.field public final B:Landroid/view/LayoutInflater;

.field public X:Ljava/lang/Object;

.field public x:Landroid/content/DialogInterface$OnClickListener;

.field public y:Z

.field public А:Landroid/graphics/drawable/Drawable;

.field public final В:Landroid/view/ContextThemeWrapper;

.field public Х:Lׅ/pt0;

.field public х:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/ContextThemeWrapper;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/w3;->В:Landroid/view/ContextThemeWrapper;

    .line 5
    .line 6
    const-string v0, "layout_inflater"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroid/view/LayoutInflater;

    .line 13
    .line 14
    iput-object p1, p0, Lׅ/w3;->B:Landroid/view/LayoutInflater;

    .line 15
    .line 16
    return-void
.end method
