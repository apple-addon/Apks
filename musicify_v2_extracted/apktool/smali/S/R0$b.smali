.class public final LS/R0$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS/R0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final synthetic a:LS/R0$b;

.field public static final b:LS/R0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LS/R0$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LS/R0$b;->a:LS/R0$b;

    .line 7
    .line 8
    new-instance v0, LS/R0$a;

    .line 9
    .line 10
    invoke-direct {v0}, LS/R0$a;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LS/R0$b;->b:LS/R0$a;

    .line 14
    .line 15
    return-void
.end method
