.class Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference$2;
.super Ljava/util/ArrayList;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference;->loadCoverDataSources(Landroid/content/Context;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/ArrayList<",
        "Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 5
    .line 6
    const-string v1, "AM"

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;-><init>(Ljava/lang/String;Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 16
    .line 17
    const-string v1, "BD"

    .line 18
    .line 19
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;-><init>(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 26
    .line 27
    const-string v1, "GCM"

    .line 28
    .line 29
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;-><init>(Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    new-instance v0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 36
    .line 37
    const-string v1, "KG"

    .line 38
    .line 39
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;-><init>(Ljava/lang/String;Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    new-instance v0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 46
    .line 47
    const-string v1, "WY"

    .line 48
    .line 49
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;-><init>(Ljava/lang/String;Z)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    new-instance v0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 56
    .line 57
    const-string v1, "MG"

    .line 58
    .line 59
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;-><init>(Ljava/lang/String;Z)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    return-void
.end method
