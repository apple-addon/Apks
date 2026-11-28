.class Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->requestSearchData(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSearchFailed(ILjava/lang/Object;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$500(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSearchResult(ILjava/lang/Object;I)V
    .locals 2

    .line 1
    check-cast p2, Lorg/json/JSONObject;

    .line 2
    .line 3
    :try_start_0
    const-string p1, "list"

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance p3, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-ge v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {p3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    add-int/lit8 v0, v0, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception p1

    .line 32
    goto :goto_2

    .line 33
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$100(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Ljava/util/Map;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$000(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-interface {p1, v0, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$200(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$100(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Ljava/util/Map;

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
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result p3

    .line 79
    if-eqz p3, :cond_1

    .line 80
    .line 81
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    check-cast p3, Ljava/util/List;

    .line 86
    .line 87
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 88
    .line 89
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$200(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-interface {v0, p3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 98
    .line 99
    const-string p3, "total"

    .line 100
    .line 101
    invoke-virtual {p2, p3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 102
    .line 103
    .line 104
    move-result p2

    .line 105
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$302(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;I)I

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 109
    .line 110
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$200(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$400(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 115
    .line 116
    .line 117
    goto :goto_3

    .line 118
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$1;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 122
    .line 123
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$500(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V

    .line 124
    .line 125
    .line 126
    :goto_3
    return-void
.end method
