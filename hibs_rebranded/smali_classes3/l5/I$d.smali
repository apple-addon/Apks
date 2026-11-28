.class public Ll5/I$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/sortlistview/SideBar$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll5/I;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Ll5/I;


# direct methods
.method public constructor <init>(Ll5/I;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll5/I$d;->a:Ll5/I;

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

    .line 1
    return-void
.end method

.method public onTouchingLetterChanged(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ll5/I$d;->a:Ll5/I;

    .line 2
    .line 3
    iget-object v0, v0, Ll5/I;->a:Ll5/p0$a;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iget-object v2, p0, Ll5/I$d;->a:Ll5/I;

    .line 11
    .line 12
    iget-object v2, v2, Ll5/I;->d:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1, v2, v1}, Ll5/p0$a;->l(ILjava/util/List;Z)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/4 v0, -0x1

    .line 19
    if-eq p1, v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Ll5/I$d;->a:Ll5/I;

    .line 22
    .line 23
    iget-object v0, v0, Ll5/I;->a:Ll5/p0$a;

    .line 24
    .line 25
    invoke-interface {v0, p1}, Lt5/V;->e1(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method
