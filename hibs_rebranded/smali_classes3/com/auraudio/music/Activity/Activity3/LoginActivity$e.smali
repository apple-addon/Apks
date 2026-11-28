.class public Lcom/auraudio/music/Activity/Activity3/LoginActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/LoginActivity;->F3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Boolean;)V
    .locals 1
    .param p1    # Ljava/lang/Boolean;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->E3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Lt5/D;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->E3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Lt5/D;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->D3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/CheckBox;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-interface {p1, v0}, Lt5/D;->onClickSinaLogin(Z)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity$e;->a(Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
