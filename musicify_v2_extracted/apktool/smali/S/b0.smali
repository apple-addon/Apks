.class public final LS/b0;
.super LS/T;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation


# static fields
.field public static final b:LS/b0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LS/b0;

    .line 2
    .line 3
    sget-object v1, LS/T$a;->Clip:LS/T$a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LS/T;-><init>(LS/T$a;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LS/b0;->b:LS/b0;

    .line 9
    .line 10
    return-void
.end method
