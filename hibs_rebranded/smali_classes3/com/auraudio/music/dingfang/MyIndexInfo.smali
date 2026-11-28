.class public Lcom/auraudio/music/dingfang/MyIndexInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/MyIndexInfo$SliderContent;,
        Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;
    }
.end annotation


# instance fields
.field public COUNT:I

.field public menus:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;",
            ">;"
        }
    .end annotation
.end field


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
.method public getCOUNT()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/MyIndexInfo;->COUNT:I

    .line 2
    .line 3
    return v0
.end method

.method public getMenus()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MyIndexInfo;->menus:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCOUNT(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/MyIndexInfo;->COUNT:I

    .line 2
    .line 3
    return-void
.end method

.method public setMenus(Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/dingfang/MyIndexInfo$Menu;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MyIndexInfo;->menus:Ljava/util/Set;

    .line 2
    .line 3
    return-void
.end method
