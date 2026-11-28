.class public Lcom/auraudio/music/smartplayer/event/ScanEvent;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final FROM_MAIN_ACTIVITY:I = 0x1

.field public static final FROM_REMOTE:I = 0x0

.field public static final FROM_SCANPOINT_ACTIVITY:I = 0x2

.field public static final SCAN_CANCEL:I = 0x1

.field public static final SCAN_END:I = 0x2

.field public static final SCAN_START:I


# instance fields
.field public mComeFrom:I

.field public mScanType:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/smartplayer/event/ScanEvent;->mScanType:I

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/smartplayer/event/ScanEvent;->mComeFrom:I

    .line 7
    .line 8
    return-void
.end method
