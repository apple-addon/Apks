.class public final LH1/h;
.super Landroid/text/style/ClickableSpan;
.source "MusicApp"


# instance fields
.field public final a:Lz1/o;


# direct methods
.method public constructor <init>(Lz1/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/text/style/ClickableSpan;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH1/h;->a:Lz1/o;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, LH1/h;->a:Lz1/o;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz1/o;->a()Lz1/p;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lz1/p;->a(Lz1/o;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
