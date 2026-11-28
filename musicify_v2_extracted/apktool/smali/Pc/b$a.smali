.class public final LPc/b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LOc/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LPc/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LOc/s<",
        "LOc/j;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LOc/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOc/q<",
            "LOc/j;",
            "LOc/j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LOc/q;

    .line 5
    .line 6
    invoke-direct {v0}, LOc/q;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LPc/b$a;->a:LOc/q;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final c(LOc/v;)LOc/r;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LOc/v;",
            ")",
            "LOc/r<",
            "LOc/j;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, LPc/b;

    .line 2
    .line 3
    iget-object p0, p0, LPc/b$a;->a:LOc/q;

    .line 4
    .line 5
    invoke-direct {p1, p0}, LPc/b;-><init>(LOc/q;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method
