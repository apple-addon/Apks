.class public final Lcom/apple/android/music/common/views/ExpandCollapseTextView$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/views/ExpandCollapseTextView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/ExpandCollapseTextView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/ExpandCollapseTextView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView$a;->a:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 9

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView$a;->a:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 2
    .line 3
    iget-boolean p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->W:Z

    .line 4
    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/apple/android/music/utils/L0;->c(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->c0:Ljava/lang/String;

    .line 23
    .line 24
    :goto_0
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    sget p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->h0:I

    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    iget-boolean p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->W:Z

    .line 48
    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->l()V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->m()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 63
    .line 64
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 65
    .line 66
    const/4 v7, 0x0

    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->getActionContext()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    const-string v3, "More"

    .line 72
    .line 73
    const/4 v4, 0x0

    .line 74
    const/4 v5, 0x0

    .line 75
    const/4 v6, 0x0

    .line 76
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->g0:Landroid/view/View$OnClickListener;

    .line 80
    .line 81
    if-eqz p1, :cond_3

    .line 82
    .line 83
    invoke-interface {p1, p0}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 84
    .line 85
    .line 86
    :cond_3
    return-void
.end method
