.class public interface abstract LC3/j;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LC3/Q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LC3/Q;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LC3/j;->a:LC3/Q;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public abstract createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)LC3/S;
.end method

.method public abstract elapsedRealtime()J
.end method
