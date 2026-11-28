.class public final LAj/g$a;
.super LAj/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final b:LAj/g$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LAj/g$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LAj/g;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LAj/g$a;->b:LAj/g$a;

    .line 8
    .line 9
    return-void
.end method
