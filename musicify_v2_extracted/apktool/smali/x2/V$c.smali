.class public final Lx2/V$c;
.super Lx2/V$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx2/V;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lx2/V$b;-><init>()V

    return-void
.end method

.method public constructor <init>(Lx2/V;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lx2/V$b;-><init>(Lx2/V;)V

    return-void
.end method


# virtual methods
.method public h(ILn2/b;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lx2/V$n;->a(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p2}, Ln2/b;->c()Landroid/graphics/Insets;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iget-object p0, p0, Lx2/V$a;->b:Landroid/view/WindowInsets$Builder;

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Landroid/view/WindowInsets$Builder;->setInsets(ILandroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 12
    .line 13
    .line 14
    return-void
.end method
