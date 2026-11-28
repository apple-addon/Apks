.class public Lcom/auraudio/music/ui/fragment/DownloadedFragment$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/DownloadedFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/DownloadedFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$c;->a:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/DownloadedFragment;Lcom/auraudio/music/ui/fragment/DownloadedFragment$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/DownloadedFragment$c;-><init>(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)V

    return-void
.end method


# virtual methods
.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)Z"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$c;->a:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->E1(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)Lcom/auraudio/music/ui/adapters/DownloadedAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-boolean p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    return p2

    .line 13
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$c;->a:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/io/File;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string p4, "iso"

    .line 36
    .line 37
    invoke-virtual {p1, p4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object p4, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$c;->a:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 48
    .line 49
    iget-object p4, p4, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 50
    .line 51
    invoke-interface {p4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p4

    .line 55
    check-cast p4, Ljava/io/File;

    .line 56
    .line 57
    invoke-virtual {p4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p4

    .line 61
    invoke-interface {p1, p4}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Lcom/hiby/music/sdk/MediaInfo;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$c;->a:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 77
    .line 78
    iget-object p2, p2, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 79
    .line 80
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    check-cast p2, Ljava/io/File;

    .line 85
    .line 86
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    :goto_0
    if-nez p1, :cond_2

    .line 95
    .line 96
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$c;->a:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 97
    .line 98
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 99
    .line 100
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Ljava/io/File;

    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const-string p2, ".cue"

    .line 119
    .line 120
    invoke-virtual {p1, p2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-eqz p1, :cond_3

    .line 125
    .line 126
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$c;->a:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 127
    .line 128
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->E1(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)Lcom/auraudio/music/ui/adapters/DownloadedAdapter;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$c;->a:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 133
    .line 134
    iget-object p2, p2, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 135
    .line 136
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    check-cast p2, Ljava/io/File;

    .line 141
    .line 142
    invoke-virtual {p1, p3, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 143
    .line 144
    .line 145
    :cond_3
    const/4 p1, 0x1

    .line 146
    return p1
.end method
