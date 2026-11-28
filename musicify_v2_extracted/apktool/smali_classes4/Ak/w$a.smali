.class public final LAk/w$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LAk/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAk/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LAk/h<",
        "Ljk/F;",
        "Ljava/util/Optional<",
        "TT;>;>;"
    }
.end annotation

.annotation build Lorg/codehaus/mojo/animal_sniffer/IgnoreJRERequirement;
.end annotation


# instance fields
.field public final a:LAk/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAk/h<",
            "Ljk/F;",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LAk/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/h<",
            "Ljk/F;",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAk/w$a;->a:LAk/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final convert(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljk/F;

    .line 2
    .line 3
    iget-object p0, p0, LAk/w$a;->a:LAk/h;

    .line 4
    .line 5
    invoke-interface {p0, p1}, LAk/h;->convert(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Ljava/util/Optional;->ofNullable(Ljava/lang/Object;)Ljava/util/Optional;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
