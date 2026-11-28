.class public LP6/W1$c;
.super Landroid/text/style/ClickableSpan;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP6/W1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LP6/W1;


# direct methods
.method public constructor <init>(LP6/W1;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/W1$c;->b:LP6/W1;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/text/style/ClickableSpan;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, LP6/W1$c;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, LP6/W1$c;->b:LP6/W1;

    .line 2
    .line 3
    iget v0, p0, LP6/W1$c;->a:I

    .line 4
    .line 5
    invoke-virtual {p1, v0}, LP6/W1;->h(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
