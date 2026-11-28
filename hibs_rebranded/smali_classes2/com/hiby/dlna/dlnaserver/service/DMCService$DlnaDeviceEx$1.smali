.class Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->startFetchInfo(II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;


# direct methods
.method public constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx$1;->this$1:Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 7
    .line 8
    invoke-direct {v1}, Lcom/hiby/dlna/dlnaserver/ContentInfo;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx$1;->this$1:Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 12
    .line 13
    iget-object v3, v2, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 14
    .line 15
    iget-object v2, v2, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->cdsActionUrl:Ljava/lang/String;

    .line 16
    .line 17
    const-string v4, "0"

    .line 18
    .line 19
    invoke-static {v3, v2, v4, v1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$600(Lcom/hiby/dlna/dlnaserver/service/DMCService;Ljava/lang/String;Ljava/lang/String;Lcom/hiby/dlna/dlnaserver/ContentInfo;)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx$1;->this$1:Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 30
    .line 31
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->access$700(Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_3

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    iget v1, v2, Lcom/hiby/dlna/dlnaserver/ContentInfo;->childCount:I

    .line 54
    .line 55
    if-lez v1, :cond_2

    .line 56
    .line 57
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx$1;->this$1:Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 58
    .line 59
    invoke-static {v1, v2, v0}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->access$800(Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;Lcom/hiby/dlna/dlnaserver/ContentInfo;Ljava/util/ArrayList;)I

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const/4 v3, -0x1

    .line 64
    if-ne v1, v3, :cond_1

    .line 65
    .line 66
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx$1;->this$1:Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 67
    .line 68
    invoke-static {v1, v2}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->access$900(Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;Lcom/hiby/dlna/dlnaserver/ContentInfo;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx$1;->this$1:Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 73
    .line 74
    iget-object v1, v0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 75
    .line 76
    iget-object v2, v0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->videoContents:Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx$1;->this$1:Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 83
    .line 84
    iget-object v3, v3, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->audioContents:Ljava/util/ArrayList;

    .line 85
    .line 86
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    iget-object v4, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx$1;->this$1:Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 91
    .line 92
    iget-object v4, v4, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->imageContents:Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    invoke-static {v1, v0, v2, v3, v4}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->access$500(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;III)V

    .line 99
    .line 100
    .line 101
    return-void
.end method
