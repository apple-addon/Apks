.class public final LAa/S0$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/S0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lra/g<",
        "Loa/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LAa/O1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAa/O1<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LAa/O1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAa/O1<",
            "TR;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/S0$c;->a:LAa/O1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/S0$c;->a:LAa/O1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LAa/O1;->a(Loa/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Loa/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LAa/S0$c;->a(Loa/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
