.class public Lcom/auraudio/music/ui/adapters/SongMenuAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/SongMenuAdapter$ViewHolder;
    }
.end annotation


# instance fields
.field private data:[Ljava/lang/String;

.field private iconId:[I

.field private mContext:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v4, "\u6b4c\u66f2\u4fe1\u606f"

    .line 5
    .line 6
    const-string v5, "\u67e5\u770b\u4e13\u8f91"

    .line 7
    .line 8
    const-string v0, "\u4e0b\u4e00\u9996\u64ad\u653e"

    .line 9
    .line 10
    const-string v1, "\u6dfb\u52a0\u5230\u6b4c\u5355"

    .line 11
    .line 12
    const-string v2, "\u5206\u4eab"

    .line 13
    .line 14
    const-string v3, "\u5220\u9664\u5355\u66f2"

    .line 15
    .line 16
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/SongMenuAdapter;->data:[Ljava/lang/String;

    .line 21
    .line 22
    const/4 v0, 0x6

    .line 23
    new-array v0, v0, [I

    .line 24
    .line 25
    fill-array-data v0, :array_0

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/SongMenuAdapter;->iconId:[I

    .line 29
    .line 30
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SongMenuAdapter;->mContext:Landroid/content/Context;

    .line 31
    .line 32
    return-void

    .line 33
    :array_0
    .array-data 4
        0x7f0803f1
        0x7f0803d7
        0x7f0803fb
        0x7f0803e5
        0x7f0803ff
        0x7f0803d8
    .end array-data
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SongMenuAdapter;->data:[Ljava/lang/String;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SongMenuAdapter;->data:[Ljava/lang/String;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    check-cast p3, Lcom/auraudio/music/ui/adapters/SongMenuAdapter$ViewHolder;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SongMenuAdapter;->mContext:Landroid/content/Context;

    .line 11
    .line 12
    const p3, 0x7f0d027b

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {p2, p3, v0}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    new-instance p3, Lcom/auraudio/music/ui/adapters/SongMenuAdapter$ViewHolder;

    .line 21
    .line 22
    invoke-direct {p3, p0}, Lcom/auraudio/music/ui/adapters/SongMenuAdapter$ViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/SongMenuAdapter;)V

    .line 23
    .line 24
    .line 25
    const v0, 0x7f0a07fa

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroid/widget/ImageView;

    .line 33
    .line 34
    iput-object v0, p3, Lcom/auraudio/music/ui/adapters/SongMenuAdapter$ViewHolder;->songmenu_icon:Landroid/widget/ImageView;

    .line 35
    .line 36
    const v0, 0x7f0a07fb

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroid/widget/TextView;

    .line 44
    .line 45
    iput-object v0, p3, Lcom/auraudio/music/ui/adapters/SongMenuAdapter$ViewHolder;->songmenu_item_text:Landroid/widget/TextView;

    .line 46
    .line 47
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/SongMenuAdapter$ViewHolder;->songmenu_item_text:Landroid/widget/TextView;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/SongMenuAdapter;->data:[Ljava/lang/String;

    .line 53
    .line 54
    aget-object v1, v1, p1

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/SongMenuAdapter$ViewHolder;->songmenu_icon:Landroid/widget/ImageView;

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/SongMenuAdapter;->iconId:[I

    .line 62
    .line 63
    aget p1, v0, p1

    .line 64
    .line 65
    invoke-virtual {p3, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 66
    .line 67
    .line 68
    return-object p2
.end method
