.class public final LFj/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LFj/i;
.implements LFj/c;


# static fields
.field public static final a:LFj/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LFj/d;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LFj/d;->a:LFj/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final bridge synthetic a(I)LFj/i;
    .locals 0

    .line 1
    sget-object p0, LFj/d;->a:LFj/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final bridge synthetic b(I)LFj/i;
    .locals 0

    .line 1
    sget-object p0, LFj/d;->a:LFj/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 0

    .line 1
    sget-object p0, Lbi/w;->a:Lbi/w;

    .line 2
    .line 3
    return-object p0
.end method
