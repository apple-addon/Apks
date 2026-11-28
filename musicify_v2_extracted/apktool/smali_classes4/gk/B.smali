.class public abstract Lgk/B;
.super Lgk/l;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
    with = Lgk/C;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lgk/B$a;
    }
.end annotation


# static fields
.field public static final Companion:Lgk/B$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lgk/B$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lgk/B$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lgk/B;->Companion:Lgk/B$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgk/l;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract d()Ljava/lang/String;
.end method

.method public abstract f()Z
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lgk/B;->d()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
