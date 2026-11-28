.class public final Lvj/e$a;
.super Lvj/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lvj/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final b:Lvj/e$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lvj/e$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lvj/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lvj/e$a;->b:Lvj/e$a;

    .line 7
    .line 8
    return-void
.end method
