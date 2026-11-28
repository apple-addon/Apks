.class public abstract Lׅ/ua0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final INSTANCE:Lׅ/eb0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/ta0;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lׅ/eb0;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 11
    .line 12
    return-void
.end method
