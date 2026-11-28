.class public final Lk9/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk9/k$a;,
        Lk9/k$b;
    }
.end annotation


# static fields
.field public static final Companion:Lk9/k$b;


# instance fields
.field public a:Ljava/lang/Double;

.field public b:Ljava/lang/Double;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lk9/k$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lk9/k$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lk9/k;->Companion:Lk9/k$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lk9/k;->a:Ljava/lang/Double;

    .line 6
    .line 7
    iput-object v0, p0, Lk9/k;->b:Ljava/lang/Double;

    .line 8
    .line 9
    return-void
.end method
