.class public final LO/E$a;
.super LO/E;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO/E;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO/E$a$a;
    }
.end annotation


# instance fields
.field public a:LO/E$a$a;

.field public b:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, LO/E$a;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 2
    sget-object p1, LO/E$a$a;->NotInitialized:LO/E$a$a;

    .line 3
    invoke-direct {p0}, LO/E;-><init>()V

    .line 4
    iput-object p1, p0, LO/E$a;->a:LO/E$a$a;

    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, LO/E$a;->b:Z

    return-void
.end method
