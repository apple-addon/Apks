.class public final Lqd/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final g:Ljava/util/TimeZone;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Lud/o;

.field public final b:Lud/s;

.field public final c:LAd/n;

.field public final d:Ljava/text/DateFormat;

.field public final e:Ljava/util/Locale;

.field public final f:Lcom/fasterxml/jackson/core/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "UTC"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lqd/a;->g:Ljava/util/TimeZone;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lud/o;Lud/s;LAd/n;Ljava/text/DateFormat;Ljava/util/Locale;Lcom/fasterxml/jackson/core/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqd/a;->a:Lud/o;

    .line 5
    .line 6
    iput-object p2, p0, Lqd/a;->b:Lud/s;

    .line 7
    .line 8
    iput-object p3, p0, Lqd/a;->c:LAd/n;

    .line 9
    .line 10
    iput-object p4, p0, Lqd/a;->d:Ljava/text/DateFormat;

    .line 11
    .line 12
    iput-object p5, p0, Lqd/a;->e:Ljava/util/Locale;

    .line 13
    .line 14
    iput-object p6, p0, Lqd/a;->f:Lcom/fasterxml/jackson/core/a;

    .line 15
    .line 16
    return-void
.end method
