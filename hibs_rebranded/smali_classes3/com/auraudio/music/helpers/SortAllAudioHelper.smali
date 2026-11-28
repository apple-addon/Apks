.class public Lcom/auraudio/music/helpers/SortAllAudioHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static sortedChanged:Z


# instance fields
.field private mSortDialog:LP6/v1;

.field private mSortStateListener:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;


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

.method public static synthetic access$002(Z)Z
    .locals 0

    .line 1
    sput-boolean p0, Lcom/auraudio/music/helpers/SortAllAudioHelper;->sortedChanged:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/helpers/SortAllAudioHelper;)Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper;->mSortStateListener:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/helpers/SortAllAudioHelper;)LP6/v1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper;->mSortDialog:LP6/v1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/helpers/SortAllAudioHelper;LP6/v1;)LP6/v1;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper;->mSortDialog:LP6/v1;

    .line 2
    .line 3
    return-object p1
.end method

.method public static isSortedChanged()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/helpers/SortAllAudioHelper;->sortedChanged:Z

    .line 2
    .line 3
    return v0
.end method

.method public static setSortedChanged(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/auraudio/music/helpers/SortAllAudioHelper;->sortedChanged:Z

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public startSortAllAudio(Landroid/app/Activity;ILcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;)V
    .locals 1

    .line 1
    iput-object p3, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper;->mSortStateListener:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getInstance()Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    new-instance v0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;-><init>(Lcom/auraudio/music/helpers/SortAllAudioHelper;Landroid/app/Activity;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p3, v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->setSortStateListener(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getInstance()Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->startSortAllAudioItem()V

    .line 20
    .line 21
    .line 22
    return-void
.end method
