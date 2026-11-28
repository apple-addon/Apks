.class Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->requestDatasOnline(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 1

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    new-instance p1, Lcom/google/gson/Gson;

    .line 4
    .line 5
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    const-class v0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;

    .line 13
    .line 14
    invoke-virtual {p1, p2, v0}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;

    .line 19
    .line 20
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;->getTotal()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-static {p2, v0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->access$302(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;I)I

    .line 27
    .line 28
    .line 29
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 30
    .line 31
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->access$700(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)Ljava/util/Map;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->access$600(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;->getPacks()Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-interface {p2, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->access$200(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->access$700(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)Ljava/util/Map;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    if-eqz p2, :cond_0

    .line 80
    .line 81
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    check-cast p2, Ljava/util/List;

    .line 86
    .line 87
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 88
    .line 89
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->access$200(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-interface {v0, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 98
    .line 99
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->access$200(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->access$800(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;Ljava/util/List;)V

    .line 104
    .line 105
    .line 106
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->access$900()Lorg/apache/log4j/Logger;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testGetMenuContent Success !!!!!!!!!!!!!!!"

    .line 111
    .line 112
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 117
    .line 118
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->access$1000(Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;)V

    .line 119
    .line 120
    .line 121
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;->access$900()Lorg/apache/log4j/Logger;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testGetMenuContent error !!!!!!!!!!!!!!!"

    .line 126
    .line 127
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :goto_1
    return-void
.end method
