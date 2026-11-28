.class public final Lru/rustore/sdk/pay/internal/qk;
.super Landroidx/fragment/app/B;
.source "_"


# static fields
.field public static final synthetic n:I


# instance fields
.field public final a:Lkotlin/Lazy;

.field public b:Lru/rustore/sdk/reactive/core/Disposable;

.field public c:Landroid/widget/ImageView;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/ImageView;

.field public h:Landroid/view/View;

.field public i:Landroid/webkit/WebView;

.field public j:Landroid/widget/LinearLayout;

.field public k:Landroid/widget/TextView;

.field public l:Landroid/widget/ImageView;

.field public m:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    sget v0, Lru/rustore/sdk/pay/R$layout;->sdk_pay_purchase_with_saved_card_fragment:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, Landroidx/fragment/app/B;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/pay/internal/qk$d;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/qk$d;-><init>(Lru/rustore/sdk/pay/internal/qk;)V

    .line 9
    .line 10
    .line 11
    const-class v1, Lru/rustore/sdk/pay/internal/wk;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Lru/rustore/sdk/pay/internal/qk$e;

    .line 18
    .line 19
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/qk$e;-><init>(Lru/rustore/sdk/pay/internal/qk$d;)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-static {p0, v1, v2, v0}, Lׅ/vp0;->О(Landroidx/fragment/app/B;Lkotlin/jvm/internal/ClassReference;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lׅ/mm;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/qk;->a:Lkotlin/Lazy;

    .line 28
    .line 29
    return-void
.end method

.method public static final a(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 3

    .line 23
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result p1

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p1, :cond_1

    if-eq p1, v1, :cond_0

    const/4 v2, 0x2

    if-eq p1, v2, :cond_1

    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    invoke-interface {p0, v0}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    invoke-interface {p0, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    :goto_0
    return v0
.end method


# virtual methods
.method public final a(Landroid/os/Bundle;)V
    .locals 4

    .line 12
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/qk;->i:Landroid/webkit/WebView;

    if-eqz v0, :cond_0

    .line 13
    new-instance v1, Lru/rustore/sdk/pay/internal/bd;

    .line 14
    new-instance v2, Lru/rustore/sdk/pay/internal/qk$a;

    .line 15
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/qk;->a:Lkotlin/Lazy;

    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lru/rustore/sdk/pay/internal/wk;

    .line 16
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/internal/qk$a;-><init>(Lru/rustore/sdk/pay/internal/wk;)V

    .line 17
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/bd;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 18
    const-string v2, "Android"

    invoke-virtual {v0, v1, v2}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    new-instance v1, Lru/rustore/sdk/pay/internal/qk$b;

    invoke-direct {v1, v0, p0}, Lru/rustore/sdk/pay/internal/qk$b;-><init>(Landroid/webkit/WebView;Lru/rustore/sdk/pay/internal/qk;)V

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 20
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 21
    new-instance v1, Lׅ/xb2;

    const/4 v2, 0x3

    invoke-direct {v1, v2}, Lׅ/xb2;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    :cond_0
    if-eqz p1, :cond_1

    .line 22
    const-string v0, "webViewState"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object v0, p0, Lru/rustore/sdk/pay/internal/qk;->i:Landroid/webkit/WebView;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Landroid/webkit/WebView;->restoreState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList;

    :cond_1
    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/model/Url;Landroid/os/Bundle;)V
    .locals 3

    const/4 v0, 0x0

    const/16 v1, 0x8

    if-eqz p1, :cond_2

    .line 1
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lru/rustore/sdk/pay/internal/qk;->m:Ljava/lang/String;

    .line 2
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/qk;->h:Landroid/view/View;

    if-nez v2, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 4
    :goto_0
    invoke-virtual {p0, p2}, Lru/rustore/sdk/pay/internal/qk;->a(Landroid/os/Bundle;)V

    .line 5
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/qk;->i:Landroid/webkit/WebView;

    if-nez p2, :cond_1

    goto :goto_1

    .line 6
    :cond_1
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 7
    :goto_1
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/qk;->i:Landroid/webkit/WebView;

    if-eqz p2, :cond_4

    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    return-void

    .line 8
    :cond_2
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/qk;->h:Landroid/view/View;

    if-nez p1, :cond_3

    goto :goto_2

    .line 9
    :cond_3
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    :goto_2
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/qk;->i:Landroid/webkit/WebView;

    if-nez p1, :cond_5

    :cond_4
    return-void

    .line 11
    :cond_5
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public final onDestroyView()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/B;->a1:Z

    .line 3
    .line 4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/qk;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/qk;->i:Landroid/webkit/WebView;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/webkit/WebView;->saveState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList;

    .line 16
    .line 17
    .line 18
    :cond_0
    const-string v1, "webViewState"

    .line 19
    .line 20
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 8

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_image:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/ImageView;

    .line 13
    .line 14
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/qk;->c:Landroid/widget/ImageView;

    .line 15
    .line 16
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_title:I

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/TextView;

    .line 23
    .line 24
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/qk;->d:Landroid/widget/TextView;

    .line 25
    .line 26
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_product_subtitle:I

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroid/widget/TextView;

    .line 33
    .line 34
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/qk;->e:Landroid/widget/TextView;

    .line 35
    .line 36
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_payment_web_view:I

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/webkit/WebView;

    .line 43
    .line 44
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/qk;->i:Landroid/webkit/WebView;

    .line 45
    .line 46
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_progress_content:I

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/qk;->h:Landroid/view/View;

    .line 53
    .line 54
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_payment_progress_text:I

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Landroid/widget/TextView;

    .line 61
    .line 62
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/qk;->f:Landroid/widget/TextView;

    .line 63
    .line 64
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_rustore_logo:I

    .line 65
    .line 66
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Landroid/widget/ImageView;

    .line 71
    .line 72
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/qk;->g:Landroid/widget/ImageView;

    .line 73
    .line 74
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_user_info:I

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Landroid/widget/LinearLayout;

    .line 81
    .line 82
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/qk;->j:Landroid/widget/LinearLayout;

    .line 83
    .line 84
    const/4 v0, 0x0

    .line 85
    if-eqz p1, :cond_0

    .line 86
    .line 87
    sget v1, Lru/rustore/sdk/pay/R$id;->sdk_pay_user_name:I

    .line 88
    .line 89
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Landroid/widget/TextView;

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_0
    move-object p1, v0

    .line 97
    :goto_0
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/qk;->k:Landroid/widget/TextView;

    .line 98
    .line 99
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/qk;->j:Landroid/widget/LinearLayout;

    .line 100
    .line 101
    if-eqz p1, :cond_1

    .line 102
    .line 103
    sget v1, Lru/rustore/sdk/pay/R$id;->sdk_pay_user_avatar:I

    .line 104
    .line 105
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    check-cast p1, Landroid/widget/ImageView;

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_1
    move-object p1, v0

    .line 113
    :goto_1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/qk;->l:Landroid/widget/ImageView;

    .line 114
    .line 115
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/qk;->a:Lkotlin/Lazy;

    .line 116
    .line 117
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    check-cast p1, Lru/rustore/sdk/pay/internal/wk;

    .line 122
    .line 123
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/wk;->d:Lru/rustore/sdk/reactive/subject/Subject;

    .line 124
    .line 125
    const/4 v1, 0x1

    .line 126
    invoke-static {p1, v0, v1, v0}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    new-instance v5, Lru/rustore/sdk/pay/internal/qk$c;

    .line 131
    .line 132
    invoke-direct {v5, p0, p2}, Lru/rustore/sdk/pay/internal/qk$c;-><init>(Lru/rustore/sdk/pay/internal/qk;Landroid/os/Bundle;)V

    .line 133
    .line 134
    .line 135
    const/4 v6, 0x3

    .line 136
    const/4 v7, 0x0

    .line 137
    const/4 v3, 0x0

    .line 138
    const/4 v4, 0x0

    .line 139
    invoke-static/range {v2 .. v7}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/qk;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 144
    .line 145
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireArguments()Landroid/os/Bundle;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    const-string p2, "bindingIdKey"

    .line 150
    .line 151
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/qk;->a:Lkotlin/Lazy;

    .line 156
    .line 157
    invoke-interface {p2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p2

    .line 161
    check-cast p2, Lru/rustore/sdk/pay/internal/wk;

    .line 162
    .line 163
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    if-eqz p1, :cond_a

    .line 167
    .line 168
    invoke-static {p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    if-eqz v1, :cond_2

    .line 173
    .line 174
    goto/16 :goto_3

    .line 175
    .line 176
    :cond_2
    iget-object v1, p2, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 177
    .line 178
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 179
    .line 180
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    check-cast v1, Lru/rustore/sdk/pay/internal/h7;

    .line 185
    .line 186
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 187
    .line 188
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 189
    .line 190
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 191
    .line 192
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/j$a;

    .line 193
    .line 194
    if-eqz v2, :cond_4

    .line 195
    .line 196
    iget-object v0, p2, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 197
    .line 198
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 199
    .line 200
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    check-cast v0, Lru/rustore/sdk/pay/internal/u7;

    .line 205
    .line 206
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 207
    .line 208
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 209
    .line 210
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 211
    .line 212
    if-nez v0, :cond_3

    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_3
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 216
    .line 217
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 218
    .line 219
    new-instance v3, Lru/rustore/sdk/pay/internal/ej$a$c;

    .line 220
    .line 221
    invoke-direct {v3, v0}, Lru/rustore/sdk/pay/internal/ej$a$c;-><init>(Lru/rustore/sdk/pay/internal/v0;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p2, v1, p1, v3, v2}, Lru/rustore/sdk/pay/internal/wk;->a(Lru/rustore/sdk/pay/model/PurchaseId;Ljava/lang/String;Lru/rustore/sdk/pay/internal/ej;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 225
    .line 226
    .line 227
    return-void

    .line 228
    :cond_4
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/j$b;

    .line 229
    .line 230
    if-eqz v2, :cond_6

    .line 231
    .line 232
    iget-object v0, p2, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 233
    .line 234
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 235
    .line 236
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    check-cast v0, Lru/rustore/sdk/pay/internal/n7;

    .line 241
    .line 242
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 243
    .line 244
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 245
    .line 246
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 247
    .line 248
    if-nez v0, :cond_5

    .line 249
    .line 250
    goto :goto_2

    .line 251
    :cond_5
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 252
    .line 253
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 254
    .line 255
    new-instance v3, Lru/rustore/sdk/pay/internal/ej$b$c;

    .line 256
    .line 257
    invoke-direct {v3, v0}, Lru/rustore/sdk/pay/internal/ej$b$c;-><init>(Lru/rustore/sdk/pay/internal/rd;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {p2, v1, p1, v3, v2}, Lru/rustore/sdk/pay/internal/wk;->a(Lru/rustore/sdk/pay/model/PurchaseId;Ljava/lang/String;Lru/rustore/sdk/pay/internal/ej;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 261
    .line 262
    .line 263
    return-void

    .line 264
    :cond_6
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/j$c;

    .line 265
    .line 266
    if-eqz v2, :cond_8

    .line 267
    .line 268
    iget-object v0, p2, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 269
    .line 270
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 271
    .line 272
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    check-cast v0, Lru/rustore/sdk/pay/internal/n7;

    .line 277
    .line 278
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 279
    .line 280
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 281
    .line 282
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 283
    .line 284
    if-nez v0, :cond_7

    .line 285
    .line 286
    goto :goto_2

    .line 287
    :cond_7
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 288
    .line 289
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 290
    .line 291
    new-instance v3, Lru/rustore/sdk/pay/internal/ej$b$c;

    .line 292
    .line 293
    invoke-direct {v3, v0}, Lru/rustore/sdk/pay/internal/ej$b$c;-><init>(Lru/rustore/sdk/pay/internal/rd;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {p2, v1, p1, v3, v2}, Lru/rustore/sdk/pay/internal/wk;->a(Lru/rustore/sdk/pay/model/PurchaseId;Ljava/lang/String;Lru/rustore/sdk/pay/internal/ej;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 297
    .line 298
    .line 299
    return-void

    .line 300
    :cond_8
    if-nez v1, :cond_9

    .line 301
    .line 302
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 303
    .line 304
    const/4 v1, 0x3

    .line 305
    invoke-direct {p1, v0, v0, v1, v0}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {p2, p1}, Lru/rustore/sdk/pay/internal/wk;->a(Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    .line 309
    .line 310
    .line 311
    :cond_9
    :goto_2
    return-void

    .line 312
    :cond_a
    :goto_3
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$InvalidCardBindingIdException;

    .line 313
    .line 314
    invoke-direct {p1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$InvalidCardBindingIdException;-><init>()V

    .line 315
    .line 316
    .line 317
    invoke-virtual {p2, p1}, Lru/rustore/sdk/pay/internal/wk;->a(Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    .line 318
    .line 319
    .line 320
    return-void
.end method
