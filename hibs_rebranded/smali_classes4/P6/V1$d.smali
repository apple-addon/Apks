.class public LP6/V1$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/V1;->n(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/CheckBox;

.field public final synthetic b:LP6/V1;


# direct methods
.method public constructor <init>(LP6/V1;Landroid/widget/CheckBox;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/V1$d;->b:LP6/V1;

    .line 2
    .line 3
    iput-object p2, p0, LP6/V1$d;->a:Landroid/widget/CheckBox;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    iget-object p1, p0, LP6/V1$d;->b:LP6/V1;

    .line 2
    .line 3
    invoke-static {p1, p2}, LP6/V1;->g(LP6/V1;Z)Z

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p2, p0, LP6/V1$d;->a:Landroid/widget/CheckBox;

    .line 13
    .line 14
    const v0, 0x7f0802f7

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-object p2, p0, LP6/V1$d;->a:Landroid/widget/CheckBox;

    .line 26
    .line 27
    const v0, 0x7f0802f6

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object p1, p0, LP6/V1$d;->b:LP6/V1;

    .line 34
    .line 35
    invoke-static {p1}, LP6/V1;->f(LP6/V1;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-static {p1}, LE5/r;->r(Z)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
