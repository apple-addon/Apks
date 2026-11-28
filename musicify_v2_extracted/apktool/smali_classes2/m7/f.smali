.class public final Lm7/f;
.super Lm7/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm7/f$a;,
        Lm7/f$b;
    }
.end annotation


# static fields
.field public static final synthetic k:I


# instance fields
.field public final i:I

.field public final j:I


# direct methods
.method public constructor <init>(ZIIII)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p2, p3, p1, v0}, Lm7/c;-><init>(IIZZ)V

    .line 3
    .line 4
    .line 5
    iput p4, p0, Lm7/f;->i:I

    .line 6
    .line 7
    iput p5, p0, Lm7/f;->j:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final b()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/utils/ExtensionsKt;->o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget p0, p0, Lm7/f;->i:I

    .line 8
    .line 9
    return p0

    .line 10
    :cond_0
    iget p0, p0, Lm7/c;->b:I

    .line 11
    .line 12
    return p0
.end method
