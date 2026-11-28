.class public Lׅ/bq0;
.super Lׅ/p01;
.source "_"


# instance fields
.field public final synthetic H:Lׅ/kq0;


# direct methods
.method public constructor <init>(Lׅ/kq0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/bq0;->H:Lׅ/kq0;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lׅ/p01;-><init>(Lׅ/kq0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public o()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/aq0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/bq0;->H:Lׅ/kq0;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lׅ/aq0;-><init>(Lׅ/bq0;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lׅ/p01;->X:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/service/media/MediaBrowserService;->onCreate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
