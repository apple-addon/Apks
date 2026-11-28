.class public final Lpd/i$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lmd/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lpd/i;->a(Ljava/lang/Class;)Lmd/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lmd/b<",
        "Lpd/h;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/Class;


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lpd/i$a;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lpd/h;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lpd/i$a;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lpd/h;->i(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Lpd/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lpd/i$a;->a(Lpd/h;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
