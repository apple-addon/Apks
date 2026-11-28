.class public Lcom/apple/android/music/commerce/fragments/D;
.super Landroidx/fragment/app/DialogFragment;
.source "MusicApp"


# instance fields
.field public a:LDi/s;

.field public b:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/DialogFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 p3, 0x1

    .line 10
    invoke-virtual {p0, p3}, Landroid/view/Window;->requestFeature(I)Z

    .line 11
    .line 12
    .line 13
    const p0, 0x7f0d025c

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p0, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Landroid/widget/LinearLayout;

    .line 21
    .line 22
    return-object p0
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/o;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string p2, ""

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/D;->b:Ljava/lang/String;

    .line 7
    .line 8
    const p2, 0x7f0a09b2

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Landroid/widget/EditText;

    .line 16
    .line 17
    const v0, 0x7f0a09b1

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 25
    .line 26
    new-instance v1, Lcom/apple/android/music/commerce/fragments/D$a;

    .line 27
    .line 28
    invoke-direct {v1, p0, p2}, Lcom/apple/android/music/commerce/fragments/D$a;-><init>(Lcom/apple/android/music/commerce/fragments/D;Landroid/widget/EditText;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 32
    .line 33
    .line 34
    const p2, 0x7f0a01bb

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 42
    .line 43
    new-instance p2, Lcom/apple/android/music/commerce/fragments/D$b;

    .line 44
    .line 45
    invoke-direct {p2, p0}, Lcom/apple/android/music/commerce/fragments/D$b;-><init>(Lcom/apple/android/music/commerce/fragments/D;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
