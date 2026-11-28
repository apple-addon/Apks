.class public final Lvj/n$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lvj/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final synthetic a:Lvj/n$a;

.field public static final b:Lvj/o;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lvj/n$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lvj/n$a;->a:Lvj/n$a;

    .line 7
    .line 8
    new-instance v0, Lvj/o;

    .line 9
    .line 10
    sget-object v1, Lvj/g$a;->a:Lvj/g$a;

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lvj/o;-><init>(Lvj/g$a;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lvj/n$a;->b:Lvj/o;

    .line 16
    .line 17
    return-void
.end method
