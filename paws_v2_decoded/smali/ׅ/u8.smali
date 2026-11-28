.class public final Lׅ/u8;
.super Landroid/database/ContentObserver;
.source "_"


# instance fields
.field public final synthetic В:Lׅ/w8;


# direct methods
.method public constructor <init>(Lׅ/w8;Lׅ/v8;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/u8;->В:Lׅ/w8;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChange(ZLandroid/net/Uri;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/u8;->В:Lׅ/w8;

    .line 2
    .line 3
    const-string p2, "content observer scan"

    .line 4
    .line 5
    invoke-static {p1, p2}, Lׅ/w8;->В(Lׅ/w8;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
