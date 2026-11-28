.class public LO6/d;
.super LO6/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO6/d$a;
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/widget/EditText;

.field public c:Ljava/lang/String;

.field public d:LE4/a;

.field public e:Z

.field public f:I

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;LE4/a;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, LO6/w;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LO6/d;->e:Z

    .line 6
    .line 7
    iput-object p1, p0, LO6/d;->a:Landroid/content/Context;

    .line 8
    .line 9
    iput-object p3, p0, LO6/d;->d:LE4/a;

    .line 10
    .line 11
    iput p4, p0, LO6/d;->f:I

    .line 12
    .line 13
    const p3, 0x7f0d012b

    .line 14
    .line 15
    .line 16
    const/4 p4, 0x0

    .line 17
    invoke-static {p1, p3, p4}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Landroid/widget/EditText;

    .line 22
    .line 23
    iput-object p1, p0, LO6/d;->b:Landroid/widget/EditText;

    .line 24
    .line 25
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LO6/d;->b:Landroid/widget/EditText;

    .line 29
    .line 30
    new-instance p2, LO6/d$a;

    .line 31
    .line 32
    invoke-direct {p2, p0}, LO6/d$a;-><init>(LO6/d;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static synthetic j(LO6/d;)I
    .locals 0

    .line 1
    iget p0, p0, LO6/d;->f:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic k(LO6/d;)LE4/a;
    .locals 0

    .line 1
    iget-object p0, p0, LO6/d;->d:LE4/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public f(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, LO6/d;->e:Z

    .line 3
    .line 4
    iget-object p1, p0, LO6/d;->b:Landroid/widget/EditText;

    .line 5
    .line 6
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public h(Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LO6/d;->e:Z

    .line 3
    .line 4
    iget-object v0, p0, LO6/d;->b:Landroid/widget/EditText;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public i(Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LO6/d;->e:Z

    .line 3
    .line 4
    iget-object v0, p0, LO6/d;->b:Landroid/widget/EditText;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public l()Landroid/widget/EditText;
    .locals 1

    .line 1
    iget-object v0, p0, LO6/d;->b:Landroid/widget/EditText;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO6/d;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public n(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO6/d;->e:Z

    .line 2
    .line 3
    return-void
.end method
