.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/controls/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:LO0/i;

.field public final synthetic c:LO0/i;

.field public final synthetic d:Loi/a;

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Loi/q;

.field public final synthetic h:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Loi/a;LO0/i;LO0/i;Loi/a;ZZLoi/q;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->c:LO0/i;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->d:Loi/a;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->e:Z

    .line 13
    .line 14
    iput-boolean p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->g:Loi/q;

    .line 17
    .line 18
    iput p8, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->h:I

    .line 19
    .line 20
    iput p9, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->j:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v10

    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->a:Loi/a;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->d:Loi/a;

    .line 13
    .line 14
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->g:Loi/q;

    .line 15
    .line 16
    iget v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->h:I

    .line 17
    .line 18
    iget v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->j:I

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->b:LO0/i;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->c:LO0/i;

    .line 23
    .line 24
    iget-boolean v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->e:Z

    .line 25
    .line 26
    iget-boolean v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/h;->f:Z

    .line 27
    .line 28
    invoke-static/range {v0 .. v10}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSScaffoldKt;->c(Loi/a;LO0/i;LO0/i;Loi/a;ZZLoi/q;IILz0/n;I)Lkotlin/Unit;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
