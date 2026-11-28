.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Z

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Lz0/W;

.field public final synthetic f:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;

.field public final synthetic g:Loi/l;

.field public final synthetic h:J

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lz0/W;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;Loi/l;JI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->e:Lz0/W;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->f:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->g:Loi/l;

    .line 17
    .line 18
    iput-wide p8, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->h:J

    .line 19
    .line 20
    iput p10, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->j:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v11

    .line 10
    iget-wide v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->h:J

    .line 11
    .line 12
    iget v9, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->j:I

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->a:Ljava/lang/String;

    .line 15
    .line 16
    iget-boolean v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->b:Z

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->c:Ljava/util/List;

    .line 19
    .line 20
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->d:Ljava/util/List;

    .line 21
    .line 22
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->e:Lz0/W;

    .line 23
    .line 24
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->f:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;

    .line 25
    .line 26
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/A;->g:Loi/l;

    .line 27
    .line 28
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt;->i(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lz0/W;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;Loi/l;JILz0/n;I)Lkotlin/Unit;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
