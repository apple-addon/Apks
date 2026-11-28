.class public final synthetic Lcom/apple/android/music/commerce/fragments/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/apple/android/music/commerce/fragments/StorePageFragment;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lcom/apple/android/music/commerce/fragments/StorePageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/G;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/G;->b:Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/G;->b:Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/G;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, p0, v1}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
