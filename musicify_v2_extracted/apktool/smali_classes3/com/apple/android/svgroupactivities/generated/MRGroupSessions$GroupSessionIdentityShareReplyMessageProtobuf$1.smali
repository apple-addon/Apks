.class Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$1;
.super Lcom/google/protobuf/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/c<",
        "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public parsePartialFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;-><init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)V

    return-object p0
.end method

.method public bridge synthetic parsePartialFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$1;->parsePartialFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    move-result-object p0

    return-object p0
.end method
