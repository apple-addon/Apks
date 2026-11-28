.class public final Lcom/apple/android/music/commerce/fragments/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Ljava/lang/Throwable;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Lcom/apple/android/music/commerce/fragments/c0;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/apple/android/music/commerce/fragments/c0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b0;->a:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/b0;->b:Lcom/apple/android/music/commerce/fragments/c0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/b0;->a:Landroid/view/View;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/b0;->b:Lcom/apple/android/music/commerce/fragments/c0;

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
