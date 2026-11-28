.class public Lcom/auraudio/music/widget/z$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/widget/z;->e()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/z;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/z;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/z$a;->a:Lcom/auraudio/music/widget/z;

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
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/widget/z$a;->a:Lcom/auraudio/music/widget/z;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/widget/z;->a(Lcom/auraudio/music/widget/z;)Landroid/widget/RadioGroup;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/widget/RadioGroup;->getCheckedRadioButtonId()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const v0, 0x7f0a06e3

    .line 12
    .line 13
    .line 14
    if-ne p1, v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lcom/auraudio/music/widget/z$a;->a:Lcom/auraudio/music/widget/z;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/auraudio/music/widget/z;->b(Lcom/auraudio/music/widget/z;)Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "type_smb_plugin_jcifs_ng"

    .line 27
    .line 28
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->savePluginTypeInSP(Landroid/content/Context;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const v0, 0x7f0a06e2

    .line 33
    .line 34
    .line 35
    if-ne p1, v0, :cond_1

    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object v0, p0, Lcom/auraudio/music/widget/z$a;->a:Lcom/auraudio/music/widget/z;

    .line 42
    .line 43
    invoke-static {v0}, Lcom/auraudio/music/widget/z;->b(Lcom/auraudio/music/widget/z;)Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v1, "type_smb_plugin_jcifs"

    .line 48
    .line 49
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->savePluginTypeInSP(Landroid/content/Context;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const v0, 0x7f0a06e4

    .line 54
    .line 55
    .line 56
    if-ne p1, v0, :cond_2

    .line 57
    .line 58
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget-object v0, p0, Lcom/auraudio/music/widget/z$a;->a:Lcom/auraudio/music/widget/z;

    .line 63
    .line 64
    invoke-static {v0}, Lcom/auraudio/music/widget/z;->b(Lcom/auraudio/music/widget/z;)Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const-string v1, "type_smb_plugin_smbj_rpc"

    .line 69
    .line 70
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->savePluginTypeInSP(Landroid/content/Context;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/widget/z$a;->a:Lcom/auraudio/music/widget/z;

    .line 74
    .line 75
    invoke-static {p1}, Lcom/auraudio/music/widget/z;->c(Lcom/auraudio/music/widget/z;)LP6/A;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-eqz p1, :cond_3

    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/widget/z$a;->a:Lcom/auraudio/music/widget/z;

    .line 82
    .line 83
    invoke-static {p1}, Lcom/auraudio/music/widget/z;->c(Lcom/auraudio/music/widget/z;)LP6/A;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 88
    .line 89
    .line 90
    :cond_3
    return-void
.end method
