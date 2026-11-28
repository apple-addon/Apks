.class public final Lk0/d$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final synthetic a:Lk0/d$a;

.field public static final b:Lk0/d$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lk0/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lk0/d$a;->a:Lk0/d$a;

    .line 7
    .line 8
    new-instance v0, Lk0/d$b;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, Lk0/d$b;-><init>(I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lk0/d$a;->b:Lk0/d$b;

    .line 15
    .line 16
    return-void
.end method
