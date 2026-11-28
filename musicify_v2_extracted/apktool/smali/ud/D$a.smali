.class public final Lud/D$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lud/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lud/D;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:LAd/n;

.field public final b:LAd/m;


# direct methods
.method public constructor <init>(LAd/n;LAd/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lud/D$a;->a:LAd/n;

    .line 5
    .line 6
    iput-object p2, p0, Lud/D$a;->b:LAd/m;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final J(Ljava/lang/reflect/Type;)Lod/g;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lud/D$a;->a:LAd/n;

    .line 3
    .line 4
    iget-object p0, p0, Lud/D$a;->b:LAd/m;

    .line 5
    .line 6
    invoke-virtual {v1, v0, p1, p0}, LAd/n;->b(LAd/c;Ljava/lang/reflect/Type;LAd/m;)Lod/g;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
