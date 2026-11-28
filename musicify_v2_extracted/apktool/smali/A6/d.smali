.class public final synthetic LA6/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/function/Supplier;


# instance fields
.field public final synthetic a:Lcom/apple/android/medialibrary/library/a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/medialibrary/library/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA6/d;->a:Lcom/apple/android/medialibrary/library/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object p0, p0, LA6/d;->a:Lcom/apple/android/medialibrary/library/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;

    .line 7
    .line 8
    new-instance v1, LA6/i;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v1, p0, v2}, LA6/i;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;-><init>(LG6/a;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method
