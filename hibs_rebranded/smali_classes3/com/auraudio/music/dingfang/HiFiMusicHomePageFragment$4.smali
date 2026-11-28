.class Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->getaAlbumNetData(Ljava/lang/String;Landroid/widget/TextView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

.field final synthetic val$songNumTextView:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Landroid/widget/TextView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$4;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$4;->val$songNumTextView:Landroid/widget/TextView;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    instance-of p1, p2, Lorg/json/JSONObject;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$4;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 8
    .line 9
    new-instance v0, Lcom/auraudio/music/online/df/AlbumInfo;

    .line 10
    .line 11
    check-cast p2, Lorg/json/JSONObject;

    .line 12
    .line 13
    invoke-direct {v0, p2}, Lcom/auraudio/music/online/df/AlbumInfo;-><init>(Lorg/json/JSONObject;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$602(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Lcom/auraudio/music/online/df/AlbumInfo;)Lcom/auraudio/music/online/df/AlbumInfo;

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$4;->val$songNumTextView:Landroid/widget/TextView;

    .line 20
    .line 21
    new-instance p2, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$4;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$600(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Lcom/auraudio/music/online/df/AlbumInfo;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/auraudio/music/online/df/AlbumInfo;->musiccount()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v0, ""

    .line 40
    .line 41
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method
