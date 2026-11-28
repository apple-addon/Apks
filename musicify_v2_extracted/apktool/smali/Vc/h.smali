.class public final LVc/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LIc/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIc/h<",
            "LIc/b;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:LIc/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIc/h<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "com.bumptech.glide.load.resource.gif.GifOptions.DecodeFormat"

    .line 2
    .line 3
    sget-object v1, LIc/b;->DEFAULT:LIc/b;

    .line 4
    .line 5
    invoke-static {v1, v0}, LIc/h;->a(Ljava/lang/Object;Ljava/lang/String;)LIc/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, LVc/h;->a:LIc/h;

    .line 10
    .line 11
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    .line 13
    const-string v1, "com.bumptech.glide.load.resource.gif.GifOptions.DisableAnimation"

    .line 14
    .line 15
    invoke-static {v0, v1}, LIc/h;->a(Ljava/lang/Object;Ljava/lang/String;)LIc/h;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, LVc/h;->b:LIc/h;

    .line 20
    .line 21
    return-void
.end method
