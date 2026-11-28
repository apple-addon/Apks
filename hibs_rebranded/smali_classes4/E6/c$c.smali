.class public LE6/c$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LE6/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:LE6/c;


# direct methods
.method public constructor <init>(LE6/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE6/c$c;->a:LE6/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LE6/c;LE6/c$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LE6/c$c;-><init>(LE6/c;)V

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
    iget-object p1, p0, LE6/c$c;->a:LE6/c;

    .line 10
    .line 11
    sget-object v0, Lcom/umeng/socialize/bean/SHARE_MEDIA;->WEIXIN_CIRCLE:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 12
    .line 13
    invoke-static {p1, v0}, LE6/c;->e(LE6/c;Lcom/umeng/socialize/bean/SHARE_MEDIA;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :sswitch_1
    iget-object p1, p0, LE6/c$c;->a:LE6/c;

    .line 18
    .line 19
    sget-object v0, Lcom/umeng/socialize/bean/SHARE_MEDIA;->WEIXIN:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 20
    .line 21
    invoke-static {p1, v0}, LE6/c;->e(LE6/c;Lcom/umeng/socialize/bean/SHARE_MEDIA;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :sswitch_2
    iget-object p1, p0, LE6/c$c;->a:LE6/c;

    .line 26
    .line 27
    sget-object v0, Lcom/umeng/socialize/bean/SHARE_MEDIA;->SINA:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 28
    .line 29
    invoke-static {p1, v0}, LE6/c;->e(LE6/c;Lcom/umeng/socialize/bean/SHARE_MEDIA;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :sswitch_3
    iget-object p1, p0, LE6/c$c;->a:LE6/c;

    .line 34
    .line 35
    sget-object v0, Lcom/umeng/socialize/bean/SHARE_MEDIA;->TWITTER:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 36
    .line 37
    invoke-static {p1, v0}, LE6/c;->e(LE6/c;Lcom/umeng/socialize/bean/SHARE_MEDIA;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :sswitch_4
    iget-object p1, p0, LE6/c$c;->a:LE6/c;

    .line 42
    .line 43
    sget-object v0, Lcom/umeng/socialize/bean/SHARE_MEDIA;->QZONE:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 44
    .line 45
    invoke-static {p1, v0}, LE6/c;->e(LE6/c;Lcom/umeng/socialize/bean/SHARE_MEDIA;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :sswitch_5
    iget-object p1, p0, LE6/c$c;->a:LE6/c;

    .line 50
    .line 51
    sget-object v0, Lcom/umeng/socialize/bean/SHARE_MEDIA;->QQ:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 52
    .line 53
    invoke-static {p1, v0}, LE6/c;->e(LE6/c;Lcom/umeng/socialize/bean/SHARE_MEDIA;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    iget-object p1, p0, LE6/c$c;->a:LE6/c;

    .line 57
    .line 58
    invoke-static {p1}, LE6/c;->f(LE6/c;)LP6/A;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, LE6/c$c;->a:LE6/c;

    .line 66
    .line 67
    const/4 v0, 0x0

    .line 68
    invoke-static {p1, v0}, LE6/c;->g(LE6/c;LP6/A;)LP6/A;

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    nop

    .line 73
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
