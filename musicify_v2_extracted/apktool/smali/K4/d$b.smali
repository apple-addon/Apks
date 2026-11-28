.class public LK4/d$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK4/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK4/d$b$a;
    }
.end annotation


# instance fields
.field public final a:LK4/d$b$a;

.field public b:LK4/d$e;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LK4/d$b$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LK4/d$b$a;-><init>(LK4/d$b;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LK4/d$b;->a:LK4/d$b$a;

    .line 10
    .line 11
    return-void
.end method
