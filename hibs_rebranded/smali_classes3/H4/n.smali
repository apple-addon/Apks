.class public LH4/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f:Ljava/lang/String; = "Phone"

.field public static final g:Ljava/lang/String; = "Sound Box"

.field public static final h:Ljava/lang/String; = "Computer"

.field public static final i:Ljava/lang/String; = "HeadSet"

.field public static final j:Ljava/lang/String; = "Wifi"

.field public static final k:Ljava/lang/String; = "Bt"

.field public static final l:Ljava/lang/String; = "Ble"

.field public static final m:Ljava/lang/String; = "Unknown"

.field public static final n:I = 0x0

.field public static final o:I = 0x1

.field public static final p:I = 0x2

.field public static final q:I = 0x3


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "Phone"

    .line 5
    .line 6
    iput-object v0, p0, LH4/n;->a:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, LH4/n;->b:I

    .line 10
    .line 11
    const-string v0, "Unknown"

    .line 12
    .line 13
    iput-object v0, p0, LH4/n;->c:Ljava/lang/String;

    .line 14
    .line 15
    const-string v0, ""

    .line 16
    .line 17
    iput-object v0, p0, LH4/n;->d:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method
