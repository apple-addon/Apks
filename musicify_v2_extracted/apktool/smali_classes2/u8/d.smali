.class public final Lu8/d;
.super Lu8/a;
.source "MusicApp"


# instance fields
.field public final b:Ly8/b;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lu8/d;-><init>(Ly8/b;)V

    return-void
.end method

.method public constructor <init>(Ly8/b;)V
    .locals 1

    .line 2
    sget-object v0, Lu8/a$a;->FREE_STORAGE:Lu8/a$a;

    invoke-direct {p0, v0}, Lu8/a;-><init>(Lu8/a$a;)V

    iput-object p1, p0, Lu8/d;->b:Ly8/b;

    return-void
.end method
