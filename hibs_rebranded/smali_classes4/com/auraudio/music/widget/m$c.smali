.class public Lcom/auraudio/music/widget/m$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/widget/m;->M(JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;)Lh3/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh3/f<",
        "TT;",
        "LZ2/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lcom/auraudio/music/smartplayer/xmodule/Xid;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Landroid/widget/ImageView;

.field public final synthetic f:Lcom/auraudio/music/widget/m;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/m;JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/m$c;->f:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/auraudio/music/widget/m$c;->a:J

    .line 4
    .line 5
    iput-object p4, p0, Lcom/auraudio/music/widget/m$c;->b:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    iput-object p5, p0, Lcom/auraudio/music/widget/m$c;->c:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p6, p0, Lcom/auraudio/music/widget/m$c;->d:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p7, p0, Lcom/auraudio/music/widget/m$c;->e:Landroid/widget/ImageView;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a(LZ2/b;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ2/b;",
            "TT;",
            "Lcom/bumptech/glide/request/target/m<",
            "LZ2/b;",
            ">;ZZ)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m$c;->f:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/auraudio/music/widget/m$c;->a:J

    .line 4
    .line 5
    iget-object v3, p0, Lcom/auraudio/music/widget/m$c;->b:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    iget-object v4, p0, Lcom/auraudio/music/widget/m$c;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v5, p0, Lcom/auraudio/music/widget/m$c;->d:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v6, p0, Lcom/auraudio/music/widget/m$c;->e:Landroid/widget/ImageView;

    .line 12
    .line 13
    invoke-static/range {v0 .. v6}, Lcom/auraudio/music/widget/m;->D(Lcom/auraudio/music/widget/m;JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    xor-int/lit8 p1, p1, 0x1

    .line 18
    .line 19
    return p1
.end method

.method public onException(Ljava/lang/Exception;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Exception;",
            "TT;",
            "Lcom/bumptech/glide/request/target/m<",
            "LZ2/b;",
            ">;Z)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m$c;->f:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/auraudio/music/widget/m$c;->a:J

    .line 4
    .line 5
    iget-object v3, p0, Lcom/auraudio/music/widget/m$c;->b:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    iget-object v4, p0, Lcom/auraudio/music/widget/m$c;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v5, p0, Lcom/auraudio/music/widget/m$c;->d:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v6, p0, Lcom/auraudio/music/widget/m$c;->e:Landroid/widget/ImageView;

    .line 12
    .line 13
    invoke-static/range {v0 .. v6}, Lcom/auraudio/music/widget/m;->D(Lcom/auraudio/music/widget/m;JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    xor-int/lit8 p1, p1, 0x1

    .line 18
    .line 19
    return p1
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 0

    .line 1
    check-cast p1, LZ2/b;

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/widget/m$c;->a(LZ2/b;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;ZZ)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
