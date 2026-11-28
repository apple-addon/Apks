.class public Lcom/auraudio/music/jellyfin/activity/SearchActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/jellyfin/activity/SearchActivity;->v2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/EditText;

.field public final synthetic b:Lcom/auraudio/music/jellyfin/activity/SearchActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/jellyfin/activity/SearchActivity;Landroid/widget/EditText;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/activity/SearchActivity$a;->b:Lcom/auraudio/music/jellyfin/activity/SearchActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/jellyfin/activity/SearchActivity$a;->a:Landroid/widget/EditText;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/SearchActivity$a;->b:Lcom/auraudio/music/jellyfin/activity/SearchActivity;

    .line 2
    .line 3
    const v0, 0x7f0a04d3

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/SearchActivity$a;->a:Landroid/widget/EditText;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/16 v0, 0x8

    .line 25
    .line 26
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/SearchActivity$a;->b:Lcom/auraudio/music/jellyfin/activity/SearchActivity;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/jellyfin/activity/SearchActivity;->C3(Lcom/auraudio/music/jellyfin/activity/SearchActivity;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/SearchActivity$a;->b:Lcom/auraudio/music/jellyfin/activity/SearchActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/jellyfin/activity/SearchActivity;->B3(Lcom/auraudio/music/jellyfin/activity/SearchActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/SearchActivity$a;->b:Lcom/auraudio/music/jellyfin/activity/SearchActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/jellyfin/activity/SearchActivity;->B3(Lcom/auraudio/music/jellyfin/activity/SearchActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
