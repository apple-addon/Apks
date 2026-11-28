.class Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/MyIndexInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Menu"
.end annotation


# instance fields
.field public displayorder:I

.field public menuid:I

.field public menuname:Ljava/lang/String;

.field public menutype:Ljava/lang/String;

.field public sliderContent:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/auraudio/music/dingfang/MyIndexInfo$SliderContent;",
            ">;"
        }
    .end annotation
.end field

.field public sliderid:I

.field public tagid:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getDisplayorder()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;->displayorder:I

    .line 2
    .line 3
    return v0
.end method

.method public getMenuid()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;->menuid:I

    .line 2
    .line 3
    return v0
.end method

.method public getMenuname()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;->menuname:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMenutype()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;->menutype:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSliderContent()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/dingfang/MyIndexInfo$SliderContent;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;->sliderContent:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSliderid()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;->sliderid:I

    .line 2
    .line 3
    return v0
.end method

.method public getTagid()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;->tagid:I

    .line 2
    .line 3
    return v0
.end method

.method public setDisplayorder(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;->displayorder:I

    .line 2
    .line 3
    return-void
.end method

.method public setMenuid(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;->menuid:I

    .line 2
    .line 3
    return-void
.end method

.method public setMenuname(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;->menuname:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMenutype(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;->menutype:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSliderContent(Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/dingfang/MyIndexInfo$SliderContent;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;->sliderContent:Ljava/util/Set;

    .line 2
    .line 3
    return-void
.end method

.method public setSliderid(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;->sliderid:I

    .line 2
    .line 3
    return-void
.end method

.method public setTagid(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;->tagid:I

    .line 2
    .line 3
    return-void
.end method
