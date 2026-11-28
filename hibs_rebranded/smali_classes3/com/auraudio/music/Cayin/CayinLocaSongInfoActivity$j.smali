.class public Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "j"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$j;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLongClick(Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sparse-switch p1, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return p1

    .line 10
    :sswitch_0
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$j;->a:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->G3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Lt5/F;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p1}, Lt5/F;->onLongClickTidalButton()V

    .line 17
    .line 18
    .line 19
    :sswitch_1
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :sswitch_data_0
    .sparse-switch
        0x7f0a01ff -> :sswitch_1
        0x7f0a051d -> :sswitch_1
        0x7f0a051f -> :sswitch_1
        0x7f0a0520 -> :sswitch_1
        0x7f0a0521 -> :sswitch_1
        0x7f0a0523 -> :sswitch_0
        0x7f0a0524 -> :sswitch_1
        0x7f0a0525 -> :sswitch_1
    .end sparse-switch
.end method
