.class public Lcom/auraudio/music/ui/adapters3/m$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters3/m;->g(Lcom/auraudio/music/ui/adapters3/m$e;Ljava/util/HashMap;Ljava/lang/String;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/adapters3/m$e;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LP6/A;

.field public final synthetic f:Lcom/auraudio/music/ui/adapters3/m;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters3/m;Lcom/auraudio/music/ui/adapters3/m$e;Ljava/lang/String;ILjava/lang/String;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/m$c;->f:Lcom/auraudio/music/ui/adapters3/m;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters3/m$c;->a:Lcom/auraudio/music/ui/adapters3/m$e;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters3/m$c;->b:Ljava/lang/String;

    .line 6
    .line 7
    iput p4, p0, Lcom/auraudio/music/ui/adapters3/m$c;->c:I

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/ui/adapters3/m$c;->d:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/auraudio/music/ui/adapters3/m$c;->e:LP6/A;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/m$c;->a:Lcom/auraudio/music/ui/adapters3/m$e;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters3/m$e;->b:Landroid/widget/TextView;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m$c;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/m$c;->a:Lcom/auraudio/music/ui/adapters3/m$e;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/m$c;->f:Lcom/auraudio/music/ui/adapters3/m;

    .line 19
    .line 20
    iget v1, p0, Lcom/auraudio/music/ui/adapters3/m$c;->c:I

    .line 21
    .line 22
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters3/m$c;->d:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {p1, v1, v2, v0}, Lcom/auraudio/music/ui/adapters3/m;->c(Lcom/auraudio/music/ui/adapters3/m;ILjava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/m$c;->e:LP6/A;

    .line 28
    .line 29
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 30
    .line 31
    .line 32
    return-void
.end method
