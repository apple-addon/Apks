.class public Lr5/z$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr5/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "j"
.end annotation


# instance fields
.field public final synthetic a:Lr5/z;


# direct methods
.method public constructor <init>(Lr5/z;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr5/z$j;->a:Lr5/z;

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
    iget-object v0, p0, Lr5/z$j;->a:Lr5/z;

    .line 2
    .line 3
    invoke-static {v0}, Lr5/z;->j(Lr5/z;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lr5/z$j;->a:Lr5/z;

    .line 10
    .line 11
    invoke-static {p1}, Lr5/z;->i(Lr5/z;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lr5/z$j;->a:Lr5/z;

    .line 16
    .line 17
    invoke-static {v0}, Lr5/z;->y(Lr5/z;)LP6/A;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 22
    .line 23
    if-ne p1, v0, :cond_1

    .line 24
    .line 25
    iget-object p1, p0, Lr5/z$j;->a:Lr5/z;

    .line 26
    .line 27
    invoke-static {p1}, Lr5/z;->k(Lr5/z;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v0, p0, Lr5/z$j;->a:Lr5/z;

    .line 32
    .line 33
    invoke-static {v0}, Lr5/z;->y(Lr5/z;)LP6/A;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 38
    .line 39
    if-ne p1, v0, :cond_2

    .line 40
    .line 41
    iget-object p1, p0, Lr5/z$j;->a:Lr5/z;

    .line 42
    .line 43
    invoke-static {p1}, Lr5/z;->y(Lr5/z;)LP6/A;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_0
    return-void
.end method
