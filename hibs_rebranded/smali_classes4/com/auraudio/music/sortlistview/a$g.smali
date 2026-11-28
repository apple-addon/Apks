.class public Lcom/auraudio/music/sortlistview/a$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/sortlistview/SideBar$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/sortlistview/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/sortlistview/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/sortlistview/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a$g;->a:Lcom/auraudio/music/sortlistview/a;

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
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$g;->a:Lcom/auraudio/music/sortlistview/a;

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
    invoke-virtual {v0, p1}, Lcom/auraudio/music/sortlistview/a;->R(I)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, -0x1

    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$g;->a:Lcom/auraudio/music/sortlistview/a;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->b(Lcom/auraudio/music/sortlistview/a;)Landroid/widget/ListView;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$g;->a:Lcom/auraudio/music/sortlistview/a;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->b(Lcom/auraudio/music/sortlistview/a;)Landroid/widget/ListView;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, p1}, Landroid/widget/ListView;->setSelection(I)V

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$g;->a:Lcom/auraudio/music/sortlistview/a;

    .line 33
    .line 34
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->c(Lcom/auraudio/music/sortlistview/a;)Landroid/widget/GridView;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$g;->a:Lcom/auraudio/music/sortlistview/a;

    .line 41
    .line 42
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->c(Lcom/auraudio/music/sortlistview/a;)Landroid/widget/GridView;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0, p1}, Landroid/widget/GridView;->setSelection(I)V

    .line 47
    .line 48
    .line 49
    :cond_1
    return-void
.end method
