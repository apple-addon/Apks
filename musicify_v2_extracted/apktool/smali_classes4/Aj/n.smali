.class public abstract LAj/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LAj/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAj/n$a;,
        LAj/n$b;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAj/n;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LPi/e;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LAj/f$a;->a(LAj/f;LPi/e;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LAj/n;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
