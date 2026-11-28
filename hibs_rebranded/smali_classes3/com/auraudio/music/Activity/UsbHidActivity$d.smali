.class public Lcom/auraudio/music/Activity/UsbHidActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/UsbHidActivity;->initUI()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/UsbHidActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$d;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$d;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->H3(Lcom/auraudio/music/Activity/UsbHidActivity;)LZ6/n;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$d;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->H3(Lcom/auraudio/music/Activity/UsbHidActivity;)LZ6/n;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance p3, Lcom/auraudio/music/Activity/UsbHidActivity$d$a;

    .line 16
    .line 17
    invoke-direct {p3, p0, p2}, Lcom/auraudio/music/Activity/UsbHidActivity$d$a;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity$d;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2, p3}, LZ6/n;->E1(ILZ6/q;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    return-void
.end method
