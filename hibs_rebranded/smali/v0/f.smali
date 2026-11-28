.class public final Lv0/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv0/f$b;,
        Lv0/f$c;,
        Lv0/f$a;
    }
.end annotation


# instance fields
.field public final a:Lv0/f$b;


# direct methods
.method public constructor <init>(Landroid/widget/TextView;)V
    .locals 1
    .param p1    # Landroid/widget/TextView;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lv0/f;-><init>(Landroid/widget/TextView;Z)V

    return-void
.end method

.method public constructor <init>(Landroid/widget/TextView;Z)V
    .locals 1
    .param p1    # Landroid/widget/TextView;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "textView cannot be null"

    invoke-static {p1, v0}, Lh0/x;->m(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-nez p2, :cond_0

    .line 5
    new-instance p2, Lv0/f$c;

    invoke-direct {p2, p1}, Lv0/f$c;-><init>(Landroid/widget/TextView;)V

    iput-object p2, p0, Lv0/f;->a:Lv0/f$b;

    goto :goto_0

    .line 6
    :cond_0
    new-instance p2, Lv0/f$a;

    invoke-direct {p2, p1}, Lv0/f$a;-><init>(Landroid/widget/TextView;)V

    iput-object p2, p0, Lv0/f;->a:Lv0/f$b;

    :goto_0
    return-void
.end method


# virtual methods
.method public a([Landroid/text/InputFilter;)[Landroid/text/InputFilter;
    .locals 1
    .param p1    # [Landroid/text/InputFilter;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Lv0/f;->a:Lv0/f$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lv0/f$b;->a([Landroid/text/InputFilter;)[Landroid/text/InputFilter;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lv0/f;->a:Lv0/f$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv0/f$b;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lv0/f;->a:Lv0/f$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lv0/f$b;->c(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lv0/f;->a:Lv0/f$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lv0/f$b;->d(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    iget-object v0, p0, Lv0/f;->a:Lv0/f$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv0/f$b;->e()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Landroid/text/method/TransformationMethod;)Landroid/text/method/TransformationMethod;
    .locals 1
    .param p1    # Landroid/text/method/TransformationMethod;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    iget-object v0, p0, Lv0/f;->a:Lv0/f$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lv0/f$b;->f(Landroid/text/method/TransformationMethod;)Landroid/text/method/TransformationMethod;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
