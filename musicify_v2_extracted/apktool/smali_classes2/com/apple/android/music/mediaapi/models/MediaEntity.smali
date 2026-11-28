.class public abstract Lcom/apple/android/music/mediaapi/models/MediaEntity;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;
.implements Lcom/apple/android/music/model/ContentTypeAware;


# annotations
.annotation runtime Lbk/e;
.end annotation

.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00d0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u00088\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\'\u0018\u0000 \u00d5\u00012\u00020\u00012\u00020\u0002:\u0002\u00d5\u0001B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004B\u00b5\u0001\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\u0008\u0003\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0000H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010 H\u0016\u00a2\u0006\u0004\u0008#\u0010\"J\u000f\u0010$\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010(\u001a\u00020\'2\u0006\u0010&\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010*\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u0011\u0010.\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008.\u0010-J\u0011\u0010/\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008/\u0010-J\u000f\u00101\u001a\u000200H\u0016\u00a2\u0006\u0004\u00081\u00102J\u000f\u00103\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u00083\u0010-J\u0013\u00105\u001a\u0008\u0012\u0004\u0012\u00020\u000704\u00a2\u0006\u0004\u00085\u00106J\u000f\u00107\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u00087\u0010-J\u0015\u00108\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u000104\u00a2\u0006\u0004\u00088\u00109J\u000f\u0010:\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008:\u0010-J\u000f\u0010;\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008;\u0010-J\u000f\u0010<\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008<\u0010-J\u000f\u0010=\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008=\u0010-J\r\u0010>\u001a\u00020\u0016\u00a2\u0006\u0004\u0008>\u0010+J\u000f\u0010?\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008?\u0010+J\u000f\u0010@\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008@\u0010+J\u000f\u0010B\u001a\u0004\u0018\u00010A\u00a2\u0006\u0004\u0008B\u0010CJ\u001b\u0010E\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020D\u0018\u00010\u000e\u00a2\u0006\u0004\u0008E\u0010FJ\u0015\u0010I\u001a\u00020\u00162\u0006\u0010H\u001a\u00020G\u00a2\u0006\u0004\u0008I\u0010JJ\u0017\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010H\u001a\u00020G\u00a2\u0006\u0004\u0008L\u0010MJ\u0017\u0010O\u001a\u0004\u0018\u00010N2\u0006\u0010H\u001a\u00020G\u00a2\u0006\u0004\u0008O\u0010PJ\u0015\u0010R\u001a\u00020\u00162\u0006\u0010H\u001a\u00020Q\u00a2\u0006\u0004\u0008R\u0010SJ!\u0010U\u001a\u0004\u0018\u00010N2\u0006\u0010H\u001a\u00020Q2\u0008\u0008\u0002\u0010T\u001a\u00020\u0016\u00a2\u0006\u0004\u0008U\u0010VJ\r\u0010W\u001a\u00020\u0016\u00a2\u0006\u0004\u0008W\u0010+J\u0019\u0010X\u001a\u0004\u0018\u00010N2\u0008\u0008\u0002\u0010T\u001a\u00020\u0016\u00a2\u0006\u0004\u0008X\u0010YJ!\u0010[\u001a\u0004\u0018\u00010\u00072\u0006\u0010H\u001a\u00020Q2\u0008\u0008\u0002\u0010Z\u001a\u00020\u0016\u00a2\u0006\u0004\u0008[\u0010\\J!\u0010^\u001a\u0004\u0018\u00010\u00072\u0006\u0010H\u001a\u00020Q2\u0008\u0008\u0002\u0010]\u001a\u00020\u0016\u00a2\u0006\u0004\u0008^\u0010\\J!\u0010a\u001a\u0004\u0018\u00010`2\u0006\u0010H\u001a\u00020Q2\u0008\u0008\u0002\u0010_\u001a\u00020\u0016\u00a2\u0006\u0004\u0008a\u0010bJ\'\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001042\u0006\u0010H\u001a\u00020Q2\u0008\u0008\u0002\u0010c\u001a\u00020\u0016\u00a2\u0006\u0004\u0008d\u0010eJ\u0011\u0010f\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008f\u0010-J\u0011\u0010g\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008g\u0010-J\u000f\u0010h\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008h\u0010-J\r\u0010i\u001a\u00020\u0016\u00a2\u0006\u0004\u0008i\u0010+J\r\u0010j\u001a\u00020\u0016\u00a2\u0006\u0004\u0008j\u0010+J\r\u0010k\u001a\u00020 \u00a2\u0006\u0004\u0008k\u0010lJ\u0011\u0010m\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008m\u0010-J\u000f\u0010n\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008n\u0010+J\u0017\u0010o\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008o\u0010pJ\u000f\u0010q\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008q\u0010+J\u000f\u0010r\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008r\u0010+J\u000f\u0010s\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008s\u0010+J\u000f\u0010t\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008t\u0010%J\u000f\u0010u\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008u\u0010-J\u0019\u0010w\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\u00070\u000e\u00a2\u0006\u0004\u0008w\u0010FJ\u001a\u0010y\u001a\u00020\u00162\u0008\u0010x\u001a\u0004\u0018\u00010DH\u0096\u0002\u00a2\u0006\u0004\u0008y\u0010zJ\u000f\u0010{\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008{\u0010%J\u001e\u0010\u007f\u001a\u0004\u0018\u00010~2\n\u0008\u0002\u0010}\u001a\u0004\u0018\u00010|H\u0016\u00a2\u0006\u0005\u0008\u007f\u0010\u0080\u0001J%\u0010\u007f\u001a\u0004\u0018\u00010~2\u0008\u0010}\u001a\u0004\u0018\u00010|2\u0007\u0010\u0081\u0001\u001a\u00020\u0016H&\u00a2\u0006\u0005\u0008\u007f\u0010\u0082\u0001J\u0013\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0007H&\u00a2\u0006\u0005\u0008\u0083\u0001\u0010-J\u0013\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0007H&\u00a2\u0006\u0005\u0008\u0084\u0001\u0010-J\u0011\u0010\u0085\u0001\u001a\u00020\u0016H\u0016\u00a2\u0006\u0005\u0008\u0085\u0001\u0010+J\u0011\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0005\u0008\u0086\u0001\u0010-J8\u0010y\u001a\u00020\u0016*\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0014\u0010x\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0004\u00a2\u0006\u0005\u0008y\u0010\u0087\u0001J\u0013\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0005\u0008\u0088\u0001\u0010-J\u0013\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0005\u0008\u0089\u0001\u0010-J\u001b\u0010\u008b\u0001\u001a\u00020\'2\u0007\u0010\u008a\u0001\u001a\u00020\u0007H\u0016\u00a2\u0006\u0006\u0008\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\'2\u0007\u0010\u008d\u0001\u001a\u00020\u0007H\u0016\u00a2\u0006\u0006\u0008\u008e\u0001\u0010\u008c\u0001J\u000f\u0010\u008f\u0001\u001a\u00020\u0016\u00a2\u0006\u0005\u0008\u008f\u0001\u0010+J\u0014\u0010\u0090\u0001\u001a\u0004\u0018\u00010NH\u0002\u00a2\u0006\u0006\u0008\u0090\u0001\u0010\u0091\u0001J\u0013\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0000H\u0002\u00a2\u0006\u0005\u0008\u0092\u0001\u0010\u001fJ/\u0010\u0098\u0001\u001a\u00020\'2\u0007\u0010\u0093\u0001\u001a\u00020\u00002\u0008\u0010\u0095\u0001\u001a\u00030\u0094\u00012\u0008\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0007\u00a2\u0006\u0006\u0008\u0098\u0001\u0010\u0099\u0001R/\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u001d\n\u0005\u0008\u0008\u0010\u009a\u0001\u0012\u0005\u0008\u009d\u0001\u0010\u0004\u001a\u0005\u0008\u009b\u0001\u0010-\"\u0006\u0008\u009c\u0001\u0010\u008c\u0001R/\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u001d\n\u0005\u0008\t\u0010\u009a\u0001\u0012\u0005\u0008\u00a0\u0001\u0010\u0004\u001a\u0005\u0008\u009e\u0001\u0010-\"\u0006\u0008\u009f\u0001\u0010\u008c\u0001R/\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u001d\n\u0005\u0008\n\u0010\u009a\u0001\u0012\u0005\u0008\u00a3\u0001\u0010\u0004\u001a\u0005\u0008\u00a1\u0001\u0010-\"\u0006\u0008\u00a2\u0001\u0010\u008c\u0001R/\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u001d\n\u0005\u0008\u000b\u0010\u009a\u0001\u0012\u0005\u0008\u00a6\u0001\u0010\u0004\u001a\u0005\u0008\u00a4\u0001\u0010-\"\u0006\u0008\u00a5\u0001\u0010\u008c\u0001R0\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u001e\n\u0005\u0008\r\u0010\u00a7\u0001\u0012\u0005\u0008\u00ac\u0001\u0010\u0004\u001a\u0006\u0008\u00a8\u0001\u0010\u00a9\u0001\"\u0006\u0008\u00aa\u0001\u0010\u00ab\u0001R;\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u001d\n\u0005\u0008\u0010\u0010\u00ad\u0001\u0012\u0005\u0008\u00b1\u0001\u0010\u0004\u001a\u0005\u0008\u00ae\u0001\u0010F\"\u0006\u0008\u00af\u0001\u0010\u00b0\u0001R;\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u001d\n\u0005\u0008\u0011\u0010\u00ad\u0001\u0012\u0005\u0008\u00b4\u0001\u0010\u0004\u001a\u0005\u0008\u00b2\u0001\u0010F\"\u0006\u0008\u00b3\u0001\u0010\u00b0\u0001R0\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e\u00a2\u0006\u001e\n\u0005\u0008\u0013\u0010\u00b5\u0001\u0012\u0005\u0008\u00ba\u0001\u0010\u0004\u001a\u0006\u0008\u00b6\u0001\u0010\u00b7\u0001\"\u0006\u0008\u00b8\u0001\u0010\u00b9\u0001R0\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e\u00a2\u0006\u001e\n\u0005\u0008\u0015\u0010\u00bb\u0001\u0012\u0005\u0008\u00c0\u0001\u0010\u0004\u001a\u0006\u0008\u00bc\u0001\u0010\u00bd\u0001\"\u0006\u0008\u00be\u0001\u0010\u00bf\u0001R0\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e\u00a2\u0006\u001e\n\u0005\u0008\u0017\u0010\u00c1\u0001\u0012\u0005\u0008\u00c6\u0001\u0010\u0004\u001a\u0006\u0008\u00c2\u0001\u0010\u00c3\u0001\"\u0006\u0008\u00c4\u0001\u0010\u00c5\u0001R(\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0005\u0008\u0018\u0010\u00c1\u0001\u001a\u0005\u0008\u0018\u0010\u00c3\u0001\"\u0006\u0008\u00c7\u0001\u0010\u00c5\u0001R(\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0005\u0008\u0019\u0010\u009a\u0001\u001a\u0005\u0008\u00c8\u0001\u0010-\"\u0006\u0008\u00c9\u0001\u0010\u008c\u0001R)\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008\u001a\u0010\u00ca\u0001\u001a\u0006\u0008\u00cb\u0001\u0010\u00cc\u0001\"\u0006\u0008\u00cd\u0001\u0010\u00ce\u0001R)\u0010\u00d0\u0001\u001a\u0005\u0018\u00010\u00cf\u00018\u0016X\u0097\u0004\u00a2\u0006\u0017\n\u0006\u0008\u00d0\u0001\u0010\u00d1\u0001\u0012\u0005\u0008\u00d4\u0001\u0010\u0004\u001a\u0006\u0008\u00d2\u0001\u0010\u00d3\u0001\u00a8\u0006\u00d6\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Ljava/io/Serializable;",
        "Lcom/apple/android/music/model/ContentTypeAware;",
        "<init>",
        "()V",
        "",
        "seen0",
        "",
        "id",
        "type",
        "href",
        "next",
        "Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
        "attributes",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "relationships",
        "views",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "meta",
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "libraryAttributes",
        "",
        "continuousPlayback",
        "isFromLibrary",
        "searchPrefix",
        "associatedMonth",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V",
        "shallowCopy",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "",
        "getPersistentId",
        "()Ljava/lang/Long;",
        "getCollectionPersistentId",
        "getPositionInPlaylist",
        "()I",
        "pid",
        "",
        "setPersistentId",
        "(J)V",
        "isAvailable",
        "()Z",
        "getTitle",
        "()Ljava/lang/String;",
        "getShortName",
        "getUrl",
        "",
        "getImageAspectRatio",
        "()F",
        "getArtworkBGColor",
        "",
        "getArtworkJoeColors",
        "()[Ljava/lang/String;",
        "getImageUrl",
        "getEditorialContent",
        "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getEditorialContentRecommendationId",
        "getUniversalCloudLibraryId",
        "getCloudId",
        "getExplanation",
        "hasGradient",
        "isExplicit",
        "isPublic",
        "Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;",
        "getEditorialCard",
        "()Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;",
        "",
        "getEditorialVideos",
        "()Ljava/util/Map;",
        "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;",
        "flavor",
        "hasEditorialVideo",
        "(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Z",
        "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;",
        "getEditorialVideo",
        "(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "getEditorialVideoPreviewFrameArtwork",
        "(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;",
        "hasEditorialArtwork",
        "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Z",
        "fallbackToImage",
        "getEditorialArtwork",
        "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "hasUber",
        "getUberArtwork",
        "(Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "fallbackToImageUrl",
        "getEditorialArtworkImageUrl",
        "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;",
        "fallbackToArtworkBGColor",
        "getEditorialArtworkBGColor",
        "fallbackToArtworkGradient",
        "Lcom/apple/android/music/mediaapi/models/internals/Gradient;",
        "getEditorialArtworkGradient",
        "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Gradient;",
        "fallbackToArtworkTextGradient",
        "getEditorialArtworkTextGradient",
        "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)[Ljava/lang/String;",
        "getRecommendationId",
        "getKind",
        "getAction",
        "isPopular",
        "isFavorite",
        "playlistItemPersistentId",
        "()J",
        "catalogId",
        "isVideo",
        "shouldMergeRelationship",
        "(Ljava/lang/String;)Z",
        "isSmart",
        "isSmartGenius",
        "isFolder",
        "hashCode",
        "getFetchableArtworkToken",
        "Lcom/apple/android/music/model/ArtworkVariantType;",
        "getAllArtworkTokens",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "getContentType",
        "Landroid/os/Bundle;",
        "extras",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "toCollectionItemView",
        "(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;",
        "shouldMapRelationship",
        "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;",
        "getSubtitle",
        "getDescription",
        "adjustLibrarySource",
        "getEditorialTitle",
        "(Ljava/util/Map;Ljava/util/Map;)Z",
        "getItemUUID",
        "getPositionUUID",
        "itemUUID",
        "setItemUUID",
        "(Ljava/lang/String;)V",
        "positionUUID",
        "setPositionUUID",
        "isUserCreatedPlaylist",
        "getArtwork",
        "()Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "getCatalogContent",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "write$Self",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lek/b;Ldk/e;)V",
        "Ljava/lang/String;",
        "getId",
        "setId",
        "getId$annotations",
        "getType",
        "setType",
        "getType$annotations",
        "getHref",
        "setHref",
        "getHref$annotations",
        "getNext",
        "setNext",
        "getNext$annotations",
        "Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
        "getAttributes",
        "()Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
        "setAttributes",
        "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V",
        "getAttributes$annotations",
        "Ljava/util/Map;",
        "getRelationships",
        "setRelationships",
        "(Ljava/util/Map;)V",
        "getRelationships$annotations",
        "getViews",
        "setViews",
        "getViews$annotations",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "getMeta",
        "()Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "setMeta",
        "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V",
        "getMeta$annotations",
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "getLibraryAttributes",
        "()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "setLibraryAttributes",
        "(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V",
        "getLibraryAttributes$annotations",
        "Ljava/lang/Boolean;",
        "getContinuousPlayback",
        "()Ljava/lang/Boolean;",
        "setContinuousPlayback",
        "(Ljava/lang/Boolean;)V",
        "getContinuousPlayback$annotations",
        "setFromLibrary",
        "getSearchPrefix",
        "setSearchPrefix",
        "Ljava/lang/Integer;",
        "getAssociatedMonth",
        "()Ljava/lang/Integer;",
        "setAssociatedMonth",
        "(Ljava/lang/Integer;)V",
        "Lcom/apple/android/music/model/SocialProfileStatus;",
        "socialProfileFollowStatus",
        "Lcom/apple/android/music/model/SocialProfileStatus;",
        "getSocialProfileFollowStatus",
        "()Lcom/apple/android/music/model/SocialProfileStatus;",
        "getSocialProfileFollowStatus$annotations",
        "Companion",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final $cachedSerializer$delegate:Lai/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lai/k<",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;

