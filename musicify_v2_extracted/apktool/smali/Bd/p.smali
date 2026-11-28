.class public final LBd/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final transient a:LBd/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LBd/j<",
            "LAd/b;",
            "Lod/r;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LBd/j;

    .line 5
    .line 6
    const/16 v1, 0x14

    .line 7
    .line 8
    const/16 v2, 0xc8

    .line 9
    .line 10
    invoke-direct {v0, v1, v2}, LBd/j;-><init>(II)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LBd/p;->a:LBd/j;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public readResolve()Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, LBd/p;

    .line 2
    .line 3
    invoke-direct {p0}, LBd/p;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
