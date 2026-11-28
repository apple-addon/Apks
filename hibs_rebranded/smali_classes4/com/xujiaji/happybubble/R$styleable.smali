.class public final Lcom/xujiaji/happybubble/R$styleable;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/xujiaji/happybubble/R;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "styleable"
.end annotation


# static fields
.field public static final BubbleLayout:[I

.field public static final BubbleLayout_bubbleColor:I = 0x0

.field public static final BubbleLayout_bubblePadding:I = 0x1

.field public static final BubbleLayout_bubbleRadius:I = 0x2

.field public static final BubbleLayout_lookAt:I = 0x3

.field public static final BubbleLayout_lookLength:I = 0x4

.field public static final BubbleLayout_lookPosition:I = 0x5

.field public static final BubbleLayout_lookWidth:I = 0x6

.field public static final BubbleLayout_shadowColor:I = 0x7

.field public static final BubbleLayout_shadowRadius:I = 0x8

.field public static final BubbleLayout_shadowX:I = 0x9

.field public static final BubbleLayout_shadowY:I = 0xa


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const/16 v0, 0xb

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, Lcom/xujiaji/happybubble/R$styleable;->BubbleLayout:[I

    return-void

    :array_0
    .array-data 4
        0x7f040098
        0x7f040099
        0x7f04009a
        0x7f040329
        0x7f04032a
        0x7f04032b
        0x7f04032c
        0x7f04043b
        0x7f04043d
        0x7f04043f
        0x7f040440
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
