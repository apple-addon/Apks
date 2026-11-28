.class public final LF/b$a;
.super LF/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LF/e<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final synthetic d:LF/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/b<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LF/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LF/b$a;->d:LF/b;

    .line 2
    .line 3
    iget p1, p1, LF/b;->c:I

    .line 4
    .line 5
    invoke-direct {p0, p1}, LF/e;-><init>(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(I)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LF/b$a;->d:LF/b;

    .line 2
    .line 3
    iget-object p0, p0, LF/b;->b:[Ljava/lang/Object;

    .line 4
    .line 5
    aget-object p0, p0, p1

    .line 6
    .line 7
    return-object p0
.end method

.method public final b(I)V
    .locals 0

    .line 1
    iget-object p0, p0, LF/b$a;->d:LF/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LF/b;->d(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method
