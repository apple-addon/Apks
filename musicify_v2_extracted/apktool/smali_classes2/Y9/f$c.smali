.class public final LY9/f$c;
.super Ljava/lang/RuntimeException;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY9/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY9/f$c$a;
    }
.end annotation


# instance fields
.field public final a:LY9/f$c$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, LY9/f$c$a;->Unknown:LY9/f$c$a;

    .line 2
    invoke-direct {p0, v0}, LY9/f$c;-><init>(LY9/f$c$a;)V

    return-void
.end method

.method public constructor <init>(LY9/f$c$a;)V
    .locals 1

    const-string v0, "subType"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 4
    iput-object p1, p0, LY9/f$c;->a:LY9/f$c$a;

    return-void
.end method
