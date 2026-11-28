.class public final synthetic Lׅ/gv0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic A:Landroid/view/View$OnClickListener;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Landroid/view/View$OnClickListener;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/gv0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/gv0;->A:Landroid/view/View$OnClickListener;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/gv0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/gv0;->A:Landroid/view/View$OnClickListener;

    .line 7
    .line 8
    check-cast p1, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 9
    .line 10
    iput-boolean p2, p1, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->l:Z

    .line 11
    .line 12
    iget-object v0, p1, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->k:Lׅ/vg;

    .line 13
    .line 14
    invoke-static {p2}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->getTexSize(Z)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    mul-int/lit8 v1, v1, 0x2

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lׅ/vg;->В(I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p1, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->i:Lׅ/vg;

    .line 24
    .line 25
    invoke-static {p2}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->getTexSize(Z)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-virtual {v0, v1}, Lׅ/vg;->В(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p1, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->j:Lׅ/vg;

    .line 33
    .line 34
    invoke-static {p2}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->getTexSize(Z)I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    invoke-virtual {v0, p2}, Lׅ/vg;->В(I)V

    .line 39
    .line 40
    .line 41
    iget-boolean p2, p1, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->t:Z

    .line 42
    .line 43
    if-nez p2, :cond_0

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->К()V

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void

    .line 49
    :pswitch_0
    iget-object v0, p0, Lׅ/gv0;->A:Landroid/view/View$OnClickListener;

    .line 50
    .line 51
    check-cast v0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;

    .line 52
    .line 53
    invoke-static {v0, p1, p2}, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->В(Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;Landroid/widget/CompoundButton;Z)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
