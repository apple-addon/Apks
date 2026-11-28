.class public final Lcom/airbnb/epoxy/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/epoxy/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Iterable<",
        "Lcom/airbnb/epoxy/J;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LF/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/u<",
            "Lcom/airbnb/epoxy/J;",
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
    new-instance v0, LF/u;

    .line 5
    .line 6
    invoke-direct {v0}, LF/u;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/airbnb/epoxy/h;->a:LF/u;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/airbnb/epoxy/J;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/airbnb/epoxy/h$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/airbnb/epoxy/h$a;-><init>(Lcom/airbnb/epoxy/h;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
