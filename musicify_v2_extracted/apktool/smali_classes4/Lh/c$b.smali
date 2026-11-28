.class public final LLh/c$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LLh/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:[Lzk/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lzk/b<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:[Lzk/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lzk/b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic c:LLh/c;


# direct methods
.method public constructor <init>(LLh/c;[Lzk/b;[Lzk/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lzk/b<",
            "-TT;>;[",
            "Lzk/b<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LLh/c$b;->c:LLh/c;

    .line 5
    .line 6
    iput-object p2, p0, LLh/c$b;->a:[Lzk/b;

    .line 7
    .line 8
    iput-object p3, p0, LLh/c$b;->b:[Lzk/b;

    .line 9
    .line 10
    return-void
.end method
