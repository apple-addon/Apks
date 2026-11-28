.class public Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;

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
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->A3(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)Landroid/widget/CheckBox;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->z3(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)Lt5/S;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p1}, Lt5/S;->onClickCancel()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->z3(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)Lt5/S;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-interface {p1}, Lt5/S;->onClickSelectAll()V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-void
.end method
