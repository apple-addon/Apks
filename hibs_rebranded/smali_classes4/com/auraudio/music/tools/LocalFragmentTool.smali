.class public Lcom/auraudio/music/tools/LocalFragmentTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/LocalFragmentTool$ClassHolder;
    }
.end annotation


# instance fields
.field private nowFragmentName:Ljava/lang/String;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/auraudio/music/tools/LocalFragmentTool;->nowFragmentName:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/tools/LocalFragmentTool$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/LocalFragmentTool;-><init>()V

    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/LocalFragmentTool;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/LocalFragmentTool$ClassHolder;->access$100()Lcom/auraudio/music/tools/LocalFragmentTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public isFragmentNowShow(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    instance-of v1, p1, Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/tools/LocalFragmentTool;->nowFragmentName:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :cond_1
    instance-of v1, p1, Landroidx/fragment/app/Fragment;

    .line 20
    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    check-cast p1, Landroidx/fragment/app/Fragment;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object v0, p0, Lcom/auraudio/music/tools/LocalFragmentTool;->nowFragmentName:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    return p1

    .line 40
    :cond_2
    return v0
.end method

.method public setFragmentNowName(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/LocalFragmentTool;->nowFragmentName:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method
