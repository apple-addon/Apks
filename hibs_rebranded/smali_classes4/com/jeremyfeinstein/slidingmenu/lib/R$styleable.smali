.class public final Lcom/jeremyfeinstein/slidingmenu/lib/R$styleable;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/jeremyfeinstein/slidingmenu/lib/R;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "styleable"
.end annotation


# static fields
.field public static final SlidingMenu:[I

.field public static final SlidingMenu_behindOffset:I = 0x0

.field public static final SlidingMenu_behindScrollScale:I = 0x1

.field public static final SlidingMenu_behindWidth:I = 0x2

.field public static final SlidingMenu_fadeDegree:I = 0x3

.field public static final SlidingMenu_fadeEnabled:I = 0x4

.field public static final SlidingMenu_mode:I = 0x5

.field public static final SlidingMenu_selectorDrawable:I = 0x6

.field public static final SlidingMenu_selectorEnabled:I = 0x7

.field public static final SlidingMenu_shadowDrawable:I = 0x8

.field public static final SlidingMenu_shadowWidth:I = 0x9

.field public static final SlidingMenu_touchModeAbove:I = 0xa

.field public static final SlidingMenu_touchModeBehind:I = 0xb

.field public static final SlidingMenu_viewAbove:I = 0xc

.field public static final SlidingMenu_viewBehind:I = 0xd


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const/16 v0, 0xe

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, Lcom/jeremyfeinstein/slidingmenu/lib/R$styleable;->SlidingMenu:[I

    return-void

    :array_0
    .array-data 4
        0x7f04007c
        0x7f04007d
        0x7f04007e
        0x7f040205
        0x7f040206
        0x7f04039f
        0x7f040437
        0x7f040438
        0x7f04043c
        0x7f04043e
        0x7f040531
        0x7f040532
        0x7f04055e
        0x7f04055f
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
