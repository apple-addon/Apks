.class public LOc/g$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LOc/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LOc/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LOc/s<",
        "Ljava/io/File;",
        "TData;>;"
    }
.end annotation


# instance fields
.field public final a:LOc/g$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOc/g$d<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LOc/g$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LOc/g$d<",
            "TData;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LOc/g$a;->a:LOc/g$d;

    .line 5
    .line 6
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
            "Ljava/io/File;",
            "TData;>;"
        }
    .end annotation

    .line 1
    new-instance p1, LOc/g;

    .line 2
    .line 3
    iget-object p0, p0, LOc/g$a;->a:LOc/g$d;

    .line 4
    .line 5
    invoke-direct {p1, p0}, LOc/g;-><init>(LOc/g$d;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method
