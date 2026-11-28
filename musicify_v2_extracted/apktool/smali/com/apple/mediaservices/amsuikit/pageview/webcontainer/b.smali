.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;

.field public final synthetic b:J

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;JLjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/b;->a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/b;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/b;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/b;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v6

    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/b;->a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/b;->c:Ljava/lang/String;

    .line 13
    .line 14
    iget v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/b;->d:I

    .line 15
    .line 16
    iget-wide v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/b;->b:J

    .line 17
    .line 18
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->a(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;JLjava/lang/String;ILz0/n;I)Lkotlin/Unit;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
