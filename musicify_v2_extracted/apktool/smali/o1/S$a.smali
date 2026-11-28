.class public final Lo1/S$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo1/S;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Lo1/E;

.field public final b:Z

.field public final c:Z


# direct methods
.method public constructor <init>(Lo1/E;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/S$a;->a:Lo1/E;

    .line 5
    .line 6
    iput-boolean p2, p0, Lo1/S$a;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lo1/S$a;->c:Z

    .line 9
    .line 10
    return-void
.end method
