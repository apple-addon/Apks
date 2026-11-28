.class public abstract Landroidx/appcompat/app/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/appcompat/app/a$b;,
        Landroidx/appcompat/app/a$g;,
        Landroidx/appcompat/app/a$f;,
        Landroidx/appcompat/app/a$d;,
        Landroidx/appcompat/app/a$e;,
        Landroidx/appcompat/app/a$a;,
        Landroidx/appcompat/app/a$c;
    }
.end annotation


# static fields
.field public static final a:I = 0x0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final b:I = 0x1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final c:I = 0x2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final d:I = 0x1

.field public static final e:I = 0x2

.field public static final f:I = 0x4

.field public static final g:I = 0x8

.field public static final h:I = 0x10


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract A()Ljava/lang/CharSequence;
    .annotation build Lf/Q;
    .end annotation
.end method

.method public abstract A0()V
.end method

.method public abstract B()V
.end method

.method public B0(Ll/b$a;)Ll/b;
    .locals 0
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public C()Z
    .locals 1
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public D()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public abstract E()Z
.end method

.method public F()Z
    .locals 1
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public abstract G()Landroidx/appcompat/app/a$f;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public H(Landroid/content/res/Configuration;)V
    .locals 0
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public I()V
    .locals 0

    .line 1
    return-void
.end method

.method public J(ILandroid/view/KeyEvent;)Z
    .locals 0
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public K(Landroid/view/KeyEvent;)Z
    .locals 0
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public L()Z
    .locals 1
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public abstract M()V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract N(Landroidx/appcompat/app/a$f;)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract O(I)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public P()Z
    .locals 1
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public abstract Q(Landroidx/appcompat/app/a$f;)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract R(Landroid/graphics/drawable/Drawable;)V
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lf/Q;
        .end annotation
    .end param
.end method

.method public abstract S(I)V
.end method

.method public abstract T(Landroid/view/View;)V
.end method

.method public abstract U(Landroid/view/View;Landroidx/appcompat/app/a$b;)V
.end method

.method public V(Z)V
    .locals 0
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public abstract W(Z)V
.end method

.method public abstract X(I)V
.end method

.method public abstract Y(II)V
.end method

.method public abstract Z(Z)V
.end method

.method public abstract a0(Z)V
.end method

.method public abstract addOnMenuVisibilityListener(Landroidx/appcompat/app/a$d;)V
.end method

.method public abstract b0(Z)V
.end method

.method public abstract c0(Z)V
.end method

.method public d0(F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float p1, p1, v0

    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 8
    .line 9
    const-string v0, "Setting a non-zero elevation is not supported in this action bar configuration."

    .line 10
    .line 11
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    throw p1
.end method

.method public e0(I)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 5
    .line 6
    const-string v0, "Setting an explicit action bar hide offset is not supported in this action bar configuration."

    .line 7
    .line 8
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    throw p1
.end method

.method public f0(Z)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 5
    .line 6
    const-string v0, "Hide on content scroll is not supported in this action bar configuration."

    .line 7
    .line 8
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    throw p1
.end method

.method public abstract g(Landroidx/appcompat/app/a$f;)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public g0(I)V
    .locals 0
    .param p1    # I
        .annotation build Lf/g0;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public abstract h(Landroidx/appcompat/app/a$f;I)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public h0(Ljava/lang/CharSequence;)V
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public abstract i(Landroidx/appcompat/app/a$f;IZ)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public i0(I)V
    .locals 0
    .param p1    # I
        .annotation build Lf/v;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public abstract j(Landroidx/appcompat/app/a$f;Z)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public j0(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public k()Z
    .locals 1
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public k0(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public l()Z
    .locals 1
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public abstract l0(I)V
    .param p1    # I
        .annotation build Lf/v;
        .end annotation
    .end param
.end method

.method public m(Z)V
    .locals 0
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public abstract m0(Landroid/graphics/drawable/Drawable;)V
.end method

.method public abstract n()Landroid/view/View;
.end method

.method public abstract n0(Landroid/widget/SpinnerAdapter;Landroidx/appcompat/app/a$e;)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract o()I
.end method

.method public abstract o0(I)V
    .param p1    # I
        .annotation build Lf/v;
        .end annotation
    .end param
.end method

.method public p()F
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public abstract p0(Landroid/graphics/drawable/Drawable;)V
.end method

.method public abstract q()I
.end method

.method public abstract q0(I)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public r()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public abstract r0(I)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract removeOnMenuVisibilityListener(Landroidx/appcompat/app/a$d;)V
.end method

.method public abstract s()I
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public s0(Z)V
    .locals 0
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public abstract t()I
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public t0(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract u()I
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public u0(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract v()Landroidx/appcompat/app/a$f;
    .annotation build Lf/Q;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract v0(I)V
.end method

.method public abstract w()Ljava/lang/CharSequence;
    .annotation build Lf/Q;
    .end annotation
.end method

.method public abstract w0(Ljava/lang/CharSequence;)V
.end method

.method public abstract x(I)Landroidx/appcompat/app/a$f;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract x0(I)V
    .param p1    # I
        .annotation build Lf/g0;
        .end annotation
    .end param
.end method

.method public abstract y()I
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract y0(Ljava/lang/CharSequence;)V
.end method

.method public z()Landroid/content/Context;
    .locals 1

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method public z0(Ljava/lang/CharSequence;)V
    .locals 0
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .line 1
    return-void
.end method
