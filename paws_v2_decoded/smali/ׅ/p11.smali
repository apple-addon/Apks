.class public final Lׅ/p11;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final В:Lcom/maxmpz/audioplayer/scanner/TagReader;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/gk1;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    new-instance v0, Lcom/maxmpz/audioplayer/scanner/TagReader;

    .line 9
    .line 10
    invoke-direct {v0, p1, p2}, Lcom/maxmpz/audioplayer/scanner/TagReader;-><init>(Landroid/content/Context;Lׅ/gk1;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/p11;->В:Lcom/maxmpz/audioplayer/scanner/TagReader;

    .line 14
    .line 15
    return-void
.end method
