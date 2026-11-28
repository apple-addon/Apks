.class public final LJ4/e$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:[B

.field public final b:Landroid/net/Uri;

.field public final c:LZf/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZf/q<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/net/Uri;LZf/q;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, LJ4/e$a;->a:[B

    .line 7
    iput-object p1, p0, LJ4/e$a;->b:Landroid/net/Uri;

    .line 8
    iput-object p2, p0, LJ4/e$a;->c:LZf/q;

    return-void
.end method

.method public constructor <init>(Lz3/y;LZf/q;)V
    .locals 1

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iget-object v0, p1, Lz3/y;->k:[B

    iput-object v0, p0, LJ4/e$a;->a:[B

    .line 11
    iget-object p1, p1, Lz3/y;->n:Landroid/net/Uri;

    iput-object p1, p0, LJ4/e$a;->b:Landroid/net/Uri;

    .line 12
    iput-object p2, p0, LJ4/e$a;->c:LZf/q;

    return-void
.end method

.method public constructor <init>([BLZf/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LJ4/e$a;->a:[B

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, LJ4/e$a;->b:Landroid/net/Uri;

    .line 4
    iput-object p2, p0, LJ4/e$a;->c:LZf/q;

    return-void
.end method
