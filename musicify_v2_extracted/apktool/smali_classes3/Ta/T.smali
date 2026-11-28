.class public final LTa/T;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LTa/T$a;
    }
.end annotation


# static fields
.field public static final a:Lz0/E1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LSa/e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LSa/e;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/E1;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, LTa/T;->a:Lz0/E1;

    .line 13
    .line 14
    return-void
.end method
