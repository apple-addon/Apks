.class public LE6/b$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LE6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:LE6/b;


# direct methods
.method public constructor <init>(LE6/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE6/b$e;->a:LE6/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sparse-switch p1, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :sswitch_0
    iget-object p1, p0, LE6/b$e;->a:LE6/b;

    .line 10
    .line 11
    sget-object v0, Lcom/umeng/socialize/bean/SHARE_MEDIA;->WEIXIN_CIRCLE:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 12
    .line 13
    invoke-static {p1, v0}, LE6/b;->d(LE6/b;Lcom/umeng/socialize/bean/SHARE_MEDIA;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :sswitch_1
    iget-object p1, p0, LE6/b$e;->a:LE6/b;

    .line 18
    .line 19
    sget-object v0, Lcom/umeng/socialize/bean/SHARE_MEDIA;->WEIXIN:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 20
    .line 21
    invoke-static {p1, v0}, LE6/b;->d(LE6/b;Lcom/umeng/socialize/bean/SHARE_MEDIA;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :sswitch_2
    iget-object p1, p0, LE6/b$e;->a:LE6/b;

    .line 26
    .line 27
    sget-object v0, Lcom/umeng/socialize/bean/SHARE_MEDIA;->SINA:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 28
    .line 29
    invoke-static {p1, v0}, LE6/b;->d(LE6/b;Lcom/umeng/socialize/bean/SHARE_MEDIA;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :sswitch_3
    iget-object p1, p0, LE6/b$e;->a:LE6/b;

    .line 34
    .line 35
    sget-object v0, Lcom/umeng/socialize/bean/SHARE_MEDIA;->TWITTER:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 36
    .line 37
    invoke-static {p1, v0}, LE6/b;->d(LE6/b;Lcom/umeng/socialize/bean/SHARE_MEDIA;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :sswitch_4
    iget-object p1, p0, LE6/b$e;->a:LE6/b;

    .line 42
    .line 43
    sget-object v0, Lcom/umeng/socialize/bean/SHARE_MEDIA;->QZONE:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 44
    .line 45
    invoke-static {p1, v0}, LE6/b;->d(LE6/b;Lcom/umeng/socialize/bean/SHARE_MEDIA;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :sswitch_5
    iget-object p1, p0, LE6/b$e;->a:LE6/b;

    .line 50
    .line 51
    sget-object v0, Lcom/umeng/socialize/bean/SHARE_MEDIA;->QQ:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 52
    .line 53
    invoke-static {p1, v0}, LE6/b;->d(LE6/b;Lcom/umeng/socialize/bean/SHARE_MEDIA;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    iget-object p1, p0, LE6/b$e;->a:LE6/b;

    .line 57
    .line 58
    invoke-static {p1}, LE6/b;->e(LE6/b;)LP6/A;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-eqz p1, :cond_0

    .line 63
    .line 64
    iget-object p1, p0, LE6/b$e;->a:LE6/b;

    .line 65
    .line 66
    invoke-static {p1}, LE6/b;->e(LE6/b;)LP6/A;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_0

    .line 75
    .line 76
    iget-object p1, p0, LE6/b$e;->a:LE6/b;

    .line 77
    .line 78
    invoke-static {p1}, LE6/b;->e(LE6/b;)LP6/A;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 83
    .line 84
    .line 85
    :cond_0
    iget-object p1, p0, LE6/b$e;->a:LE6/b;

    .line 86
    .line 87
    const/4 v0, 0x0

    .line 88
    invoke-static {p1, v0}, LE6/b;->f(LE6/b;LP6/A;)LP6/A;

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    nop

    .line 93
    :sswitch_data_0
    .sparse-switch
        0x7f0a06c4 -> :sswitch_5
        0x7f0a06c5 -> :sswitch_4
        0x7f0a098e -> :sswitch_3
        0x7f0a0a11 -> :sswitch_2
        0x7f0a0a13 -> :sswitch_1
        0x7f0a0a38 -> :sswitch_0
    .end sparse-switch
.end method
