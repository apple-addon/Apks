.class public Lcom/auraudio/music/Activity/StreamSearchActivity$c;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/StreamSearchActivity;->S3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Lcom/auraudio/music/Activity/StreamSearchActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/StreamSearchActivity;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/StreamSearchActivity$c;->i:Lcom/auraudio/music/Activity/StreamSearchActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/Activity/StreamSearchActivity$c;Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/StreamSearchActivity$c;->o(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/StreamSearchActivity$c;->n(LL6/c;Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;I)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;->getKeyword()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    const v0, 0x7f0a08ed

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, p3}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LL6/c;->d()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance p3, Lcom/auraudio/music/Activity/Q3;

    .line 16
    .line 17
    invoke-direct {p3, p0, p2}, Lcom/auraudio/music/Activity/Q3;-><init>(Lcom/auraudio/music/Activity/StreamSearchActivity$c;Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final synthetic o(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/StreamSearchActivity$c;->i:Lcom/auraudio/music/Activity/StreamSearchActivity;

    .line 2
    .line 3
    const v0, 0x7f0a02ce

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, Landroid/widget/EditText;

    .line 11
    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;->getKeyword()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/Activity/StreamSearchActivity$c;->i:Lcom/auraudio/music/Activity/StreamSearchActivity;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;->getKeyword()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p2, p1}, Lcom/auraudio/music/Activity/StreamSearchActivity;->J3(Lcom/auraudio/music/Activity/StreamSearchActivity;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
