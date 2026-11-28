.class public final Lb1/g$b;
.super Lb1/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb1/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final c:Lb1/g$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb1/g$b;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Lb1/g;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lb1/g$b;->c:Lb1/g$b;

    .line 8
    .line 9
    return-void
.end method
