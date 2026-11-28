.class public final Li1/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Li1/C;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li1/F$a;
    }
.end annotation


# instance fields
.field public a:LS1/r;

.field public b:LKi/n;

.field public c:Z

.field public final d:Li1/F$b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Li1/F$b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Li1/F$b;-><init>(Li1/F;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Li1/F;->d:Li1/F$b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final p1()Li1/F$b;
    .locals 0

    .line 1
    iget-object p0, p0, Li1/F;->d:Li1/F$b;

    .line 2
    .line 3
    return-object p0
.end method
