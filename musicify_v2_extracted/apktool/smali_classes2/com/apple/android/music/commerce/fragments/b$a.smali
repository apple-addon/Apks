.class public final Lcom/apple/android/music/commerce/fragments/b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/fragments/b;->onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/fragments/b$d;

.field public final synthetic b:Lcom/apple/android/music/commerce/fragments/b;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/fragments/b;Lcom/apple/android/music/commerce/fragments/b$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$a;->b:Lcom/apple/android/music/commerce/fragments/b;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/b$a;->a:Lcom/apple/android/music/commerce/fragments/b$d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$a;->a:Lcom/apple/android/music/commerce/fragments/b$d;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/commerce/fragments/b$d;->b:Landroid/view/View$OnClickListener;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/b$a;->b:Lcom/apple/android/music/commerce/fragments/b;

    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