.field private static final DEFAULT_IMAGE_ASPECT_RATIO:F = 1.0f

.field public static final KEY_ARTIST_ID:Ljava/lang/String; = "KEY_ARTIST_ID"

.field public static final KEY_COLLECTION_ID:Ljava/lang/String; = "KEY_COLLECTION_ID"

.field public static final KEY_CONTAINER_ID:Ljava/lang/String; = "KEY_CONTAINER_ID"

.field public static final KEY_PERSISTENT_ID:Ljava/lang/String; = "KEY_PERSISTENT_ID"

.field public static final KEY_RECOMMENDATION_ID:Ljava/lang/String; = "KEY_RECOMMENDATION_ID"

.field public static final POPULARITY_THRESHOLD:F = 0.7f


# instance fields
.field private associatedMonth:Ljava/lang/Integer;

.field private attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

.field private continuousPlayback:Ljava/lang/Boolean;

.field private href:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private isFromLibrary:Ljava/lang/Boolean;

.field private libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

.field private meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

.field private next:Ljava/lang/String;

.field private relationships:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ">;"
        }
    .end annotation
.end field

.field private searchPrefix:Ljava/lang/String;

.field private final socialProfileFollowStatus:Lcom/apple/android/music/model/SocialProfileStatus;

.field private type:Ljava/lang/String;

