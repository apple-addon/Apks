.class public final synthetic LSb/J1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;I)V
    .locals 0

    .line 1
    iput p2, p0, LSb/J1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/J1;->b:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LSb/J1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LSb/J1;->b:Ljava/util/List;

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;

    .line 9
    .line 10
    invoke-static {p0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->b(Ljava/util/List;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :pswitch_0
    check-cast p1, LS0/f;

    .line 16
    .line 17
    const-string v0, "$this$drawWithCache"

    .line 18
    .line 19
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LSb/J1;->b:Ljava/util/List;

    .line 23
    .line 24
    const-wide/16 v0, 0x0

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    const/16 v3, 0xe

    .line 28
    .line 29
    invoke-static {v2, v3, v0, v1, p0}, LV0/v$a;->e(FIJLjava/util/List;)LV0/Z;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    new-instance v0, LSb/K1;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-direct {v0, p0, v1}, LSb/K1;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, LS0/f;->b(Loi/l;)Llh/f;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    nop

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
