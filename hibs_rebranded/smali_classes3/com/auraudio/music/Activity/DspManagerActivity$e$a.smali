.class public Lcom/auraudio/music/Activity/DspManagerActivity$e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/DspManagerActivity$e;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/DspManagerActivity$e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/DspManagerActivity$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$e$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity$e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/Activity/DspManagerActivity$e$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity$e;

    .line 4
    .line 5
    iget-object p2, p2, Lcom/auraudio/music/Activity/DspManagerActivity$e;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 6
    .line 7
    invoke-static {p2}, Lcom/auraudio/music/Activity/DspManagerActivity;->G3(Lcom/auraudio/music/Activity/DspManagerActivity;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$e$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity$e;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/auraudio/music/Activity/DspManagerActivity$e;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->G3(Lcom/auraudio/music/Activity/DspManagerActivity;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {p2, p1}, Lcom/hiby/music/sdk/util/DspUtil;->OnDspAdd(Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    iget-object p2, p2, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 46
    .line 47
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$e$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity$e;

    .line 51
    .line 52
    iget-object p1, p1, Lcom/auraudio/music/Activity/DspManagerActivity$e;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->H3(Lcom/auraudio/music/Activity/DspManagerActivity;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$e$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity$e;

    .line 58
    .line 59
    iget-object p1, p1, Lcom/auraudio/music/Activity/DspManagerActivity$e;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->C3(Lcom/auraudio/music/Activity/DspManagerActivity;)Lcom/auraudio/music/ui/adapters/DspsAdapter;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iget-object p2, p0, Lcom/auraudio/music/Activity/DspManagerActivity$e$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity$e;

    .line 66
    .line 67
    iget-object p2, p2, Lcom/auraudio/music/Activity/DspManagerActivity$e;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 68
    .line 69
    invoke-static {p2}, Lcom/auraudio/music/Activity/DspManagerActivity;->B3(Lcom/auraudio/music/Activity/DspManagerActivity;)Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/adapters/DspsAdapter;->setData(Ljava/util/List;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method
