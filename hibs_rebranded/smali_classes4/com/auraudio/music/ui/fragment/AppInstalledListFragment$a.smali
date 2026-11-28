.class public Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/auraudio/music/tools/AppInstalledInfo;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$a;->a:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/tools/AppInstalledInfo;Lcom/auraudio/music/tools/AppInstalledInfo;)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AppInstalledInfo;->isAddAppButton()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/tools/AppInstalledInfo;->isAddAppButton()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    sub-int/2addr p1, p2

    .line 10
    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/tools/AppInstalledInfo;

    .line 2
    .line 3
    check-cast p2, Lcom/auraudio/music/tools/AppInstalledInfo;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$a;->a(Lcom/auraudio/music/tools/AppInstalledInfo;Lcom/auraudio/music/tools/AppInstalledInfo;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
