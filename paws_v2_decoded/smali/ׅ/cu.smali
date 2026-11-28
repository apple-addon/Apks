.class public final Lׅ/cu;
.super Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;
.source "_"


# instance fields
.field public final x:Lׅ/ul0;


# direct methods
.method public constructor <init>(Lׅ/ul0;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-direct {p0, v0, v0, v1, v2}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;-><init>(ZZZ[Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lׅ/cu;->x:Lׅ/ul0;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public endDirectory(Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/cu;->x:Lׅ/ul0;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public fileFound(Ljava/lang/String;IIIJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p2, p0, Lׅ/cu;->x:Lׅ/ul0;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lׅ/ul0;->О(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public startDirectory(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p2, p0, Lׅ/cu;->x:Lׅ/ul0;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lׅ/ul0;->О(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1
.end method
