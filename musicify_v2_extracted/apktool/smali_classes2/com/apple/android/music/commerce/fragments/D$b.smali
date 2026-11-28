.class public final Lcom/apple/android/music/commerce/fragments/D$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/fragments/D;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/fragments/D;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/fragments/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/D$b;->a:Lcom/apple/android/music/commerce/fragments/D;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/D$b;->a:Lcom/apple/android/music/commerce/fragments/D;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/D;->a:LDi/s;

    .line 4
    .line 5
    iget-object p0, p0, LDi/s;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->f:Lcom/apple/android/music/commerce/fragments/D;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/D;->a:LDi/s;

    .line 15
    .line 16
    :cond_0
    if-eqz p0, :cond_1

    .line 17
    .line 18
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method
