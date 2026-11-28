.class public Lcom/hiby/music/smartlink/source/menu/MenuLinkItem;
.super Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;
.source "SourceFile"


# instance fields
.field private link_id:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iput-object p5, p0, Lcom/hiby/music/smartlink/source/menu/MenuLinkItem;->link_id:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getLinkId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/menu/MenuLinkItem;->link_id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setLinkId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/menu/MenuLinkItem;->link_id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
