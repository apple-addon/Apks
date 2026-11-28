.class public Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;,
        Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EqualsTo;,
        Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$GreaterThan;,
        Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$LessThan;,
        Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Contains;,
        Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Between;,
        Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EndGroup;,
        Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$BeginGroup;,
        Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$And;,
        Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Or;,
        Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OrderBy;,
        Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$TwoValueSqlStatement;,
        Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;,
        Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$NoValueSqlStatement;
    }
.end annotation


# static fields
.field public static final KEY_ALBUM:Ljava/lang/String; = "Album"

.field public static final KEY_ALBUMARTIST:Ljava/lang/String; = "AlbumArtist"

.field public static final KEY_ARTIST:Ljava/lang/String; = "Artist"

.field public static final KEY_CURRNET_LIST:Ljava/lang/String; = "CurrentList"

.field public static final KEY_NAME:Ljava/lang/String; = "Name"

.field public static final KEY_SONGLIST:Ljava/lang/String; = "Songlist"

.field public static final KEY_STYLE:Ljava/lang/String; = "Style"

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field protected mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

.field protected mDeleteElement:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public and()Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$And;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$And;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    .line 12
    .line 13
    return-object v0
.end method

.method public beginGroup()Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$BeginGroup;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$BeginGroup;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    .line 12
    .line 13
    return-object v0
.end method

.method public between(Ljava/lang/String;FF)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Between;

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p3

    invoke-direct {v1, p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Between;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public between(Ljava/lang/String;II)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Between;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-direct {v1, p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Between;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public between(Ljava/lang/String;JJ)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Between;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-static {p4, p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p3

    invoke-direct {v1, p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Between;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public between(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Between;

    invoke-direct {v1, p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Between;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public checkField(Ljava/lang/String;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;->key()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;->key()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    return p1

    .line 37
    :cond_1
    const/4 p1, 0x0

    .line 38
    return p1
.end method

.method public clone()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;

    .line 6
    .line 7
    new-instance v1, Ljava/util/LinkedList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/util/LinkedList;->clone()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ljava/util/LinkedList;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;

    .line 37
    .line 38
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;->clone()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;

    .line 45
    .line 46
    invoke-virtual {v3, v2}, Ljava/util/LinkedList;->push(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    return-object v0
.end method

.method public contains(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Contains;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Contains;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    .line 12
    .line 13
    return-object p1
.end method

.method public elements()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    .line 2
    .line 3
    return-object v0
.end method

.method public endGroup()Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EndGroup;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EndGroup;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    .line 12
    .line 13
    return-object v0
.end method

.method public equalTo(Ljava/lang/String;F)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 17
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->checkField(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 18
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EqualsTo;

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EqualsTo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 20
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->checkField(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EqualsTo;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EqualsTo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public equalTo(Ljava/lang/String;J)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 13
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->checkField(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 14
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EqualsTo;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EqualsTo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->checkField(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EqualsTo;

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EqualsTo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->checkField(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EqualsTo;

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EqualsTo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public equalTo(Ljava/lang/String;Ljava/util/Date;)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 21
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->checkField(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 22
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EqualsTo;

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$EqualsTo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 24
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;->key()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    return-object p1
.end method

.method public greaterThan(Ljava/lang/String;F)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->checkField(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$GreaterThan;

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$GreaterThan;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public greaterThan(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->checkField(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$GreaterThan;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$GreaterThan;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public greaterThan(Ljava/lang/String;J)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->checkField(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$GreaterThan;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$GreaterThan;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public greaterThan(Ljava/lang/String;Ljava/util/Date;)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 13
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->checkField(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 14
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$GreaterThan;

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$GreaterThan;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public lessThan(Ljava/lang/String;F)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$LessThan;

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$LessThan;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public lessThan(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->checkField(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$LessThan;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$LessThan;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public lessThan(Ljava/lang/String;J)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$LessThan;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$LessThan;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public lessThan(Ljava/lang/String;Ljava/util/Date;)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$LessThan;

    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$LessThan;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    return-object p1
.end method

.method public or()Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Or;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Or;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    .line 12
    .line 13
    return-object v0
.end method

.method public orderBy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OrderBy;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OrderBy;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    .line 12
    .line 13
    return-object p1
.end method
