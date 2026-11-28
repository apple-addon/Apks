.class public Lcom/auraudio/music/ui/fragment/g1$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/sortlistview/SideBar$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/g1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/g1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/g1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/g1$e;->a:Lcom/auraudio/music/ui/fragment/g1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onTouchedLetterChanged()V
    .locals 0

    return-void
.end method

.method public onTouchingLetterChanged(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1$e;->a:Lcom/auraudio/music/ui/fragment/g1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/fragment/g1;->s1(I)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, -0x1

    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1$e;->a:Lcom/auraudio/music/ui/fragment/g1;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/g1;->d:Landroid/widget/ListView;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Landroid/widget/ListView;->setSelection(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
