.class final Lorg/greenrobot/essentials/collections/LongHashSet$Entry;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/greenrobot/essentials/collections/LongHashSet;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Entry"
.end annotation


# instance fields
.field final key:J

.field next:Lorg/greenrobot/essentials/collections/LongHashSet$Entry;


# direct methods
.method public constructor <init>(JLorg/greenrobot/essentials/collections/LongHashSet$Entry;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;->key:J

    .line 5
    .line 6
    iput-object p3, p0, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    .line 7
    .line 8
    return-void
.end method
