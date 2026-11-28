.class public Lcom/auraudio/music/Activity/UsbHidActivity$d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/UsbHidActivity$d;->onProgressChanged(Landroid/widget/SeekBar;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/auraudio/music/Activity/UsbHidActivity$d;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/UsbHidActivity$d;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$d$a;->b:Lcom/auraudio/music/Activity/UsbHidActivity$d;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Activity/UsbHidActivity$d$a;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFaild(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$d$a;->b:Lcom/auraudio/music/Activity/UsbHidActivity$d;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/UsbHidActivity$d;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 4
    .line 5
    const v1, 0x7f0a0a06

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/TextView;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onSuccess()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$d$a;->b:Lcom/auraudio/music/Activity/UsbHidActivity$d;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/UsbHidActivity$d;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 4
    .line 5
    const v1, 0x7f0a0a06

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/TextView;

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    iget v2, p0, Lcom/auraudio/music/Activity/UsbHidActivity$d$a;->a:I

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v2, ""

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
