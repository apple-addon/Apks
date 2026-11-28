.class public final LS0/i$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS0/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final synthetic a:LS0/i$b;

.field public static final b:Ljava/lang/String; = "[field-name]"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final c:I = 0x1

.field public static final d:I = 0x2

.field public static final e:I = 0x3

.field public static final f:I = 0x4

.field public static final g:I = 0x5

.field public static final h:I = 0x1

.field public static final i:I = 0x2

.field public static final j:I = 0x3

.field public static final k:I = 0x4

.field public static final l:I = 0x5
    .annotation build Lf/X;
        value = 0x15
    .end annotation
.end field

.field public static final m:I = 0x6
    .annotation build Lf/X;
        value = 0x15
    .end annotation
.end field

.field public static final n:Ljava/lang/String; = "[value-unspecified]"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LS0/i$b;

    .line 2
    .line 3
    invoke-direct {v0}, LS0/i$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LS0/i$b;->a:LS0/i$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
