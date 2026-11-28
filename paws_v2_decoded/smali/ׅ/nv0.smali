.class public final synthetic Lׅ/nv0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/BaseDialogActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/BaseDialogActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/nv0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/nv0;->A:Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 2

    .line 1
    iget p1, p0, Lׅ/nv0;->B:I

    .line 2
    .line 3
    iget-object p2, p0, Lׅ/nv0;->A:Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 4
    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget-boolean p1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->W:Z

    .line 9
    .line 10
    const-string p1, "folders, android 10"

    .line 11
    .line 12
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance v0, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v1, "https://forum.powerampapp.com/search/?&tags="

    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string p1, "&search_and_or=and&sortby=relevancy"

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {p2, p1}, Lcom/maxmpz/utils/AUtils;->q(Landroid/content/Context;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :pswitch_0
    sget-boolean p1, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->W:Z

    .line 40
    .line 41
    sget-object p1, Lׅ/a20;->f1:Lׅ/mt1;

    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    invoke-virtual {p1, v0}, Lׅ/hh;->у(Z)V

    .line 45
    .line 46
    .line 47
    sget-object p1, Lׅ/a20;->Н:Lׅ/a20;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-virtual {p1, v1}, Lׅ/m30;->c(Z)V

    .line 51
    .line 52
    .line 53
    new-instance p1, Landroid/content/Intent;

    .line 54
    .line 55
    const-class v1, Lcom/maxmpz/audioplayer/StartupActivity;

    .line 56
    .line 57
    invoke-direct {p1, p2, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 58
    .line 59
    .line 60
    const-string v1, "Music folders permissions"

    .line 61
    .line 62
    invoke-static {p2, p1, v0, v1}, Lׅ/pl2;->v(Landroid/content/Context;Landroid/content/Intent;ZLjava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
