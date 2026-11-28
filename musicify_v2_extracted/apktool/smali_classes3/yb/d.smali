.class public final Lyb/d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lyb/d$a;
    }
.end annotation


# instance fields
.field public a:Lyb/b;

.field public b:Ljava/util/LinkedHashMap;

.field public c:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lyb/d$a;->None:Lyb/d$a;

    .line 5
    .line 6
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lyb/d;->b:Ljava/util/LinkedHashMap;

    .line 12
    .line 13
    return-void
.end method
