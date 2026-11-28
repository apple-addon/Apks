.class public final LA0/c;
.super Lde/f;
.source "MusicApp"


# instance fields
.field public final b:LA0/h;

.field public final c:LA0/h;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lde/f;-><init>(I)V

    .line 3
    .line 4
    .line 5
    new-instance v0, LA0/h;

    .line 6
    .line 7
    invoke-direct {v0}, LA0/h;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LA0/c;->b:LA0/h;

    .line 11
    .line 12
    new-instance v0, LA0/h;

    .line 13
    .line 14
    invoke-direct {v0}, LA0/h;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LA0/c;->c:LA0/h;

    .line 18
    .line 19
    return-void
.end method
