.class public final LI2/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/text/TextWatcher;


# instance fields
.field public final synthetic a:Lq8/db$a;


# direct methods
.method public constructor <init>(Lq8/db$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI2/d;->a:Lq8/db$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final afterTextChanged(Landroid/text/Editable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    iget-object p0, p0, LI2/d;->a:Lq8/db$a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/db$a;->a:Lq8/db;

    .line 6
    .line 7
    iget-object p1, p0, Lq8/db;->e0:Lcom/apple/android/music/common/views/CustomEditText;

    .line 8
    .line 9
    invoke-virtual {p1}, Lq/k;->getText()Ljava/lang/CharSequence;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object p0, p0, Lq8/cb;->d0:Ljava/io/Serializable;

    .line 18
    .line 19
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setDescription(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method
