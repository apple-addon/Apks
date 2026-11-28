.class public final Landroidx/paging/N$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/paging/N;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LZj/c;

.field public final b:Landroidx/paging/N;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/N<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LT4/b0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/paging/N$a;->a:LZj/c;

    .line 9
    .line 10
    new-instance v0, Landroidx/paging/N;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Landroidx/paging/N;-><init>(LT4/b0;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Landroidx/paging/N$a;->b:Landroidx/paging/N;

    .line 16
    .line 17
    return-void
.end method
