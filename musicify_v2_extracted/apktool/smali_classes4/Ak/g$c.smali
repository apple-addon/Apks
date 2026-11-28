.class public final LAk/g$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LAk/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAk/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAk/g$c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LAk/e<",
        "TR;",
        "Ljava/util/concurrent/CompletableFuture<",
        "LAk/E<",
        "TR;>;>;>;"
    }
.end annotation

.annotation build Lorg/codehaus/mojo/animal_sniffer/IgnoreJRERequirement;
.end annotation


# instance fields
.field public final a:Ljava/lang/reflect/Type;


# direct methods
.method public constructor <init>(Ljava/lang/reflect/Type;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAk/g$c;->a:Ljava/lang/reflect/Type;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/reflect/Type;
    .locals 0

    .line 1
    iget-object p0, p0, LAk/g$c;->a:Ljava/lang/reflect/Type;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(LAk/v;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p0, LAk/g$b;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LAk/g$b;-><init>(LAk/v;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LAk/g$c$a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LAk/g$c$a;-><init>(LAk/g$b;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, LAk/v;->l0(LAk/f;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method
