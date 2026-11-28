.class public Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->s4()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/EditText;

.field public final synthetic b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/widget/EditText;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->a:Landroid/widget/EditText;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->b(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->a:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->S3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    xor-int/lit8 p1, p1, 0x1

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->K3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const v0, 0x7f130167

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 38
    .line 39
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->K3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 48
    .line 49
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->K3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    new-instance v0, Lcom/auraudio/music/Activity/t;

    .line 54
    .line 55
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/t;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 59
    .line 60
    .line 61
    :cond_0
    return-void
.end method

.method public final synthetic b(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->K3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const v0, 0x7f130364

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->L3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/EditText;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string v0, "input_method"

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Landroid/view/inputmethod/InputMethodManager;

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->L3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/EditText;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-virtual {p1, v0, v1}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->L3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/EditText;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Landroid/view/View;->clearFocus()V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 55
    .line 56
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->L3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/EditText;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 69
    .line 70
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->M3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$g;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 74
    .line 75
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->K3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    const/4 v0, 0x0

    .line 80
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    return-void
.end method