.field private views:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->Companion:Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;

    .line 8
    .line 9
    sget-object v0, Lai/m;->PUBLICATION:Lai/m;

    .line 10
    .line 11
    new-instance v1, LSa/h;

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    invoke-direct {v1, v2}, LSa/h;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->$cachedSerializer$delegate:Lai/k;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->socialProfileFollowStatus:Lcom/apple/android/music/model/SocialProfileStatus;

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V
    .locals 2

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->id:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->id:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->type:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->type:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->href:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->href:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->next:Ljava/lang/String;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->next:Ljava/lang/String;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->relationships:Ljava/util/Map;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->relationships:Ljava/util/Map;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->views:Ljava/util/Map;

    goto :goto_6

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->views:Ljava/util/Map;

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    goto :goto_7

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    goto :goto_8

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    :goto_8
    and-int/lit16 p2, p1, 0x200

    if-nez p2, :cond_9

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->continuousPlayback:Ljava/lang/Boolean;

    goto :goto_9

    :cond_9
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->continuousPlayback:Ljava/lang/Boolean;

    :goto_9
    and-int/lit16 p2, p1, 0x400

    if-nez p2, :cond_a

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary:Ljava/lang/Boolean;

    goto :goto_a

    :cond_a
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary:Ljava/lang/Boolean;

    :goto_a
    and-int/lit16 p2, p1, 0x800

    if-nez p2, :cond_b

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->searchPrefix:Ljava/lang/String;

    goto :goto_b

    :cond_b
    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->searchPrefix:Ljava/lang/String;

    :goto_b
    and-int/lit16 p1, p1, 0x1000

    if-nez p1, :cond_c

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->associatedMonth:Ljava/lang/Integer;

    goto :goto_c

    :cond_c
    move-object/from16 p1, p14

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->associatedMonth:Ljava/lang/Integer;

    .line 4
    :goto_c
    sget-object p1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->socialProfileFollowStatus:Lcom/apple/android/music/model/SocialProfileStatus;

    return-void
