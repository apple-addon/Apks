.class public final LR7/h;
.super Lcom/apple/android/music/common/w0;
.source "MusicApp"

# interfaces
.implements LR7/f;


# instance fields
.field public final c:LR7/h$a;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/w0;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LR7/h$a;

    .line 5
    .line 6
    invoke-direct {v0, p1}, LR7/h$a;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LR7/h;->c:LR7/h$a;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, ""

    .line 2
    .line 3
    return-object p0
.end method

.method public final f(I)I
    .locals 0

    .line 1
    const/16 p0, 0x458

    .line 2
    .line 3
    return p0
.end method

.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, LR7/h;->c:LR7/h$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final getViewCount()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, ""

    .line 2
    .line 3
    return-object p0
.end method