.end method

.method private static final _init_$_anonymous_()Lbk/c;
    .locals 3

    .line 1
    new-instance v0, Lbk/f;

    .line 2
    .line 3
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 4
    .line 5
    const-class v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    new-array v2, v2, [Ljava/lang/annotation/Annotation;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, Lbk/f;-><init>(Lvi/d;[Ljava/lang/annotation/Annotation;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public static synthetic a()Lbk/c;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->_init_$_anonymous_()Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$get$cachedSerializer$delegate$cp()Lai/k;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->$cachedSerializer$delegate:Lai/k;

    .line 2
    .line 3
    return-object v0
.end method

.method private final getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object v0

    .line 13
    :cond_1
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCatalogContent()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_2

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 20
    .line 21
    if-eqz p0, :cond_2

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_2
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method

.method public static synthetic getAttributes$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final getCatalogContent()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHasCatalog()Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    const/4 v1, 0x0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->relationships:Ljava/util/Map;

    .line 21
    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    const-string v0, "catalog"

    .line 25
    .line 26
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 31
    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_1
    return-object v1
.end method

.method public static synthetic getContinuousPlayback$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getEditorialArtwork$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: getEditorialArtwork"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public static synthetic getEditorialArtworkBGColor$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkBGColor(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: getEditorialArtworkBGColor"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public static synthetic getEditorialArtworkGradient$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/Gradient;
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkGradient(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: getEditorialArtworkGradient"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public static synthetic getEditorialArtworkImageUrl$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: getEditorialArtworkImageUrl"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public static synthetic getEditorialArtworkTextGradient$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)[Ljava/lang/String;
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkTextGradient(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: getEditorialArtworkTextGradient"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public static synthetic getHref$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getLibraryAttributes$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getMeta$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getNext$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getRelationships$annotations()V
    .locals 0
    .annotation runtime Lbk/h;
        with = Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic getSocialProfileFollowStatus$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getUberArtwork$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 0

    .line 1
    if-nez p3, :cond_1

    .line 2
    .line 3
    and-int/lit8 p2, p2, 0x1

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUberArtwork(Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: getUberArtwork"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public static synthetic getViews$annotations()V
    .locals 0
    .annotation runtime Lbk/h;
        with = Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    if-nez p3, :cond_1

    .line 2
    .line 3
    and-int/lit8 p2, p2, 0x1

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: toCollectionItemView"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public static final synthetic write$Self(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lek/b;Ldk/e;)V
    .locals 3

    .line 1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->id:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->id:Ljava/lang/String;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->type:Ljava/lang/String;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    :goto_1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->type:Ljava/lang/String;

    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->href:Ljava/lang/String;

    .line 47
    .line 48
    if-eqz v0, :cond_5

    .line 49
    .line 50
    :goto_2
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->href:Ljava/lang/String;

    .line 53
    .line 54
    const/4 v2, 0x2

    .line 55
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_6

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->next:Ljava/lang/String;

    .line 66
    .line 67
    if-eqz v0, :cond_7

    .line 68
    .line 69
    :goto_3
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 70
    .line 71
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->next:Ljava/lang/String;

    .line 72
    .line 73
    const/4 v2, 0x3

    .line 74
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_8

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 85
    .line 86
    if-eqz v0, :cond_9

    .line 87
    .line 88
    :goto_4
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Attributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Attributes$$serializer;

    .line 89
    .line 90
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 91
    .line 92
    const/4 v2, 0x4

    .line 93
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_a

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->relationships:Ljava/util/Map;

    .line 104
    .line 105
    if-eqz v0, :cond_b

    .line 106
    .line 107
    :goto_5
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;

    .line 108
    .line 109
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->relationships:Ljava/util/Map;

    .line 110
    .line 111
    const/4 v2, 0x5

    .line 112
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_c

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->views:Ljava/util/Map;

    .line 123
    .line 124
    if-eqz v0, :cond_d

    .line 125
    .line 126
    :goto_6
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;

    .line 127
    .line 128
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->views:Ljava/util/Map;

    .line 129
    .line 130
    const/4 v2, 0x6

    .line 131
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_e

    .line 139
    .line 140
    goto :goto_7

    .line 141
    :cond_e
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 142
    .line 143
    if-eqz v0, :cond_f

    .line 144
    .line 145
    :goto_7
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

    .line 146
    .line 147
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 148
    .line 149
    const/4 v2, 0x7

    .line 150
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_10

    .line 158
    .line 159
    goto :goto_8

    .line 160
    :cond_10
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 161
    .line 162
    if-eqz v0, :cond_11

    .line 163
    .line 164
    :goto_8
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;

    .line 165
    .line 166
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 167
    .line 168
    const/16 v2, 0x8

    .line 169
    .line 170
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_12

    .line 178
    .line 179
    goto :goto_9

    .line 180
    :cond_12
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->continuousPlayback:Ljava/lang/Boolean;

    .line 181
    .line 182
    if-eqz v0, :cond_13

    .line 183
    .line 184
    :goto_9
    sget-object v0, Lfk/h;->a:Lfk/h;

    .line 185
    .line 186
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->continuousPlayback:Ljava/lang/Boolean;

    .line 187
    .line 188
    const/16 v2, 0x9

    .line 189
    .line 190
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    :cond_13
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-eqz v0, :cond_14

    .line 198
    .line 199
    goto :goto_a

    .line 200
    :cond_14
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary:Ljava/lang/Boolean;

    .line 201
    .line 202
    if-eqz v0, :cond_15

    .line 203
    .line 204
    :goto_a
    sget-object v0, Lfk/h;->a:Lfk/h;

    .line 205
    .line 206
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary:Ljava/lang/Boolean;

    .line 207
    .line 208
    const/16 v2, 0xa

    .line 209
    .line 210
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    :cond_15
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-eqz v0, :cond_16

    .line 218
    .line 219
    goto :goto_b

    .line 220
    :cond_16
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->searchPrefix:Ljava/lang/String;

    .line 221
    .line 222
    if-eqz v0, :cond_17

    .line 223
    .line 224
    :goto_b
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 225
    .line 226
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->searchPrefix:Ljava/lang/String;

    .line 227
    .line 228
    const/16 v2, 0xb

    .line 229
    .line 230
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    :cond_17
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-eqz v0, :cond_18

    .line 238
    .line 239
    goto :goto_c

    .line 240
    :cond_18
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->associatedMonth:Ljava/lang/Integer;

    .line 241
    .line 242
    if-eqz v0, :cond_19

    .line 243
    .line 244
    :goto_c
    sget-object v0, Lfk/J;->a:Lfk/J;

    .line 245
    .line 246
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->associatedMonth:Ljava/lang/Integer;

    .line 247
    .line 248
    const/16 v1, 0xc

    .line 249
    .line 250
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    :cond_19
    return-void
.end method


# virtual methods
.method public adjustLibrarySource()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public catalogId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    if-ne p0, p1, :cond_0

    goto/16 :goto_5

    .line 1
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    const/4 v1, 0x0

    if-eqz v0, :cond_8

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->id:Ljava/lang/String;

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_1

    goto/16 :goto_6

    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->id:Ljava/lang/String;

    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iget-object v2, p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;->id:Ljava/lang/String;

    .line 3
    invoke-static {v0, v2, v1}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_8

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getLikeState()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_0

    :cond_2
    move-object v0, v2

    :goto_0
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getLikeState()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    goto :goto_1

    :cond_3
    move-object v3, v2

    :goto_1
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_2

    :cond_4
    move-object v0, v2

    :goto_2
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    if-eqz v3, :cond_5

    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    goto :goto_3

    :cond_5
    move-object v3, v2

    :goto_3
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    if-eqz p0, :cond_6

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getFetchableArtworkToken()Ljava/lang/String;

    move-result-object p0

    goto :goto_4

    :cond_6
    move-object p0, v2

    :goto_4
    iget-object p1, p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getFetchableArtworkToken()Ljava/lang/String;

    move-result-object v2

    :cond_7
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_8

    :goto_5
    const/4 p0, 0x1

    return p0

    :cond_8
    :goto_6
    return v1
.end method

.method public final equals(Ljava/util/Map;Ljava/util/Map;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ">;)Z"
        }
    .end annotation

    const/4 p0, 0x1

    if-nez p1, :cond_0

    if-nez p2, :cond_0

    return p0

    :cond_0
    const/4 v0, 0x0

    if-eqz p1, :cond_6

    if-nez p2, :cond_1

    goto :goto_1

    .line 7
    :cond_1
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 8
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 9
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    const/4 v4, 0x0

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v3

    goto :goto_0

    :cond_3
    move-object v3, v4

    :goto_0
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v4

    :cond_4
    invoke-static {v3, v4}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    return v0

    :cond_5
    return p0

    :cond_6
    :goto_1
    return v0
.end method

.method public final getAction()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAction()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getAllArtworkTokens()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/apple/android/music/model/ArtworkVariantType;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object p0

    .line 13
    :cond_1
    :goto_0
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 14
    .line 15
    return-object p0
.end method

.method public final getArtworkBGColor()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final getArtworkJoeColors()[Ljava/lang/String;
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextColor1()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextColor2()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-object v2, v1

    .line 26
    :goto_1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    if-eqz v3, :cond_2

    .line 31
    .line 32
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextColor3()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    move-object v3, v1

    .line 38
    :goto_2
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-eqz p0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextColor4()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    :cond_3
    if-eqz v0, :cond_8

    .line 49
    .line 50
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-nez p0, :cond_4

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_4
    if-eqz v2, :cond_8

    .line 58
    .line 59
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-nez p0, :cond_5

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_5
    if-eqz v3, :cond_8

    .line 67
    .line 68
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    if-nez p0, :cond_6

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_6
    if-eqz v1, :cond_8

    .line 76
    .line 77
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-nez p0, :cond_7

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_7
    filled-new-array {v0, v2, v3, v1}, [Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    return-object p0

    .line 89
    :cond_8
    :goto_3
    const/4 p0, 0x0

    .line 90
    new-array p0, p0, [Ljava/lang/String;

    .line 91
    .line 92
    return-object p0
.end method

.method public final getAssociatedMonth()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->associatedMonth:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCloudId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getCloudId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public getCollectionPersistentId()Ljava/lang/Long;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p0, v1

    .line 12
    :goto_0
    if-eqz p0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getAlbumPersistentId()Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_1
    return-object v1
.end method

.method public abstract getContentType()I
.end method

.method public final getContinuousPlayback()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->continuousPlayback:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract getDescription()Ljava/lang/String;
.end method

.method public final getEditorialArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialArtwork()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->getTitle()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 25
    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-object p1

    .line 30
    :cond_1
    :goto_0
    if-eqz p2, :cond_2

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_2
    const/4 p0, 0x0

    .line 38
    return-object p0
.end method

.method public final getEditorialArtworkBGColor(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final getEditorialArtworkGradient(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Gradient;
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getGradient()Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final getEditorialArtworkTextGradient(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)[Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextGradient()[Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final getEditorialCard()Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getEditorialCard()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v2, v1

    .line 16
    :goto_0
    if-eqz v2, :cond_2

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialCard()Ljava/util/Map;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 25
    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getEditorialCard()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialCard()Ljava/util/Map;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    :cond_2
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 41
    .line 42
    return-object v1
.end method

.method public final getEditorialContent()[Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->relationships:Ljava/util/Map;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "contents"

    .line 6
    .line 7
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public final getEditorialContentRecommendationId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->relationships:Ljava/util/Map;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "contents"

    .line 6
    .line 7
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method

.method public final getEditorialTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialVideo()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getTitle()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return-object p0
.end method

.method public final getEditorialVideoPreviewFrameArtwork(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialVideo()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getTitle()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 25
    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrame()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    return-object p0
.end method

.method public final getEditorialVideos()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialVideo()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object v0

    .line 13
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->relationships:Ljava/util/Map;

    .line 14
    .line 15
    if-eqz p0, :cond_2

    .line 16
    .line 17
    const-string v0, "albums"

    .line 18
    .line 19
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 24
    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 42
    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialVideo()Ljava/util/Map;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_2
    const/4 p0, 0x0

    .line 51
    return-object p0
.end method

.method public final getExplanation()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getReason()Lcom/apple/android/music/mediaapi/models/internals/Reason;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Reason;->getStringForDisplay()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final getFetchableArtworkToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getFetchableArtworkToken()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getHref()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->href:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getImageAspectRatio()F
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiResourceProvider()Ls9/b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-interface {p0}, Ls9/b;->c()F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/high16 p0, 0x3f800000    # 1.0f

    .line 15
    .line 16
    return p0
.end method

.method public final getImageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public getItemUUID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p0, v1

    .line 12
    :goto_0
    if-eqz p0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getItemUUID()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_1
    return-object v1
.end method

.method public getKind()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlayParams()Lcom/apple/android/music/mediaapi/models/internals/PlayParams;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlayParams;->getKind()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-object v0

    .line 19
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->type:Ljava/lang/String;

    .line 20
    .line 21
    return-object p0
.end method

.method public final getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNext()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->next:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPersistentId()Ljava/lang/Long;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPersistentId()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public getPositionInPlaylist()I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPositionInPlaylist()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_1
    const/4 p0, -0x1

    .line 19
    return p0
.end method

.method public getPositionUUID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p0, v1

    .line 12
    :goto_0
    if-eqz p0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPositionUUID()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_1
    return-object v1
.end method

.method public getRecommendationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final getRelationships()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->relationships:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchPrefix()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->searchPrefix:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShortName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getShortName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->socialProfileFollowStatus:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract getSubtitle()Ljava/lang/String;
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUberArtwork(Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getUber()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object v0

    .line 13
    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_2
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public final getUniversalCloudLibraryId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getUniversalCloudId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getUrl()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getViews()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->views:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hasEditorialArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Z
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialArtwork()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->getTitle()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public final hasEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Z
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialVideo()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getTitle()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public final hasGradient()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDisplay()Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Display;->getDecorations()[Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const-string v0, "gradient"

    .line 18
    .line 19
    invoke-static {p0, v0}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
.end method

.method public final hasUber()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getUber()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    if-eqz p0, :cond_1

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_1
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->id:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getLikeState()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v1, v2

    .line 18
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object v3, v2

    .line 32
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 33
    .line 34
    if-eqz p0, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getFetchableArtworkToken()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    :cond_2
    filled-new-array {v0, v1, v3, v2}, [Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {p0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    return p0
.end method

.method public isAvailable()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, v2

    .line 12
    :goto_0
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isAvailable()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-object v0, v2

    .line 24
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOffers()Ljava/util/Map;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move-object v1, v2

    .line 34
    :goto_2
    const/4 v3, 0x0

    .line 35
    if-nez v1, :cond_5

    .line 36
    .line 37
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 38
    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlayParams()Lcom/apple/android/music/mediaapi/models/internals/PlayParams;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    goto :goto_3

    .line 46
    :cond_3
    move-object v1, v2

    .line 47
    :goto_3
    if-nez v1, :cond_5

    .line 48
    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    return p0

    .line 56
    :cond_4
    return v3

    .line 57
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 58
    .line 59
    if-eqz v1, :cond_6

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOffers()Ljava/util/Map;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-eqz v1, :cond_6

    .line 66
    .line 67
    const-string v4, "subscription"

    .line 68
    .line 69
    invoke-interface {v1, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    goto :goto_4

    .line 74
    :cond_6
    move v1, v3

    .line 75
    :goto_4
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 76
    .line 77
    if-eqz p0, :cond_7

    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlayParams()Lcom/apple/android/music/mediaapi/models/internals/PlayParams;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    :cond_7
    const/4 p0, 0x1

    .line 84
    if-eqz v2, :cond_8

    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_8
    if-eqz v1, :cond_9

    .line 88
    .line 89
    :goto_5
    move v1, p0

    .line 90
    goto :goto_6

    .line 91
    :cond_9
    move v1, v3

    .line 92
    :goto_6
    if-nez v0, :cond_a

    .line 93
    .line 94
    return v1

    .line 95
    :cond_a
    if-eqz v1, :cond_b

    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_b

    .line 102
    .line 103
    return p0

    .line 104
    :cond_b
    return v3
.end method

.method public isExplicit()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getContentRating()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const-string v0, "explicit"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final isFavorite()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getLikeState()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    const/4 v1, 0x2

    .line 11
    if-ne p0, v1, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    return v0
.end method

.method public isFolder()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isFolder()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_1
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final isFromLibrary()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isPopular()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_1

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPopularity()Ljava/lang/Float;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    :goto_0
    const v1, 0x3f333333    # 0.7f

    .line 21
    .line 22
    .line 23
    cmpl-float p0, p0, v1

    .line 24
    .line 25
    if-ltz p0, :cond_1

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_1
    return v0
.end method

.method public isPublic()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isPublic()Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne p0, v1, :cond_0

    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    return v0
.end method

.method public isSmart()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmart()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_1
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public isSmartGenius()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmartGenius()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_1
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final isUserCreatedPlaylist()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    const/4 v0, 0x0

    .line 12
    if-eqz p0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCanRemoveItems()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    const/4 v1, 0x1

    .line 19
    if-ne p0, v1, :cond_1

    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    return v0
.end method

.method public isVideo()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final playlistItemPersistentId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPlaylistItemPersistentId()Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    return-wide v0

    .line 24
    :cond_1
    const-wide/16 v0, 0x0

    .line 25
    .line 26
    return-wide v0
.end method

.method public final setAssociatedMonth(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->associatedMonth:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public final setAttributes(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    return-void
.end method

.method public final setContinuousPlayback(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->continuousPlayback:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public final setFromLibrary(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public final setHref(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->href:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setItemUUID(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "itemUUID"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 11
    .line 12
    const-wide/16 v1, 0x0

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 18
    .line 19
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 20
    .line 21
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p0, 0x0

    .line 29
    :goto_0
    if-eqz p0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->setItemUUID(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_2
    return-void
.end method

.method public final setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    return-void
.end method

.method public final setMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    return-void
.end method

.method public final setNext(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->next:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPersistentId(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 6
    .line 7
    invoke-direct {v0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;-><init>(J)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setPersistentId(J)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public setPositionUUID(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "positionUUID"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 11
    .line 12
    const-wide/16 v1, 0x0

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 18
    .line 19
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 20
    .line 21
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p0, 0x0

    .line 29
    :goto_0
    if-eqz p0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->setPositionUUID(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_2
    return-void
.end method

.method public final setRelationships(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->relationships:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public final setSearchPrefix(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->searchPrefix:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setViews(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->views:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public shallowCopy()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lvi/d;->f()Ljava/util/Collection;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ljava/lang/Iterable;

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    move-object v4, v2

    .line 24
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-eqz v5, :cond_4

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    move-object v6, v5

    .line 35
    check-cast v6, Lvi/g;

    .line 36
    .line 37
    invoke-interface {v6}, Lvi/c;->getParameters()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    check-cast v6, Ljava/lang/Iterable;

    .line 42
    .line 43
    instance-of v7, v6, Ljava/util/Collection;

    .line 44
    .line 45
    if-eqz v7, :cond_0

    .line 46
    .line 47
    move-object v7, v6

    .line 48
    check-cast v7, Ljava/util/Collection;

    .line 49
    .line 50
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    if-eqz v7, :cond_0

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    :cond_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    if-eqz v7, :cond_2

    .line 66
    .line 67
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    check-cast v7, Lvi/k;

    .line 72
    .line 73
    invoke-interface {v7}, Lvi/k;->l()Z

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    if-nez v7, :cond_1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    :goto_1
    if-eqz v3, :cond_3

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_3
    const/4 v3, 0x1

    .line 84
    move-object v4, v5

    .line 85
    goto :goto_0

    .line 86
    :cond_4
    if-nez v3, :cond_5

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_5
    move-object v2, v4

    .line 90
    :goto_2
    check-cast v2, Lvi/g;

    .line 91
    .line 92
    if-eqz v2, :cond_6

    .line 93
    .line 94
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 95
    .line 96
    invoke-interface {v2, v0}, Lvi/c;->callBy(Ljava/util/Map;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 101
    .line 102
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->id:Ljava/lang/String;

    .line 103
    .line 104
    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->id:Ljava/lang/String;

    .line 105
    .line 106
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->type:Ljava/lang/String;

    .line 107
    .line 108
    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->type:Ljava/lang/String;

    .line 109
    .line 110
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->href:Ljava/lang/String;

    .line 111
    .line 112
    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->href:Ljava/lang/String;

    .line 113
    .line 114
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->next:Ljava/lang/String;

    .line 115
    .line 116
    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->next:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 119
    .line 120
    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 121
    .line 122
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->relationships:Ljava/util/Map;

    .line 123
    .line 124
    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->relationships:Ljava/util/Map;

    .line 125
    .line 126
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->views:Ljava/util/Map;

    .line 127
    .line 128
    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->views:Ljava/util/Map;

    .line 129
    .line 130
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 131
    .line 132
    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 133
    .line 134
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 135
    .line 136
    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->libraryAttributes:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 137
    .line 138
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->continuousPlayback:Ljava/lang/Boolean;

    .line 139
    .line 140
    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->continuousPlayback:Ljava/lang/Boolean;

    .line 141
    .line 142
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary:Ljava/lang/Boolean;

    .line 143
    .line 144
    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary:Ljava/lang/Boolean;

    .line 145
    .line 146
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->searchPrefix:Ljava/lang/String;

    .line 147
    .line 148
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->searchPrefix:Ljava/lang/String;

    .line 149
    .line 150
    return-object v0

    .line 151
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 152
    .line 153
    new-instance v1, Ljava/lang/StringBuilder;

    .line 154
    .line 155
    const-string v2, "Class should have a single no-arg constructor: "

    .line 156
    .line 157
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw p0
.end method

.method public shouldMergeRelationship(Ljava/lang/String;)Z
    .locals 0

    .line 1
    const-string p0, "type"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method public toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    return-object p0
.end method

.method public abstract toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;
.end method
