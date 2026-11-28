.class public final Lcom/apple/android/music/library/LibraryDetailsViewModel;
.super Lcom/apple/android/music/library/LibrarySortOptionsViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library/LibraryDetailsViewModel$a;,
        Lcom/apple/android/music/library/LibraryDetailsViewModel$b;,
        Lcom/apple/android/music/library/LibraryDetailsViewModel$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c8\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010 \n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u00082\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008;\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010%\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u0000 \u00eb\u00022\u00020\u0001:\u0004\u00ec\u0002\u00ed\u0002B/\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001b\u0010\u000e\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001d\u0010$\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0010\u00a2\u0006\u0004\u0008$\u0010%J\u0015\u0010(\u001a\u00020\u00122\u0006\u0010\'\u001a\u00020&\u00a2\u0006\u0004\u0008(\u0010)J\u001d\u0010+\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010\'\u001a\u00020&\u00a2\u0006\u0004\u0008+\u0010,J\r\u0010-\u001a\u00020\u0012\u00a2\u0006\u0004\u0008-\u0010\u001bJ\r\u0010.\u001a\u00020\u0012\u00a2\u0006\u0004\u0008.\u0010\u001bJ\u0015\u00100\u001a\u00020\u00122\u0006\u0010/\u001a\u00020&\u00a2\u0006\u0004\u00080\u0010)J\r\u00101\u001a\u00020\u0012\u00a2\u0006\u0004\u00081\u0010\u001bJ\r\u00102\u001a\u00020\u0012\u00a2\u0006\u0004\u00082\u0010\u001bJ\u0015\u00105\u001a\u00020\u00122\u0006\u00104\u001a\u000203\u00a2\u0006\u0004\u00085\u00106J\u000f\u00107\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u00087\u0010\u001bJ-\u0010;\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u001d2\u0016\u0010\u0016\u001a\u000c\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010:09\"\u0004\u0018\u00010:\u00a2\u0006\u0004\u0008;\u0010<J\u0015\u0010;\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u001d\u00a2\u0006\u0004\u0008;\u0010=J\u001f\u0010?\u001a\u00020\u00122\u0006\u0010>\u001a\u00020&2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\u0008?\u0010@J\u0015\u0010B\u001a\u00020&2\u0006\u0010A\u001a\u00020\u001d\u00a2\u0006\u0004\u0008B\u0010CJ\r\u0010D\u001a\u00020\u0012\u00a2\u0006\u0004\u0008D\u0010\u001bJ\r\u0010E\u001a\u00020&\u00a2\u0006\u0004\u0008E\u0010FJ\u0015\u0010H\u001a\u00020\u001d2\u0006\u0010G\u001a\u00020!\u00a2\u0006\u0004\u0008H\u0010IJ\u000f\u0010J\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008J\u0010\u001bJ\u000f\u0010L\u001a\u0004\u0018\u00010K\u00a2\u0006\u0004\u0008L\u0010MJ\r\u0010N\u001a\u00020\u0012\u00a2\u0006\u0004\u0008N\u0010\u001bJ\r\u0010O\u001a\u00020\u0012\u00a2\u0006\u0004\u0008O\u0010\u001bJ\r\u0010P\u001a\u00020\u0012\u00a2\u0006\u0004\u0008P\u0010\u001bJ\r\u0010Q\u001a\u00020&\u00a2\u0006\u0004\u0008Q\u0010FJ\u0015\u0010T\u001a\u00020\u00122\u0006\u0010S\u001a\u00020R\u00a2\u0006\u0004\u0008T\u0010UJ\u000f\u0010W\u001a\u0004\u0018\u00010V\u00a2\u0006\u0004\u0008W\u0010XJ\u000f\u0010Y\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008Y\u0010\u001bJ\u0011\u0010Z\u001a\u0004\u0018\u00010\u0010H\u0002\u00a2\u0006\u0004\u0008Z\u0010[J\u000f\u0010\\\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\\\u0010\u001bJ\u0017\u0010_\u001a\u00020\u001d2\u0006\u0010^\u001a\u00020]H\u0002\u00a2\u0006\u0004\u0008_\u0010`J\u000f\u0010a\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008a\u0010FJ\u000f\u0010b\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008b\u0010\u001bJ\u0010\u0010_\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0004\u0008_\u0010cJ(\u0010h\u001a\u00020\u00122\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00020e\u0018\u00010d2\u0006\u0010g\u001a\u00020\u001dH\u0082@\u00a2\u0006\u0004\u0008h\u0010iJ\"\u0010l\u001a\u00020\u00122\u0008\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010g\u001a\u00020\u001dH\u0082@\u00a2\u0006\u0004\u0008l\u0010mJ!\u0010n\u001a\u00020\u001d2\u0008\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010g\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008n\u0010oJ!\u0010l\u001a\u00020\u00122\u0008\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010g\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008l\u0010qJ\u0017\u0010s\u001a\u00020&2\u0006\u0010r\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008s\u0010CJ\u0017\u0010u\u001a\u00020\u00122\u0006\u0010t\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008u\u0010)J\u000f\u0010v\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008v\u0010\u001bJ\u000f\u0010w\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008w\u0010\u001bJ\'\u0010z\u001a\u00020\u00122\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00020e\u0018\u00010d2\u0006\u0010y\u001a\u00020xH\u0002\u00a2\u0006\u0004\u0008z\u0010{J\u0011\u0010|\u001a\u0004\u0018\u00010xH\u0002\u00a2\u0006\u0004\u0008|\u0010}J!\u0010~\u001a\u00020\u00122\u0008\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010y\u001a\u00020xH\u0002\u00a2\u0006\u0004\u0008~\u0010\u007fJ$\u0010~\u001a\u00020\u00122\u0008\u0010k\u001a\u0004\u0018\u00010j2\u0008\u0010y\u001a\u0004\u0018\u00010xH\u0002\u00a2\u0006\u0005\u0008~\u0010\u0080\u0001J\u001a\u0010\u0082\u0001\u001a\u00020\u00122\u0007\u0010\u0081\u0001\u001a\u00020\u001dH\u0002\u00a2\u0006\u0005\u0008\u0082\u0001\u0010 JI\u0010\u0086\u0001\u001a\u00020\u00122\u0008\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010r\u001a\u00020\u001d2\u000b\u0008\u0002\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\t\u0008\u0002\u0010\u0084\u0001\u001a\u00020!2\u000b\u0008\u0002\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002\u00a2\u0006\u0006\u0008\u0086\u0001\u0010\u0087\u0001JI\u0010\u0086\u0001\u001a\u00020\u00122\u0008\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010r\u001a\u00020\u001d2\u000b\u0008\u0002\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\t\u0008\u0002\u0010\u0084\u0001\u001a\u00020!2\u000b\u0008\u0002\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002\u00a2\u0006\u0006\u0008\u0086\u0001\u0010\u0088\u0001J(\u0010\u0086\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\u0008\u0010p\u001a\u0004\u0018\u00010eH\u0002\u00a2\u0006\u0006\u0008\u0086\u0001\u0010\u008b\u0001J(\u0010\u0086\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\u0008\u0010k\u001a\u0004\u0018\u00010jH\u0002\u00a2\u0006\u0006\u0008\u0086\u0001\u0010\u008c\u0001J\u001c\u0010\u008d\u0001\u001a\u00020\u00122\u0008\u0010p\u001a\u0004\u0018\u00010eH\u0002\u00a2\u0006\u0006\u0008\u008d\u0001\u0010\u008e\u0001JC\u0010\u008f\u0001\u001a\u00020\u00122\u0008\u0010p\u001a\u0004\u0018\u00010e2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010r\u001a\u00020\u001dH\u0002\u00a2\u0006\u0006\u0008\u008f\u0001\u0010\u0090\u0001JF\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0089\u00012\u0008\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010r\u001a\u00020\u001d2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002\u00a2\u0006\u0006\u0008\u0091\u0001\u0010\u0092\u0001JF\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0089\u00012\u0008\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010r\u001a\u00020\u001d2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002\u00a2\u0006\u0006\u0008\u0091\u0001\u0010\u0093\u0001JQ\u0010\u0095\u0001\u001a\u00020\u00122\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010r\u001a\u00020\u001d2\u0016\u0010p\u001a\u000c\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010e09\"\u0004\u0018\u00010eH\u0002\u00a2\u0006\u0006\u0008\u0095\u0001\u0010\u0096\u0001J_\u0010\u0095\u0001\u001a\u00020\u00122\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010r\u001a\u00020\u001d2$\u0010p\u001a\u0013\u0012\u000f\u0008\u0001\u0012\u000b\u0012\u0004\u0012\u00020V\u0018\u00010\u0097\u000109\"\u000b\u0012\u0004\u0012\u00020V\u0018\u00010\u0097\u0001H\u0002\u00a2\u0006\u0006\u0008\u0095\u0001\u0010\u0098\u0001J\u001e\u0010\u0099\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0002\u00a2\u0006\u0006\u0008\u0099\u0001\u0010\u009a\u0001J\u001e\u0010\u009b\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0002\u00a2\u0006\u0006\u0008\u009b\u0001\u0010\u009a\u0001J.\u0010\u009e\u0001\u001a\u00020\u00122\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010e2\u0006\u0010y\u001a\u00020x2\u0007\u0010\u009d\u0001\u001a\u00020&H\u0002\u00a2\u0006\u0006\u0008\u009e\u0001\u0010\u009f\u0001J\u0011\u0010\u00a0\u0001\u001a\u00020&H\u0002\u00a2\u0006\u0005\u0008\u00a0\u0001\u0010FJ\u0012\u0010\u00a1\u0001\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0005\u0008\u00a1\u0001\u0010cJ\u0011\u0010\u00a2\u0001\u001a\u00020&H\u0002\u00a2\u0006\u0005\u0008\u00a2\u0001\u0010FJ\u0012\u0010\u00a3\u0001\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0005\u0008\u00a3\u0001\u0010cJ\u0011\u0010\u00a4\u0001\u001a\u00020\u0012H\u0002\u00a2\u0006\u0005\u0008\u00a4\u0001\u0010\u001bJ\u001a\u0010\u00a6\u0001\u001a\u00020\u00122\u0007\u0010\u00a5\u0001\u001a\u00020\u0010H\u0002\u00a2\u0006\u0005\u0008\u00a6\u0001\u0010\u0014J\u0011\u0010\u00a7\u0001\u001a\u00020\u0012H\u0002\u00a2\u0006\u0005\u0008\u00a7\u0001\u0010\u001bJ\u0011\u0010\u00a8\u0001\u001a\u00020\u0012H\u0002\u00a2\u0006\u0005\u0008\u00a8\u0001\u0010\u001bJ-\u0010\u00a9\u0001\u001a\u000b\u0012\u0004\u0012\u00020V\u0018\u00010\u0097\u00012\u0008\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010g\u001a\u00020\u001dH\u0002\u00a2\u0006\u0006\u0008\u00a9\u0001\u0010\u00aa\u0001J\u0013\u0010\u00ac\u0001\u001a\u00030\u00ab\u0001H\u0002\u00a2\u0006\u0006\u0008\u00ac\u0001\u0010\u00ad\u0001J\u001f\u0010\u00b0\u0001\u001a\u00030\u00af\u00012\n\u0010\u00ae\u0001\u001a\u0005\u0018\u00010\u00ab\u0001H\u0002\u00a2\u0006\u0006\u0008\u00b0\u0001\u0010\u00b1\u0001J\u0011\u0010\u00b2\u0001\u001a\u00020\u0012H\u0002\u00a2\u0006\u0005\u0008\u00b2\u0001\u0010\u001bJ\u001e\u0010\u00b5\u0001\u001a\u00020&2\n\u0010\u00b4\u0001\u001a\u0005\u0018\u00010\u00b3\u0001H\u0002\u00a2\u0006\u0006\u0008\u00b5\u0001\u0010\u00b6\u0001J\u0011\u0010\u00b7\u0001\u001a\u00020\u0012H\u0002\u00a2\u0006\u0005\u0008\u00b7\u0001\u0010\u001bJ\u0013\u0010\u00b9\u0001\u001a\u00030\u00b8\u0001H\u0002\u00a2\u0006\u0006\u0008\u00b9\u0001\u0010\u00ba\u0001J\u0013\u0010\u00bb\u0001\u001a\u00030\u00b8\u0001H\u0002\u00a2\u0006\u0006\u0008\u00bb\u0001\u0010\u00ba\u0001R\'\u0010\u00bc\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00bc\u0001\u0010\u00bd\u0001\u001a\u0005\u0008\u00bc\u0001\u0010F\"\u0005\u0008\u00be\u0001\u0010)R\'\u0010\u00bf\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00bf\u0001\u0010\u00bd\u0001\u001a\u0005\u0008\u00bf\u0001\u0010F\"\u0005\u0008\u00c0\u0001\u0010)R)\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u0085\u0001\u0010\u00c1\u0001\u001a\u0005\u0008\u00c2\u0001\u0010[\"\u0005\u0008\u00c3\u0001\u0010\u0014R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008a\u0001\u0010\u00c4\u0001R0\u0010\u00c6\u0001\u001a\u0005\u0018\u00010\u0089\u00012\n\u0010\u00c5\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0006@BX\u0086\u000e\u00a2\u0006\u0010\n\u0006\u0008\u00c6\u0001\u0010\u00c4\u0001\u001a\u0006\u0008\u00c7\u0001\u0010\u00c8\u0001R(\u0010\u00c9\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00c9\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00cb\u0001\u0010\u00cc\u0001\"\u0005\u0008\u00cd\u0001\u0010 R)\u0010\u00ce\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00ce\u0001\u0010\u00c1\u0001\u001a\u0005\u0008\u00cf\u0001\u0010[\"\u0005\u0008\u00d0\u0001\u0010\u0014R)\u0010\u00d1\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00d1\u0001\u0010\u00d2\u0001\u001a\u0006\u0008\u00d3\u0001\u0010\u00d4\u0001\"\u0006\u0008\u00d5\u0001\u0010\u00d6\u0001R\u001b\u0010\u00d7\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d7\u0001\u0010\u00c1\u0001R)\u0010\u00d8\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00d8\u0001\u0010\u00d2\u0001\u001a\u0006\u0008\u00d9\u0001\u0010\u00d4\u0001\"\u0006\u0008\u00da\u0001\u0010\u00d6\u0001R)\u0010\u00db\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00db\u0001\u0010\u00d2\u0001\u001a\u0006\u0008\u00dc\u0001\u0010\u00d4\u0001\"\u0006\u0008\u00dd\u0001\u0010\u00d6\u0001R/\u0010\u00de\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u001e\n\u0006\u0008\u00de\u0001\u0010\u00ca\u0001\u0012\u0005\u0008\u00e1\u0001\u0010\u001b\u001a\u0006\u0008\u00df\u0001\u0010\u00cc\u0001\"\u0005\u0008\u00e0\u0001\u0010 R\'\u0010\u00e2\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00e2\u0001\u0010\u00bd\u0001\u001a\u0005\u0008\u00e2\u0001\u0010F\"\u0005\u0008\u00e3\u0001\u0010)R\u0019\u0010\u00e4\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00e4\u0001\u0010\u00bd\u0001R\u001b\u0010\u00e5\u0001\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00e5\u0001\u0010\u00e6\u0001R\u0019\u0010\u00e7\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00e7\u0001\u0010\u00bd\u0001R\'\u0010\u00e8\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00e8\u0001\u0010\u00bd\u0001\u001a\u0005\u0008\u00e8\u0001\u0010F\"\u0005\u0008\u00e9\u0001\u0010)R\u0019\u0010\u00ea\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ea\u0001\u0010\u00bd\u0001R\u001c\u0010\u00ec\u0001\u001a\u0005\u0018\u00010\u00eb\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ec\u0001\u0010\u00ed\u0001R\u0018\u0010\u00ef\u0001\u001a\u00030\u00ee\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00ef\u0001\u0010\u00f0\u0001R(\u0010\u00f1\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00f1\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00f2\u0001\u0010\u00cc\u0001\"\u0005\u0008\u00f3\u0001\u0010 R(\u0010\u00f4\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00f4\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00f5\u0001\u0010\u00cc\u0001\"\u0005\u0008\u00f6\u0001\u0010 R(\u0010\u00f7\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00f7\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00f8\u0001\u0010\u00cc\u0001\"\u0005\u0008\u00f9\u0001\u0010 R\'\u0010\u00fa\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00fa\u0001\u0010\u00bd\u0001\u001a\u0005\u0008\u00fa\u0001\u0010F\"\u0005\u0008\u00fb\u0001\u0010)R)\u0010\u00fc\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00fc\u0001\u0010\u00c1\u0001\u001a\u0005\u0008\u00fd\u0001\u0010[\"\u0005\u0008\u00fe\u0001\u0010\u0014R(\u0010\u00ff\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00ff\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u0080\u0002\u0010\u00cc\u0001\"\u0005\u0008\u0081\u0002\u0010 R\u001b\u0010\u0082\u0002\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0082\u0002\u0010\u0083\u0002R!\u0010\u0084\u0002\u001a\u0008\u0012\u0004\u0012\u00020&0\u000b8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u0084\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u0086\u0002\u0010\u000fR!\u0010\u0087\u0002\u001a\u0008\u0012\u0004\u0012\u00020&0\u000b8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u0087\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u0087\u0002\u0010\u000fR!\u0010\u0088\u0002\u001a\u0008\u0012\u0004\u0012\u00020&0\u000b8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u0088\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u0089\u0002\u0010\u000fR!\u0010\u008a\u0002\u001a\u0008\u0012\u0004\u0012\u00020&0\u000b8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u008a\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u008b\u0002\u0010\u000fR.\u0010\u008c\u0002\u001a\u0008\u0012\u0004\u0012\u00020&0\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u008c\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u008d\u0002\u0010\u000f\"\u0006\u0008\u008e\u0002\u0010\u008f\u0002R.\u0010\u0090\u0002\u001a\u0008\u0012\u0004\u0012\u00020&0\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u0090\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u0091\u0002\u0010\u000f\"\u0006\u0008\u0092\u0002\u0010\u008f\u0002R\u001f\u0010\u0093\u0002\u001a\u0008\u0012\u0004\u0012\u00020&0\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0093\u0002\u0010\u0085\u0002R.\u0010\u0094\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u0094\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u0095\u0002\u0010\u000f\"\u0006\u0008\u0096\u0002\u0010\u008f\u0002R.\u0010\u0097\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u0097\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u0098\u0002\u0010\u000f\"\u0006\u0008\u0099\u0002\u0010\u008f\u0002R.\u0010\u009a\u0002\u001a\u0008\u0012\u0004\u0012\u00020&0\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u009a\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u009a\u0002\u0010\u000f\"\u0006\u0008\u009b\u0002\u0010\u008f\u0002R!\u0010\u009c\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000b8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u009c\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u009d\u0002\u0010\u000fR!\u0010\u009e\u0002\u001a\u0008\u0012\u0004\u0012\u00020&0\u000b8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u009e\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u009f\u0002\u0010\u000fR!\u0010\u00a0\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000b8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u00a0\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u00a1\u0002\u0010\u000fR!\u0010\u00a2\u0002\u001a\u0008\u0012\u0004\u0012\u00020&0\u000b8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u00a2\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u00a3\u0002\u0010\u000fR!\u0010\u00a4\u0002\u001a\u0008\u0012\u0004\u0012\u00020&0\u000b8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u00a4\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u00a5\u0002\u0010\u000fR!\u0010\u00a6\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u001d0\u000b8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u00a6\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u00a7\u0002\u0010\u000fR,\u0010\u00a8\u0002\u001a\u0013\u0012\u000f\u0012\r\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u0001\u0018\u00010\u000c0\u000b8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u00a8\u0002\u0010\u0085\u0002\u001a\u0005\u0008\u00a9\u0002\u0010\u000fR\u001c\u0010\u00ab\u0002\u001a\u0005\u0018\u00010\u00aa\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ab\u0002\u0010\u00ac\u0002R\u0019\u0010\u00b5\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b5\u0001\u0010\u00bd\u0001R*\u0010\u00ad\u0002\u001a\u00020\u001d2\u0007\u0010\u00c5\u0001\u001a\u00020\u001d8\u0006@BX\u0086\u000e\u00a2\u0006\u0010\n\u0006\u0008\u00ad\u0002\u0010\u00ca\u0001\u001a\u0006\u0008\u00ae\u0002\u0010\u00cc\u0001R0\u0010\u00b0\u0002\u001a\u0005\u0018\u00010\u00af\u00022\n\u0010\u00c5\u0001\u001a\u0005\u0018\u00010\u00af\u00028\u0006@BX\u0086\u000e\u00a2\u0006\u0010\n\u0006\u0008\u00b0\u0002\u0010\u00b1\u0002\u001a\u0006\u0008\u00b2\u0002\u0010\u00b3\u0002R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0011\u0010\u00c1\u0001R\u001b\u0010\u00b4\u0002\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b4\u0002\u0010\u00b5\u0002R\'\u0010\u00b6\u0002\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c0\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b6\u0002\u0010\u0085\u0002R\u001c\u0010\u00b8\u0002\u001a\u0005\u0018\u00010\u00b7\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b8\u0002\u0010\u00b9\u0002R\u001c\u0010\u00ba\u0002\u001a\u0005\u0018\u00010\u00b7\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ba\u0002\u0010\u00b9\u0002R/\u0010\u00bd\u0002\u001a\u001a\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020!\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u00bc\u00020\u00bb\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00bd\u0002\u0010\u00be\u0002R\u001c\u0010\u00bf\u0002\u001a\u0005\u0018\u00010\u00b7\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00bf\u0002\u0010\u00b9\u0002R\u001c\u0010\u00c0\u0002\u001a\u0005\u0018\u00010\u00b7\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00c0\u0002\u0010\u00b9\u0002R\'\u0010\u00c1\u0002\u001a\u00020&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00c1\u0002\u0010\u00bd\u0001\u001a\u0005\u0008\u00c2\u0002\u0010F\"\u0005\u0008\u00c3\u0002\u0010)R\u0018\u0010\u00c5\u0002\u001a\u00030\u00c4\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c5\u0002\u0010\u00c6\u0002R\u0018\u0010\u00c7\u0002\u001a\u00030\u00c4\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c7\u0002\u0010\u00c6\u0002R\'\u0010\u00c8\u0002\u001a\u00020&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00c8\u0002\u0010\u00bd\u0001\u001a\u0005\u0008\u00c8\u0002\u0010F\"\u0005\u0008\u00c9\u0002\u0010)R\u001b\u0010\u00ca\u0002\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ca\u0002\u0010\u00e6\u0001R$\u0010\u00cc\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00cb\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00cc\u0002\u0010\u00cd\u0002R\u0015\u0010\u00cf\u0002\u001a\u00030\u00ab\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u00ce\u0002\u0010\u00ad\u0001R\u0013\u0010\u00d0\u0002\u001a\u00020&8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00d0\u0002\u0010FR\u0014\u0010S\u001a\u00030\u00d1\u00028F\u00a2\u0006\u0008\u001a\u0006\u0008\u00d2\u0002\u0010\u00d3\u0002R\u0015\u0010\u00d7\u0002\u001a\u00030\u00d4\u00028F\u00a2\u0006\u0008\u001a\u0006\u0008\u00d5\u0002\u0010\u00d6\u0002R\u0013\u0010\u00d9\u0002\u001a\u00020\u00108F\u00a2\u0006\u0007\u001a\u0005\u0008\u00d8\u0002\u0010[R\u0013\u0010\u00db\u0002\u001a\u00020\u00108F\u00a2\u0006\u0007\u001a\u0005\u0008\u00da\u0002\u0010[R\u001e\u0010\u00df\u0002\u001a\t\u0012\u0005\u0012\u00030\u00dc\u00020d8BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00dd\u0002\u0010\u00de\u0002R\u001e\u0010\u00e3\u0002\u001a\t\u0012\u0004\u0012\u0002030\u00e0\u00028BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00e1\u0002\u0010\u00e2\u0002R\u0016\u0010\u00e4\u0002\u001a\u00020&8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00e4\u0002\u0010FR\u001a\u0010\u00e8\u0002\u001a\u0005\u0018\u00010\u00e5\u00028BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00e6\u0002\u0010\u00e7\u0002R\u0016\u0010\u00ea\u0002\u001a\u00020\u00108BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00e9\u0002\u0010[\u00a8\u0006\u00ee\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/library/LibraryDetailsViewModel;",
        "Lcom/apple/android/music/library/LibrarySortOptionsViewModel;",
        "Lcom/apple/android/music/viewmodel/a;",
        "activityLevelAttributesReaderInterface",
        "playerLevelAttributesReaderInterface",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "<init>",
        "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/common/T0;",
        "Lcom/apple/android/music/search/Search2PageResultsViewModel$d;",
        "getSearchResultsPageLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "",
        "searchWordFilter",
        "",
        "setSearchWordFilter",
        "(Ljava/lang/String;)V",
        "Landroid/os/Bundle;",
        "args",
        "updateDownloadMusicMode",
        "(Landroid/os/Bundle;)V",
        "init",
        "loadData",
        "()V",
        "onNetworkChange",
        "",
        "error",
        "showError",
        "(I)V",
        "",
        "newCurrentPlayingPersistentIdId",
        "newCurrentPlayingId",
        "updateCurrentPlayingItem",
        "(JLjava/lang/String;)V",
        "",
        "isPlaying",
        "updateCurrentPlayingItemState",
        "(Z)V",
        "pos",
        "updateAdapterAtPos",
        "(IZ)V",
        "reinitializeLibrary",
        "onStart",
        "connectivity",
        "setConnectivity",
        "setRefreshLayoutState",
        "onDownloadedLibraryStateChanged",
        "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
        "event",
        "onUpdateLibraryEvent",
        "(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V",
        "onCleared",
        "id",
        "",
        "",
        "getString",
        "(I[Ljava/lang/Object;)Ljava/lang/String;",
        "(I)Ljava/lang/String;",
        "isVisibleToUser",
        "setUserVisibleHint",
        "(ZLandroid/os/Bundle;)V",
        "position",
        "isSubHeaderPosition",
        "(I)Z",
        "resetSearch",
        "isShowSearchViewInList",
        "()Z",
        "persistentID",
        "getIndex",
        "(J)I",
        "reloadFromCloudServiceEvent",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "getSeeMoreCollectionItemView",
        "()Lcom/apple/android/music/model/CollectionItemView;",
        "invalidateOptionsMenu",
        "favoriteArtist",
        "unfavoriteArtist",
        "isFavoritedArtist",
        "Landroid/app/Activity;",
        "context",
        "startStation",
        "(Landroid/app/Activity;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getDetailPageArtist",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "registerLibrarySectionSearchResultsListener",
        "getSearchWordFilter",
        "()Ljava/lang/String;",
        "createSearchSession",
        "Lcom/apple/android/music/library/model/LibrarySections;",
        "detailTypeSection",
        "setupDetailPage",
        "(Lcom/apple/android/music/library/model/LibrarySections;)I",
        "shouldLoadData",
        "setupDetailPageWithSearchFilter",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lzh/m;",
        "Lcom/apple/android/medialibrary/results/l;",
        "queryResult",
        "contentType",
        "subscribeAndHandleQueryResult",
        "(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
        "mediaApiSearchResultsResponse",
        "onQueryResult",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getItemCount",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)I",
        "svQueryResults",
        "(Lcom/apple/android/medialibrary/results/l;I)V",
        "type",
        "shouldTurnOffFastScroller",
        "fastScrollerEnabled",
        "enableDisableFastScroller",
        "setupAlbumsDetailsPageForType",
        "setupAlbumsDetailsPageForTypeWithSearchFilter",
        "Lcom/apple/android/music/library/LibraryDetailsViewModel$a;",
        "attributesBuilder",
        "subscribeAndHandleAlbumSubsectionQueryResult",
        "(Lzh/m;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V",
        "getSubSectionAttributes",
        "()Lcom/apple/android/music/library/LibraryDetailsViewModel$a;",
        "onAlbumSubSectionQueryResult",
        "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V",
        "count",
        "setupIndexListView",
        "artistId",
        "artistPid",
        "pageTitle",
        "updateStructureController",
        "(Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;)V",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILjava/lang/String;JLjava/lang/String;)V",
        "Lf9/b;",
        "dataSource",
        "(Lf9/b;Lcom/apple/android/medialibrary/results/l;)V",
        "(Lf9/b;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V",
        "setupResults",
        "(Lcom/apple/android/medialibrary/results/l;)V",
        "createDataSourceForLinearContent",
        "(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;JLjava/lang/String;I)V",
        "createDataSource",
        "(Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;)Lf9/b;",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILjava/lang/String;JLjava/lang/String;)Lf9/b;",
        "artistName",
        "createDataSourceWithMultipleSubsections",
        "(Ljava/lang/String;JLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V",
        "",
        "(Ljava/lang/String;JLjava/lang/String;I[Ljava/util/List;)V",
        "invalidateStructureController",
        "(Lf9/b;)V",
        "updateDataSourceCurrentPlayingItem",
        "artistAlbumQueryResults",
        "emptyResults",
        "showCombinedResultForArtist",
        "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;Z)V",
        "isUpdateCurrentPlayingItemInProgress",
        "awaitUpdateCurrentPlayingItemFinish",
        "isUpdateCurrentPlayingItemStateInProgress",
        "awaitUpdateCurrentPlayingItemStateFinish",
        "customizeErrorForPlaylist",
        "text",
        "showProgressLoader",
        "showContent",
        "hideProgressLoader",
        "getLibrarySection",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)Ljava/util/List;",
        "LN6/g;",
        "getSearchMediaParams",
        "()LN6/g;",
        "libraryQueryParams",
        "LN6/g$a;",
        "getSearchDownloadState",
        "(LN6/g;)LN6/g$a;",
        "isLibraryArtistFetchable",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "artistResponseResult",
        "isArtistFetchable",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z",
        "queryArtistForFavoriteStatusById",
        "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "queryCmdForArtistFavoriteStatusDetailPage",
        "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "queryCmdForArtistFetchableDetailPage",
        "isHasMixedContentTypes",
        "Z",
        "setHasMixedContentTypes",
        "isHasConnectivity",
        "setHasConnectivity",
        "Ljava/lang/String;",
        "getPageTitle",
        "setPageTitle",
        "Lf9/b;",
        "value",
        "previousDataSource",
        "getPreviousDataSource",
        "()Lf9/b;",
        "pageContentType",
        "I",
        "getPageContentType",
        "()I",
        "setPageContentType",
        "librarySearchAdamId",
        "getLibrarySearchAdamId",
        "setLibrarySearchAdamId",
        "pidToDetail",
        "J",
        "getPidToDetail",
        "()J",
        "setPidToDetail",
        "(J)V",
        "seeMoreTitle",
        "parentPidForNewPlaylists",
        "getParentPidForNewPlaylists",
        "setParentPidForNewPlaylists",
        "playbackFilterId",
        "getPlaybackFilterId",
        "setPlaybackFilterId",
        "playbackFilterContentType",
        "getPlaybackFilterContentType",
        "setPlaybackFilterContentType",
        "getPlaybackFilterContentType$annotations",
        "isDisableNonOfflineContent",
        "setDisableNonOfflineContent",
        "isLoadInProgress",
        "mostRecentlyEditedPlaylist",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "turnOffFastScroller",
        "isFastScrollerEnabled",
        "setFastScrollerEnabled",
        "isReinitializeLibraryPending",
        "Lcom/apple/android/music/library/model/LibraryQueryHelper;",
        "queryHelper",
        "Lcom/apple/android/music/library/model/LibraryQueryHelper;",
        "LAh/a;",
        "compositeDisposable",
        "LAh/a;",
        "svQueryResultVersionNumber",
        "getSvQueryResultVersionNumber",
        "setSvQueryResultVersionNumber",
        "downloadsSvQueryResultVersionNumber",
        "getDownloadsSvQueryResultVersionNumber",
        "setDownloadsSvQueryResultVersionNumber",
        "adapterPosition",
        "getAdapterPosition",
        "setAdapterPosition",
        "isAddItemToPlaylistMode",
        "setAddItemToPlaylistMode",
        "artworkUrl",
        "getArtworkUrl",
        "setArtworkUrl",
        "artworkBgColor",
        "getArtworkBgColor",
        "setArtworkBgColor",
        "detailPageArtist",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "fastScrollerVisibleLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "getFastScrollerVisibleLiveData",
        "isRefreshingLiveData",
        "refreshLayoutEnabledLiveData",
        "getRefreshLayoutEnabledLiveData",
        "errorPageButtonVisible",
        "getErrorPageButtonVisible",
        "disableArtistDetailPageHeaderLiveData",
        "getDisableArtistDetailPageHeaderLiveData",
        "setDisableArtistDetailPageHeaderLiveData",
        "(Landroidx/lifecycle/MutableLiveData;)V",
        "playlistsLoaderVisibleLiveData",
        "getPlaylistsLoaderVisibleLiveData",
        "setPlaylistsLoaderVisibleLiveData",
        "errorDescriptionVisible",
        "errorTitleLiveData",
        "getErrorTitleLiveData",
        "setErrorTitleLiveData",
        "errorDescriptionLiveData",
        "getErrorDescriptionLiveData",
        "setErrorDescriptionLiveData",
        "isErrorLayoutVisibleLiveData",
        "setErrorLayoutVisibleLiveData",
        "playlistLoaderTextLiveData",
        "getPlaylistLoaderTextLiveData",
        "playlistLoaderLiveData",
        "getPlaylistLoaderLiveData",
        "playlistErrorButtonLabelLiveData",
        "getPlaylistErrorButtonLabelLiveData",
        "dismissFragmentLiveData",
        "getDismissFragmentLiveData",
        "artistWithNoContentLiveData",
        "getArtistWithNoContentLiveData",
        "invalidateOptionMenuLiveData",
        "getInvalidateOptionMenuLiveData",
        "libraryResponse",
        "getLibraryResponse",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;",
        "searchSession",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;",
        "playlistTrackCount",
        "getPlaylistTrackCount",
        "LF9/a;",
        "filterByEntity",
        "LF9/a;",
        "getFilterByEntity",
        "()LF9/a;",
        "songsSearchQueryResultsIndices",
        "Lcom/apple/android/medialibrary/results/l;",
        "pageResultsLiveData",
        "LNj/r0;",
        "updateCurrentPlayingItemJob",
        "LNj/r0;",
        "updateCurrentPlayingItemStateJob",
        "Ljava/util/concurrent/atomic/AtomicReference;",
        "Lkotlin/Pair;",
        "reportedPlayingTrack",
        "Ljava/util/concurrent/atomic/AtomicReference;",
        "librarySectionSearchResultsJob",
        "isArtistFetchableJob",
        "forceReloadData",
        "getForceReloadData",
        "setForceReloadData",
        "LNj/D;",
        "loadDataErrorHandler",
        "LNj/D;",
        "updateCurrentPlayingItemErrorHandler",
        "isDownloadedMusicMode",
        "setDownloadedMusicMode",
        "seeMoreCollectionItemView",
        "",
        "artistFetchableParams",
        "Ljava/util/Map;",
        "getParams",
        "params",
        "isAddMusicToPlaylistMode",
        "Landroid/content/Context;",
        "getContext",
        "()Landroid/content/Context;",
        "Landroid/content/res/Resources;",
        "getResources",
        "()Landroid/content/res/Resources;",
        "resources",
        "getSearchViewQueryHint",
        "searchViewQueryHint",
        "getSearchViewContentDescription",
        "searchViewContentDescription",
        "Lcom/apple/android/medialibrary/results/SVMediaError;",
        "getReinitializeInstanceSingle",
        "()Lzh/m;",
        "reinitializeInstanceSingle",
        "LSh/a;",
        "getUpdateLibraryObserver",
        "()LSh/a;",
        "updateLibraryObserver",
        "isLibraryDownloadedMusicMode",
        "Lcom/apple/android/music/library/model/LibraryState;",
        "getCurrentLibraryState",
        "()Lcom/apple/android/music/library/model/LibraryState;",
        "currentLibraryState",
        "getFilterOnSearchWithNoResultsErrorDescription",
        "filterOnSearchWithNoResultsErrorDescription",
        "Companion",
        "a",
        "b",
        "app_fuseRelease"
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
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/library/LibraryDetailsViewModel$b;

.field private static final TAG:Ljava/lang/String; = "LibraryDetailsViewModel"

.field private static final VARIOUS_ARTIST:Ljava/lang/String; = "Various Artists"


# instance fields
.field private adapterPosition:I

.field private final artistFetchableParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final artistWithNoContentLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private artworkBgColor:I

.field private artworkUrl:Ljava/lang/String;

.field private final compositeDisposable:LAh/a;

.field private dataSource:Lf9/b;

.field private detailPageArtist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private disableArtistDetailPageHeaderLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final dismissFragmentLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private downloadsSvQueryResultVersionNumber:I

.field private errorDescriptionLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private errorDescriptionVisible:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final errorPageButtonVisible:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final fastScrollerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private filterByEntity:LF9/a;

.field private forceReloadData:Z

.field private final invalidateOptionMenuLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private isAddItemToPlaylistMode:Z

.field private isArtistFetchable:Z

.field private isArtistFetchableJob:LNj/r0;

.field private isDisableNonOfflineContent:Z

.field private isDownloadedMusicMode:Z

.field private isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private isFastScrollerEnabled:Z

.field private isHasConnectivity:Z

.field private isHasMixedContentTypes:Z

.field private isLoadInProgress:Z

.field private final isRefreshingLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private isReinitializeLibraryPending:Z

.field private final libraryResponse:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lf9/b;",
            ">;>;"
        }
    .end annotation
.end field

.field private librarySearchAdamId:Ljava/lang/String;

.field private librarySectionSearchResultsJob:LNj/r0;

.field private final loadDataErrorHandler:LNj/D;

.field private mostRecentlyEditedPlaylist:Lcom/apple/android/music/model/CollectionItemView;

.field private pageContentType:I

.field private pageResultsLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/search/Search2PageResultsViewModel$d;",
            ">;>;"
        }
    .end annotation
.end field

.field private pageTitle:Ljava/lang/String;

.field private parentPidForNewPlaylists:J

.field private pidToDetail:J

.field private playbackFilterContentType:I

.field private playbackFilterId:J

.field private final playlistErrorButtonLabelLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final playlistLoaderLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final playlistLoaderTextLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private playlistTrackCount:I

.field private playlistsLoaderVisibleLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private previousDataSource:Lf9/b;

.field private queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

.field private final refreshLayoutEnabledLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final reportedPlayingTrack:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lkotlin/Pair<",
            "Ljava/lang/Long;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

.field private searchWordFilter:Ljava/lang/String;

.field private seeMoreCollectionItemView:Lcom/apple/android/music/model/CollectionItemView;

.field private seeMoreTitle:Ljava/lang/String;

.field private songsSearchQueryResultsIndices:Lcom/apple/android/medialibrary/results/l;

.field private svQueryResultVersionNumber:I

.field private turnOffFastScroller:Z

.field private final updateCurrentPlayingItemErrorHandler:LNj/D;

.field private updateCurrentPlayingItemJob:LNj/r0;

.field private updateCurrentPlayingItemStateJob:LNj/r0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->Companion:Lcom/apple/android/music/library/LibraryDetailsViewModel$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, LAh/a;

    .line 5
    .line 6
    invoke-direct {p1}, LAh/a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->compositeDisposable:LAh/a;

    .line 10
    .line 11
    const/4 p1, -0x1

    .line 12
    iput p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->downloadsSvQueryResultVersionNumber:I

    .line 13
    .line 14
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 15
    .line 16
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->fastScrollerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 20
    .line 21
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 22
    .line 23
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isRefreshingLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 27
    .line 28
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->refreshLayoutEnabledLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 34
    .line 35
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorPageButtonVisible:Landroidx/lifecycle/MutableLiveData;

    .line 41
    .line 42
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 43
    .line 44
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->disableArtistDetailPageHeaderLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 48
    .line 49
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 50
    .line 51
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistsLoaderVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 55
    .line 56
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 57
    .line 58
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorDescriptionVisible:Landroidx/lifecycle/MutableLiveData;

    .line 62
    .line 63
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 64
    .line 65
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 69
    .line 70
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 71
    .line 72
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorDescriptionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 76
    .line 77
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 78
    .line 79
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 80
    .line 81
    .line 82
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 83
    .line 84
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 85
    .line 86
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 87
    .line 88
    .line 89
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistLoaderTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 90
    .line 91
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 92
    .line 93
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 94
    .line 95
    .line 96
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistLoaderLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 97
    .line 98
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 99
    .line 100
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 101
    .line 102
    .line 103
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistErrorButtonLabelLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 104
    .line 105
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 106
    .line 107
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 108
    .line 109
    .line 110
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dismissFragmentLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 111
    .line 112
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 113
    .line 114
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 115
    .line 116
    .line 117
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->artistWithNoContentLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 118
    .line 119
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 120
    .line 121
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 122
    .line 123
    .line 124
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->invalidateOptionMenuLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 125
    .line 126
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 127
    .line 128
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 129
    .line 130
    .line 131
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->libraryResponse:Landroidx/lifecycle/MutableLiveData;

    .line 132
    .line 133
    const/4 p1, 0x1

    .line 134
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isArtistFetchable:Z

    .line 135
    .line 136
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 137
    .line 138
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 139
    .line 140
    .line 141
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageResultsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 142
    .line 143
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 144
    .line 145
    const/4 p2, 0x0

    .line 146
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->reportedPlayingTrack:Ljava/util/concurrent/atomic/AtomicReference;

    .line 150
    .line 151
    sget-object p1, LNj/D$a;->a:LNj/D$a;

    .line 152
    .line 153
    new-instance p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$l;

    .line 154
    .line 155
    invoke-direct {p2, p1}, Lei/a;-><init>(Lei/e$b;)V

    .line 156
    .line 157
    .line 158
    iput-object p2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadDataErrorHandler:LNj/D;

    .line 159
    .line 160
    new-instance p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$m;

    .line 161
    .line 162
    invoke-direct {p2, p1}, Lei/a;-><init>(Lei/e$b;)V

    .line 163
    .line 164
    .line 165
    iput-object p2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemErrorHandler:LNj/D;

    .line 166
    .line 167
    new-instance p1, Lkotlin/Pair;

    .line 168
    .line 169
    const-string p2, "art[artists:url]"

    .line 170
    .line 171
    const-string p3, "c"

    .line 172
    .line 173
    invoke-direct {p1, p2, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    new-instance p2, Lkotlin/Pair;

    .line 177
    .line 178
    const-string p3, "omit[resource]"

    .line 179
    .line 180
    const-string p4, "autos"

    .line 181
    .line 182
    invoke-direct {p2, p3, p4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    filled-new-array {p1, p2}, [Lkotlin/Pair;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-static {p1}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->artistFetchableParams:Ljava/util/Map;

    .line 194
    .line 195
    return-void
.end method

.method public static final synthetic access$awaitUpdateCurrentPlayingItemFinish(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->awaitUpdateCurrentPlayingItemFinish(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$awaitUpdateCurrentPlayingItemStateFinish(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->awaitUpdateCurrentPlayingItemStateFinish(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final varargs synthetic access$createDataSourceWithMultipleSubsections(Lcom/apple/android/music/library/LibraryDetailsViewModel;Ljava/lang/String;JLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->createDataSourceWithMultipleSubsections(Ljava/lang/String;JLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getDataSource$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Lf9/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dataSource:Lf9/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSearchSession$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSubSectionAttributes(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Lcom/apple/android/music/library/LibraryDetailsViewModel$a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getSubSectionAttributes()Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$hideProgressLoader(Lcom/apple/android/music/library/LibraryDetailsViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->hideProgressLoader()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$isArtistFetchable(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isArtistFetchable(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$isArtistFetchable$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isArtistFetchable:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$isUpdateCurrentPlayingItemInProgress(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isUpdateCurrentPlayingItemInProgress()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$isUpdateCurrentPlayingItemStateInProgress(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isUpdateCurrentPlayingItemStateInProgress()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$onAlbumSubSectionQueryResult(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->onAlbumSubSectionQueryResult(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V

    return-void
.end method

.method public static final synthetic access$onAlbumSubSectionQueryResult(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->onAlbumSubSectionQueryResult(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V

    return-void
.end method

.method public static final synthetic access$onQueryResult(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->onQueryResult(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryCmdForArtistFavoriteStatusDetailPage(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryCmdForArtistFavoriteStatusDetailPage()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryCmdForArtistFetchableDetailPage(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryCmdForArtistFetchableDetailPage()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$setArtistFetchable$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isArtistFetchable:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setDetailPageArtist$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->detailPageArtist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setLoadInProgress$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isLoadInProgress:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setMostRecentlyEditedPlaylist$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->mostRecentlyEditedPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setupDetailPage(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setupDetailPage(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$shouldLoadData(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->shouldLoadData()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$subscribeAndHandleQueryResult(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleQueryResult(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final awaitUpdateCurrentPlayingItemFinish(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemJob:LNj/r0;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-interface {p0, p1}, LNj/r0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 10
    .line 11
    if-ne p0, p1, :cond_0

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method private final awaitUpdateCurrentPlayingItemStateFinish(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemStateJob:LNj/r0;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-interface {p0, p1}, LNj/r0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 10
    .line 11
    if-ne p0, p1, :cond_0

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->reinitializeLibrary$lambda$9(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->onStart$lambda$11(Ljava/lang/Boolean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final createDataSource(Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;)Lf9/b;
    .locals 11

    const/4 v9, 0x0

    .line 1
    iput-boolean v9, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasMixedContentTypes:Z

    const/16 v1, 0x1a

    const/4 v10, 0x1

    if-eq p2, v1, :cond_0

    const/16 v1, 0x1b

    if-eq p2, v1, :cond_0

    packed-switch p2, :pswitch_data_0

    const/4 v1, 0x0

    goto/16 :goto_0

    .line 2
    :pswitch_0
    new-instance v1, Lf9/d;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object v2

    const/4 v5, 0x1

    const/4 v4, 0x0

    move-object v3, p1

    move v7, p2

    move-object/from16 v6, p6

    .line 3
    invoke-direct/range {v1 .. v7}, Lf9/d;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;ZZLjava/lang/String;I)V

    goto/16 :goto_0

    .line 4
    :pswitch_1
    new-instance v1, Lf9/b;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object v2

    iget-object v3, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    invoke-direct {v1, v2, p1, v3, p2}, Lf9/b;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;I)V

    goto :goto_0

    .line 5
    :pswitch_2
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v1

    xor-int/2addr v1, v10

    move v4, v1

    .line 6
    new-instance v1, Lf9/d;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object v2

    const/4 v5, 0x0

    move-object v3, p1

    move v7, p2

    move-object/from16 v6, p6

    invoke-direct/range {v1 .. v7}, Lf9/d;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;ZZLjava/lang/String;I)V

    goto :goto_0

    .line 7
    :pswitch_3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v1

    xor-int/lit8 v4, v1, 0x1

    .line 8
    new-instance v1, Lf9/d;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object v2

    const/4 v5, 0x1

    move-object v3, p1

    move v7, p2

    move-object/from16 v6, p6

    .line 9
    invoke-direct/range {v1 .. v7}, Lf9/d;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;ZZLjava/lang/String;I)V

    goto :goto_0

    .line 10
    :cond_0
    new-instance v1, Lf9/f;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v5

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v3, p1

    move v8, p2

    move-object/from16 v7, p6

    .line 11
    invoke-direct/range {v1 .. v8}, Lf9/f;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;ZZZLjava/lang/String;I)V

    if-eqz p3, :cond_1

    .line 12
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    .line 13
    const-string v2, "0"

    invoke-virtual {v2, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    move-object/from16 v6, p6

    .line 14
    iput-object v6, v1, Lf9/f;->e0:Ljava/lang/String;

    move-wide v2, p4

    .line 15
    iput-wide v2, v1, Lf9/f;->c0:J

    .line 16
    iput-object p3, v1, Lf9/f;->d0:Ljava/lang/String;

    .line 17
    :cond_1
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    move-result-object v2

    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    if-ne v2, v3, :cond_2

    move v9, v10

    :cond_2
    const/4 v2, 0x4

    if-ne p2, v2, :cond_3

    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v2

    if-nez v2, :cond_3

    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 19
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v2

    if-nez v2, :cond_4

    iget-object v2, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    sget-object v3, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    if-eq v2, v3, :cond_4

    if-nez v9, :cond_4

    if-eqz v1, :cond_4

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->mostRecentlyEditedPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    iget-object v2, v1, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result v2

    if-lez v2, :cond_4

    .line 22
    iput-object v0, v1, Lf9/b;->k:Lcom/apple/android/music/model/CollectionItemView;

    :cond_4
    return-object v1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_1
        :pswitch_3
        :pswitch_0
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method private final createDataSource(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILjava/lang/String;JLjava/lang/String;)Lf9/b;
    .locals 10

    const/4 v1, 0x0

    .line 23
    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasMixedContentTypes:Z

    const/16 v2, 0x1a

    const/4 v9, 0x0

    if-eq p2, v2, :cond_6

    const/16 v2, 0x1b

    if-eq p2, v2, :cond_6

    const/4 v2, 0x1

    const/4 v4, 0x0

    packed-switch p2, :pswitch_data_0

    move-object v1, v9

    goto/16 :goto_0

    .line 24
    :pswitch_0
    new-instance v1, Lf9/d;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct/range {p0 .. p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibrarySection(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)Ljava/util/List;

    move-result-object v3

    const/4 v5, 0x1

    move v7, p2

    move-object/from16 v6, p6

    .line 25
    invoke-direct/range {v1 .. v7}, Lf9/d;-><init>(Landroid/content/Context;Ljava/util/List;ZZLjava/lang/String;I)V

    goto/16 :goto_0

    .line 26
    :pswitch_1
    new-instance v1, Lf9/b;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct/range {p0 .. p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibrarySection(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)Ljava/util/List;

    move-result-object v3

    iget-object v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    invoke-direct {v1, p2, v2, v4, v3}, Lf9/b;-><init>(ILandroid/content/Context;Ljava/lang/String;Ljava/util/List;)V

    goto/16 :goto_0

    .line 27
    :pswitch_2
    invoke-direct/range {p0 .. p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibrarySection(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)Ljava/util/List;

    move-result-object v3

    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v5

    if-nez v5, :cond_2

    .line 29
    move-object v4, v3

    check-cast v4, Ljava/util/Collection;

    if-eqz v4, :cond_0

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_1

    :cond_0
    move v1, v2

    :cond_1
    xor-int/lit8 v4, v1, 0x1

    .line 30
    :cond_2
    new-instance v1, Lf9/d;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object v2

    const/4 v5, 0x0

    move v7, p2

    move-object/from16 v6, p6

    invoke-direct/range {v1 .. v7}, Lf9/d;-><init>(Landroid/content/Context;Ljava/util/List;ZZLjava/lang/String;I)V

    goto :goto_0

    .line 31
    :pswitch_3
    invoke-direct/range {p0 .. p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibrarySection(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)Ljava/util/List;

    move-result-object v3

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v5

    if-nez v5, :cond_5

    .line 33
    check-cast v3, Ljava/util/Collection;

    if-eqz v3, :cond_3

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_4

    :cond_3
    move v1, v2

    :cond_4
    xor-int/lit8 v4, v1, 0x1

    .line 34
    :cond_5
    new-instance v1, Lf9/d;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct/range {p0 .. p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibrarySection(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)Ljava/util/List;

    move-result-object v3

    const/4 v5, 0x1

    move v7, p2

    move-object/from16 v6, p6

    .line 35
    invoke-direct/range {v1 .. v7}, Lf9/d;-><init>(Landroid/content/Context;Ljava/util/List;ZZLjava/lang/String;I)V

    goto :goto_0

    .line 36
    :cond_6
    new-instance v1, Lf9/f;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct/range {p0 .. p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibrarySection(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)Ljava/util/List;

    move-result-object v3

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v5

    const/4 v6, 0x0

    const/4 v4, 0x0

    move v8, p2

    move-object/from16 v7, p6

    .line 37
    invoke-direct/range {v1 .. v8}, Lf9/f;-><init>(Landroid/content/Context;Ljava/util/List;ZZZLjava/lang/String;I)V

    if-eqz p3, :cond_7

    .line 38
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_7

    .line 39
    const-string v2, "0"

    invoke-virtual {v2, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    move-object/from16 v6, p6

    .line 40
    iput-object v6, v1, Lf9/f;->e0:Ljava/lang/String;

    move-wide v2, p4

    .line 41
    iput-wide v2, v1, Lf9/f;->c0:J

    .line 42
    iput-object p3, v1, Lf9/f;->d0:Ljava/lang/String;

    :cond_7
    :goto_0
    if-eqz v1, :cond_8

    .line 43
    iget-object v9, v1, Lf9/b;->e:Ljava/util/List;

    :cond_8
    check-cast v9, Ljava/util/Collection;

    if-eqz v9, :cond_a

    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_9

    goto :goto_1

    :cond_9
    const/4 v2, 0x4

    if-ne p2, v2, :cond_a

    .line 44
    iget-object v2, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    sget-object v3, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    if-eq v2, v3, :cond_a

    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v2

    if-nez v2, :cond_a

    if-eqz v1, :cond_a

    .line 46
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->mostRecentlyEditedPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 47
    iget-object v3, v1, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    if-eqz v3, :cond_a

    invoke-virtual {v3}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result v3

    if-lez v3, :cond_a

    .line 48
    iput-object v2, v1, Lf9/b;->k:Lcom/apple/android/music/model/CollectionItemView;

    :cond_a
    :goto_1
    if-eqz v1, :cond_b

    .line 49
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->songsSearchQueryResultsIndices:Lcom/apple/android/medialibrary/results/l;

    .line 50
    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v2, v1, Lf9/b;->d:Ljava/lang/ref/WeakReference;

    :cond_b
    return-object v1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_1
        :pswitch_3
        :pswitch_0
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method private final createDataSourceForLinearContent(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;JLjava/lang/String;I)V
    .locals 2

    .line 1
    move v0, p6

    .line 2
    move-object p6, p2

    .line 3
    move p2, v0

    .line 4
    move-wide v0, p3

    .line 5
    move-object p3, p5

    .line 6
    move-wide p4, v0

    .line 7
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->createDataSource(Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;)Lf9/b;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateStructureController(Lf9/b;Lcom/apple/android/medialibrary/results/l;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private final varargs createDataSourceWithMultipleSubsections(Ljava/lang/String;JLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V
    .locals 14

    move-object/from16 v0, p4

    move-object/from16 v1, p6

    .line 1
    array-length v2, v1

    .line 2
    array-length v2, v1

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-ge v2, v3, :cond_0

    .line 3
    new-instance v6, Lf9/f;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object v7

    aget-object v8, v1, v5

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v2

    xor-int/lit8 v9, v2, 0x1

    .line 4
    iget-object v12, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    const/4 v10, 0x1

    const/4 v11, 0x1

    move/from16 v13, p5

    .line 5
    invoke-direct/range {v6 .. v13}, Lf9/f;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;ZZZLjava/lang/String;I)V

    .line 6
    iput-boolean v5, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasMixedContentTypes:Z

    goto :goto_0

    .line 7
    :cond_0
    new-instance v7, Lf9/c;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object v8

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v2

    xor-int/lit8 v9, v2, 0x1

    iget-object v10, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    .line 8
    array-length v2, v1

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    move-object v12, v2

    check-cast v12, [Lcom/apple/android/medialibrary/results/l;

    move/from16 v11, p5

    .line 9
    invoke-direct/range {v7 .. v12}, Lf9/c;-><init>(Landroid/content/Context;ZLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v2

    .line 11
    iput-boolean v2, v7, Lf9/b;->Q:Z

    .line 12
    iput-boolean v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasMixedContentTypes:Z

    move-object v6, v7

    :goto_0
    if-eqz v0, :cond_2

    .line 13
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_1

    goto :goto_1

    .line 14
    :cond_1
    const-string v2, "0"

    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    .line 15
    iget-boolean v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasConnectivity:Z

    if-eqz v2, :cond_2

    .line 16
    iput-object p1, v6, Lf9/f;->e0:Ljava/lang/String;

    move-wide/from16 v2, p2

    .line 17
    iput-wide v2, v6, Lf9/f;->c0:J

    .line 18
    iput-object v0, v6, Lf9/f;->d0:Ljava/lang/String;

    .line 19
    :cond_2
    :goto_1
    aget-object p1, v1, v5

    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setupResults(Lcom/apple/android/medialibrary/results/l;)V

    .line 20
    invoke-direct {p0, v6}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->invalidateStructureController(Lf9/b;)V

    return-void
.end method

.method private final varargs createDataSourceWithMultipleSubsections(Ljava/lang/String;JLjava/lang/String;I[Ljava/util/List;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J",
            "Ljava/lang/String;",
            "I[",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    move-object/from16 v0, p4

    move-object/from16 v1, p6

    .line 21
    array-length v2, v1

    .line 22
    array-length v2, v1

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-ge v2, v3, :cond_0

    .line 23
    new-instance v5, Lf9/f;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object v6

    const/4 v2, 0x0

    aget-object v7, v1, v2

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v1

    xor-int/lit8 v8, v1, 0x1

    iget-object v11, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    const/4 v9, 0x1

    const/4 v10, 0x1

    move/from16 v12, p5

    invoke-direct/range {v5 .. v12}, Lf9/f;-><init>(Landroid/content/Context;Ljava/util/List;ZZZLjava/lang/String;I)V

    .line 24
    iput-boolean v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasMixedContentTypes:Z

    goto :goto_0

    .line 25
    :cond_0
    new-instance v6, Lf9/c;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object v7

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v2

    xor-int/lit8 v8, v2, 0x1

    iget-object v9, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    array-length v2, v1

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    move-object v11, v1

    check-cast v11, [Ljava/util/List;

    move/from16 v10, p5

    invoke-direct/range {v6 .. v11}, Lf9/c;-><init>(Landroid/content/Context;ZLjava/lang/String;I[Ljava/util/List;)V

    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v1

    .line 27
    iput-boolean v1, v6, Lf9/b;->Q:Z

    .line 28
    iput-boolean v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasMixedContentTypes:Z

    move-object v5, v6

    :goto_0
    if-eqz v0, :cond_2

    .line 29
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_1

    goto :goto_1

    .line 30
    :cond_1
    const-string v1, "0"

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    .line 31
    iget-boolean v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasConnectivity:Z

    if-eqz v1, :cond_2

    .line 32
    iput-object p1, v5, Lf9/f;->e0:Ljava/lang/String;

    move-wide v1, p2

    .line 33
    iput-wide v1, v5, Lf9/f;->c0:J

    .line 34
    iput-object v0, v5, Lf9/f;->d0:Ljava/lang/String;

    .line 35
    :cond_2
    :goto_1
    invoke-direct {p0, v5}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->invalidateStructureController(Lf9/b;)V

    return-void
.end method

.method private final createSearchSession()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->LIBRARY:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 12
    .line 13
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x4

    .line 20
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$DefaultImpls;->createMediaApiSearchSession$default(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;LNj/G;LN6/g;ILjava/lang/Object;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method private final customizeErrorForPlaylist()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    const v1, 0x7f140496

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorDescriptionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 18
    .line 19
    const v1, 0x7f140495

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    const v1, 0x7f14049e

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorDescriptionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 43
    .line 44
    const v1, 0x7f14049d

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_1

    .line 59
    .line 60
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 61
    .line 62
    if-nez v0, :cond_1

    .line 63
    .line 64
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistErrorButtonLabelLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 65
    .line 66
    const v1, 0x7f140784

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorPageButtonVisible:Landroidx/lifecycle/MutableLiveData;

    .line 77
    .line 78
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 79
    .line 80
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_1
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/library/LibraryDetailsViewModel;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->reinitializeLibrary$lambda$10(Lcom/apple/android/music/library/LibraryDetailsViewModel;Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final enableDisableFastScroller(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->turnOffFastScroller:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isFastScrollerEnabled:Z

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isFastScrollerEnabled:Z

    .line 10
    .line 11
    return-void
.end method

.method private final getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseViewModel;->libraryViewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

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

.method private final getFilterOnSearchWithNoResultsErrorDescription()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    sget-object v1, Lcom/apple/android/music/library/LibraryDetailsViewModel$c;->a:[I

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    aget v0, v1, v0

    .line 14
    .line 15
    :goto_0
    packed-switch v0, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    :pswitch_0
    const-string p0, ""

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_1
    const v0, 0x7f140611

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :pswitch_2
    const v0, 0x7f140612

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :pswitch_3
    const v0, 0x7f14061d

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :pswitch_4
    const v0, 0x7f140610

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :pswitch_5
    const v0, 0x7f14060f

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :pswitch_6
    const v0, 0x7f140613

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0

    .line 69
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method private final getItemCount(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)I
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    const/16 v0, 0x1a

    .line 6
    .line 7
    if-eq p2, v0, :cond_3

    .line 8
    .line 9
    const/16 v0, 0x1b

    .line 10
    .line 11
    if-eq p2, v0, :cond_2

    .line 12
    .line 13
    const/16 v0, 0x2e

    .line 14
    .line 15
    if-eq p2, v0, :cond_1

    .line 16
    .line 17
    packed-switch p2, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    goto/16 :goto_0

    .line 21
    .line 22
    :pswitch_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_4

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getGenre()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_4

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-eqz p0, :cond_4

    .line 39
    .line 40
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    goto/16 :goto_0

    .line 44
    .line 45
    :pswitch_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    if-eqz p0, :cond_4

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getComposer()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-eqz p0, :cond_4

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-eqz p0, :cond_4

    .line 62
    .line 63
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 64
    .line 65
    .line 66
    goto/16 :goto_0

    .line 67
    .line 68
    :pswitch_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    if-eqz p0, :cond_4

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getArtist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    if-eqz p0, :cond_4

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    if-eqz p0, :cond_4

    .line 85
    .line 86
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 87
    .line 88
    .line 89
    goto/16 :goto_0

    .line 90
    .line 91
    :pswitch_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    if-eqz p0, :cond_4

    .line 96
    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getAlbum()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    if-eqz p0, :cond_4

    .line 102
    .line 103
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    if-eqz p0, :cond_4

    .line 108
    .line 109
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 110
    .line 111
    .line 112
    goto/16 :goto_0

    .line 113
    .line 114
    :pswitch_4
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    if-eqz p0, :cond_4

    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    if-eqz p0, :cond_4

    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getMusic_video()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    if-eqz p0, :cond_4

    .line 131
    .line 132
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    if-eqz p0, :cond_4

    .line 137
    .line 138
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :pswitch_5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    if-eqz p0, :cond_4

    .line 147
    .line 148
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getSong()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    if-eqz p0, :cond_4

    .line 153
    .line 154
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    if-eqz p0, :cond_4

    .line 159
    .line 160
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 161
    .line 162
    .line 163
    goto :goto_0

    .line 164
    :cond_1
    :pswitch_6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    if-eqz p0, :cond_4

    .line 169
    .line 170
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    if-eqz p0, :cond_4

    .line 175
    .line 176
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    if-eqz p0, :cond_4

    .line 181
    .line 182
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 183
    .line 184
    .line 185
    goto :goto_0

    .line 186
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    if-eqz p0, :cond_4

    .line 191
    .line 192
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getEpisode()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    if-eqz p0, :cond_4

    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    if-eqz p0, :cond_4

    .line 203
    .line 204
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 205
    .line 206
    .line 207
    goto :goto_0

    .line 208
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    if-eqz p0, :cond_4

    .line 213
    .line 214
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getSeasons()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    if-eqz p0, :cond_4

    .line 219
    .line 220
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    if-eqz p0, :cond_4

    .line 225
    .line 226
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 227
    .line 228
    .line 229
    :cond_4
    :goto_0
    const/16 p0, 0x28

    .line 230
    .line 231
    return p0

    .line 232
    nop

    .line 233
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_6
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final getLibrarySection(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            "I)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    const/16 v1, 0x1b

    .line 6
    .line 7
    if-eq p2, v1, :cond_e

    .line 8
    .line 9
    const/16 v1, 0x2e

    .line 10
    .line 11
    if-eq p2, v1, :cond_c

    .line 12
    .line 13
    packed-switch p2, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :pswitch_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getGenre()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_1
    return-object v0

    .line 35
    :pswitch_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getComposer()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0

    .line 52
    :cond_2
    return-object v0

    .line 53
    :pswitch_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    if-eqz p0, :cond_3

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getArtist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    if-eqz p0, :cond_3

    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :cond_3
    return-object v0

    .line 71
    :pswitch_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-eqz p0, :cond_4

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getAlbum()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    if-eqz p0, :cond_4

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    :cond_4
    return-object v0

    .line 89
    :pswitch_4
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType:Z

    .line 90
    .line 91
    if-eqz p0, :cond_8

    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    if-eqz p0, :cond_5

    .line 98
    .line 99
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getAlbum()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    if-eqz p0, :cond_5

    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    goto :goto_0

    .line 110
    :cond_5
    move-object p0, v0

    .line 111
    :goto_0
    if-nez p0, :cond_7

    .line 112
    .line 113
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    if-eqz p0, :cond_6

    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getMusic_video()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    if-eqz p0, :cond_6

    .line 124
    .line 125
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    return-object p0

    .line 130
    :cond_6
    return-object v0

    .line 131
    :cond_7
    return-object p0

    .line 132
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    if-eqz p0, :cond_9

    .line 137
    .line 138
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getAlbum()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    if-eqz p0, :cond_9

    .line 143
    .line 144
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0

    .line 149
    :cond_9
    return-object v0

    .line 150
    :pswitch_5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    if-eqz p0, :cond_a

    .line 155
    .line 156
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getMusic_video()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    if-eqz p0, :cond_a

    .line 161
    .line 162
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    return-object p0

    .line 167
    :cond_a
    return-object v0

    .line 168
    :pswitch_6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    if-eqz p0, :cond_b

    .line 173
    .line 174
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getSong()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    if-eqz p0, :cond_b

    .line 179
    .line 180
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    return-object p0

    .line 185
    :cond_b
    return-object v0

    .line 186
    :cond_c
    :pswitch_7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    if-eqz p0, :cond_d

    .line 191
    .line 192
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    if-eqz p0, :cond_d

    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    return-object p0

    .line 203
    :cond_d
    return-object v0

    .line 204
    :cond_e
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    if-eqz p0, :cond_f

    .line 209
    .line 210
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getEpisode()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    if-eqz p0, :cond_f

    .line 215
    .line 216
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    return-object p0

    .line 221
    :cond_f
    return-object v0

    .line 222
    nop

    .line 223
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_7
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static synthetic getPlaybackFilterContentType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final getReinitializeInstanceSingle()Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 17
    .line 18
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 23
    .line 24
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->c0(Landroid/content/Context;)Lzh/m;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_0
    new-instance v0, Ljava/lang/Throwable;

    .line 30
    .line 31
    const-string v1, " : reinitializeInstanceSingle: MediaLibrary is null"

    .line 32
    .line 33
    invoke-static {p0, v1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-direct {v0, p0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method private final getSearchDownloadState(LN6/g;)LN6/g$a;
    .locals 0

    .line 1
    instance-of p0, p1, LN6/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, LN6/a;

    .line 6
    .line 7
    iget-object p0, p1, LN6/a;->r:LN6/g$a;

    .line 8
    .line 9
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    if-eqz p1, :cond_2

    .line 14
    .line 15
    invoke-interface {p1}, LN6/g;->getDownloadState()LN6/g$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    return-object p0

    .line 23
    :cond_2
    :goto_0
    sget-object p0, LN6/g$a;->None:LN6/g$a;

    .line 24
    .line 25
    return-object p0
.end method

.method private final getSearchMediaParams()LN6/g;
    .locals 2

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LN6/f$a;->b(LN6/g$c;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LN6/f$a;->b(LN6/g$c;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, LN6/f$a;->b(LN6/g$c;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 22
    .line 23
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->SONGS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 24
    .line 25
    if-ne p0, v1, :cond_0

    .line 26
    .line 27
    invoke-static {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    iput-object p0, v0, LN6/h$a;->a:LN6/l;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->COMPILATIONS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 35
    .line 36
    if-ne p0, v1, :cond_1

    .line 37
    .line 38
    sget-object p0, LN6/f$b;->CollectionTypeCompilation:LN6/f$b;

    .line 39
    .line 40
    const-string v1, "collectionType"

    .line 41
    .line 42
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iput-object p0, v0, LN6/f$a;->o:LN6/f$b;

    .line 46
    .line 47
    :cond_1
    :goto_0
    new-instance p0, LN6/f;

    .line 48
    .line 49
    invoke-direct {p0, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 50
    .line 51
    .line 52
    return-object p0
.end method

.method private final getSearchWordFilter()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->searchWordFilter:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method private final getSubSectionAttributes()Lcom/apple/android/music/library/LibraryDetailsViewModel$a;
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->sectionToDetail:I

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    if-eq v0, v1, :cond_4

    .line 5
    .line 6
    const/4 v1, 0x7

    .line 7
    if-eq v0, v1, :cond_3

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    if-eq v0, v1, :cond_2

    .line 12
    .line 13
    const/16 v1, 0x1a

    .line 14
    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    const/16 v1, 0x21

    .line 18
    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x0

    .line 22
    return-object p0

    .line 23
    :cond_0
    new-instance v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 29
    .line 30
    iput-wide v1, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySearchAdamId:Ljava/lang/String;

    .line 33
    .line 34
    iput-object p0, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_1
    new-instance v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 40
    .line 41
    .line 42
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 43
    .line 44
    iput-wide v1, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 45
    .line 46
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySearchAdamId:Ljava/lang/String;

    .line 47
    .line 48
    iput-object p0, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_2
    new-instance p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 52
    .line 53
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 54
    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_3
    new-instance p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 58
    .line 59
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 60
    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_4
    new-instance v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 64
    .line 65
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 66
    .line 67
    .line 68
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 69
    .line 70
    iput-wide v1, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 71
    .line 72
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySearchAdamId:Ljava/lang/String;

    .line 73
    .line 74
    iput-object p0, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    .line 75
    .line 76
    return-object v0
.end method

.method private final getUpdateLibraryObserver()LSh/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LSh/a<",
            "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$r;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel$r;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->compositeDisposable:LAh/a;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method private final hideProgressLoader()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistsLoaderVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final invalidateStructureController(Lf9/b;)V
    .locals 4

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateDataSourceCurrentPlayingItem(Lf9/b;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->libraryResponse:Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->libraryResponse:Landroidx/lifecycle/MutableLiveData;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lf9/b;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v0, v1

    .line 29
    :goto_0
    if-eq v0, p1, :cond_3

    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->libraryResponse:Landroidx/lifecycle/MutableLiveData;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lf9/b;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move-object v0, v1

    .line 47
    :goto_1
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->previousDataSource:Lf9/b;

    .line 48
    .line 49
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dataSource:Lf9/b;

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dataSource:Lf9/b;

    .line 53
    .line 54
    :cond_3
    :goto_2
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->libraryResponse:Landroidx/lifecycle/MutableLiveData;

    .line 62
    .line 63
    new-instance v2, Lcom/apple/android/music/common/T0;

    .line 64
    .line 65
    sget-object v3, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 66
    .line 67
    invoke-direct {v2, v3, p1, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->artistWithNoContentLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 74
    .line 75
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 76
    .line 77
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method private final isArtistFetchable(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/16 v1, 0x194

    .line 30
    .line 31
    if-ne v0, v1, :cond_1

    .line 32
    .line 33
    return p0

    .line 34
    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const/4 v0, 0x0

    .line 50
    :goto_1
    if-eqz v0, :cond_3

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    :cond_3
    if-eqz v0, :cond_4

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    :cond_4
    if-eqz p1, :cond_6

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-eqz p1, :cond_6

    .line 67
    .line 68
    array-length p1, p1

    .line 69
    const/4 v0, 0x1

    .line 70
    if-nez p1, :cond_5

    .line 71
    .line 72
    move p1, v0

    .line 73
    goto :goto_2

    .line 74
    :cond_5
    move p1, p0

    .line 75
    :goto_2
    xor-int/2addr p1, v0

    .line 76
    if-ne p1, v0, :cond_6

    .line 77
    .line 78
    return v0

    .line 79
    :cond_6
    return p0
.end method

.method private final isLibraryArtistFetchable()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "Various Artists"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isArtistFetchableJob:LNj/r0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v2, 0x1

    .line 22
    if-ne v0, v2, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isArtistFetchableJob:LNj/r0;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v2, Lcom/apple/android/music/library/LibraryDetailsViewModel$e;

    .line 36
    .line 37
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel$e;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 38
    .line 39
    .line 40
    const/4 v3, 0x3

    .line 41
    invoke-static {v0, v1, v1, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isArtistFetchableJob:LNj/r0;

    .line 46
    .line 47
    return-void
.end method

.method private final isLibraryDownloadedMusicMode()Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isDownloadMode()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private final isUpdateCurrentPlayingItemInProgress()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemJob:LNj/r0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    invoke-interface {p0}, LNj/r0;->isActive()Z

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

.method private final isUpdateCurrentPlayingItemStateInProgress()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemStateJob:LNj/r0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    invoke-interface {p0}, LNj/r0;->isActive()Z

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

.method private final onAlbumSubSectionQueryResult(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V
    .locals 13

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isLoadInProgress:Z

    const/4 v1, 0x1

    if-eqz p1, :cond_1

    .line 2
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    move v2, v0

    goto :goto_1

    :cond_1
    :goto_0
    move v2, v1

    .line 3
    :goto_1
    iget-wide v3, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    const/16 v3, 0x1a

    const/4 v4, 0x6

    if-eqz v2, :cond_4

    if-eqz p1, :cond_2

    .line 4
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 5
    :cond_2
    iget v5, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->sectionToDetail:I

    if-eq v5, v4, :cond_3

    if-eq v5, v3, :cond_3

    return-void

    .line 6
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isArtistDetailPage()Z

    .line 7
    iget-object v5, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isArtistDetailPage()Z

    move-result v6

    xor-int/2addr v1, v6

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v5, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    goto :goto_2

    .line 8
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v5}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 9
    :goto_2
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->fastScrollerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v5}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 10
    iget v11, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->sectionToDetail:I

    if-eq v11, v4, :cond_9

    const/16 v1, 0x8

    if-eq v11, v1, :cond_7

    if-eq v11, v3, :cond_6

    const/16 v0, 0x21

    if-eq v11, v0, :cond_5

    .line 11
    iget-object v7, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    .line 12
    iget-wide v8, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 13
    iget-object v10, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    .line 14
    filled-new-array {p1}, [Lcom/apple/android/medialibrary/results/l;

    move-result-object v12

    move-object v6, p0

    .line 15
    invoke-direct/range {v6 .. v12}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->createDataSourceWithMultipleSubsections(Ljava/lang/String;JLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V

    return-void

    :cond_5
    move-object v0, p0

    .line 16
    iget-object v2, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->seeMoreTitle:Ljava/lang/String;

    .line 17
    iget-wide v3, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 18
    iget-object v5, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    const/16 v6, 0x1a

    move-object v1, p1

    .line 19
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->createDataSourceForLinearContent(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;JLjava/lang/String;I)V

    return-void

    :cond_6
    move-object v0, p0

    move-object v1, p1

    .line 20
    iget-object v2, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->seeMoreTitle:Ljava/lang/String;

    .line 21
    iget-wide v3, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 22
    iget-object v5, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    const/16 v6, 0x1b

    .line 23
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->createDataSourceForLinearContent(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;JLjava/lang/String;I)V

    return-void

    :cond_7
    move-object v6, p0

    move-object v1, p1

    .line 24
    iget-object v7, v6, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    .line 25
    iget-wide v8, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 26
    iget-object v10, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    .line 27
    filled-new-array {v1}, [Lcom/apple/android/medialibrary/results/l;

    move-result-object v12

    .line 28
    invoke-direct/range {v6 .. v12}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->createDataSourceWithMultipleSubsections(Ljava/lang/String;JLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V

    if-eqz v1, :cond_8

    .line 29
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result v0

    :cond_8
    invoke-direct {v6, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setupIndexListView(I)V

    return-void

    :cond_9
    move-object v6, p0

    move-object v1, p1

    .line 30
    invoke-direct {v6, v1, p2, v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showCombinedResultForArtist(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;Z)V

    return-void
.end method

.method private final onAlbumSubSectionQueryResult(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V
    .locals 12

    const/4 v3, 0x1

    const/4 v7, 0x0

    .line 31
    iget v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    invoke-direct {p0, p1, v4}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibrarySection(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)Ljava/util/List;

    move-result-object v8

    if-eqz v8, :cond_0

    .line 32
    invoke-interface {v8}, Ljava/util/List;->size()I

    :cond_0
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    iput-boolean v7, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isLoadInProgress:Z

    const/4 v4, 0x0

    if-eqz p1, :cond_1

    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    move-result-object v5

    if-eqz v5, :cond_1

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getMusic_video()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    move-result-object v5

    if-eqz v5, :cond_1

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    move-result-object v5

    goto :goto_0

    :cond_1
    move-object v5, v4

    :goto_0
    if-eqz p1, :cond_2

    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getAlbum()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    move-result-object v4

    .line 36
    :cond_2
    iget v1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->sectionToDetail:I

    const/4 v6, 0x6

    if-ne v1, v6, :cond_6

    .line 37
    move-object v1, v5

    check-cast v1, Ljava/util/Collection;

    if-eqz v1, :cond_3

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    :cond_3
    move-object v1, v4

    check-cast v1, Ljava/util/Collection;

    if-eqz v1, :cond_5

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_1

    :cond_4
    move v9, v7

    goto :goto_2

    :cond_5
    :goto_1
    move v9, v3

    goto :goto_2

    .line 38
    :cond_6
    move-object v1, v8

    check-cast v1, Ljava/util/Collection;

    if-eqz v1, :cond_5

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_1

    .line 39
    :goto_2
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v10}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 40
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->fastScrollerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    invoke-virtual {v1, v10}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    move-object v1, v5

    .line 41
    iget v5, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->sectionToDetail:I

    if-eq v5, v6, :cond_a

    const/16 v1, 0x8

    if-eq v5, v1, :cond_7

    if-eqz p2, :cond_d

    .line 42
    iget-wide v10, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 43
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    .line 44
    iget-object v4, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    .line 45
    new-array v6, v3, [Ljava/util/List;

    aput-object v8, v6, v7

    move-object v0, p0

    move-wide v2, v10

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->createDataSourceWithMultipleSubsections(Ljava/lang/String;JLjava/lang/String;I[Ljava/util/List;)V

    goto :goto_4

    :cond_7
    if-eqz p2, :cond_8

    .line 46
    iget-wide v10, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 47
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    .line 48
    iget-object v4, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    .line 49
    new-array v6, v3, [Ljava/util/List;

    aput-object v8, v6, v7

    move-object v0, p0

    move-wide v2, v10

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->createDataSourceWithMultipleSubsections(Ljava/lang/String;JLjava/lang/String;I[Ljava/util/List;)V

    :cond_8
    if-eqz v8, :cond_9

    .line 50
    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v7

    :cond_9
    invoke-direct {p0, v7}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setupIndexListView(I)V

    goto :goto_4

    :cond_a
    if-eqz p2, :cond_d

    .line 51
    iget-wide v5, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 52
    move-object v8, v4

    check-cast v8, Ljava/util/Collection;

    if-eqz v8, :cond_c

    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_b

    move-object v4, v1

    move-wide v10, v5

    goto :goto_3

    .line 53
    :cond_b
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    move-object v8, v4

    .line 54
    iget-object v4, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    move-wide v10, v5

    .line 55
    iget v5, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->sectionToDetail:I

    new-array v6, v3, [Ljava/util/List;

    aput-object v8, v6, v7

    move-object v0, p0

    move-wide v2, v10

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->createDataSourceWithMultipleSubsections(Ljava/lang/String;JLjava/lang/String;I[Ljava/util/List;)V

    goto :goto_4

    :cond_c
    move-wide v10, v5

    move-object v4, v1

    .line 56
    :goto_3
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    .line 57
    iget-object v2, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    .line 58
    iget v5, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->sectionToDetail:I

    new-array v6, v3, [Ljava/util/List;

    aput-object v4, v6, v7

    move-object v0, p0

    move-object v4, v2

    move-wide v2, v10

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->createDataSourceWithMultipleSubsections(Ljava/lang/String;JLjava/lang/String;I[Ljava/util/List;)V

    :cond_d
    :goto_4
    if-eqz v9, :cond_e

    const/4 v1, 0x3

    .line 59
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showError(I)V

    :cond_e
    return-void
.end method

.method private final onQueryResult(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p3

    instance-of v2, v1, Lcom/apple/android/music/library/LibraryDetailsViewModel$g;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Lcom/apple/android/music/library/LibraryDetailsViewModel$g;

    iget v3, v2, Lcom/apple/android/music/library/LibraryDetailsViewModel$g;->d:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/apple/android/music/library/LibraryDetailsViewModel$g;->d:I

    :goto_0
    move-object v9, v2

    goto :goto_1

    :cond_0
    new-instance v2, Lcom/apple/android/music/library/LibraryDetailsViewModel$g;

    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel$g;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lkotlin/coroutines/Continuation;)V

    goto :goto_0

    :goto_1
    iget-object v1, v9, Lcom/apple/android/music/library/LibraryDetailsViewModel$g;->b:Ljava/lang/Object;

    .line 1
    sget-object v10, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    iget v2, v9, Lcom/apple/android/music/library/LibraryDetailsViewModel$g;->d:I

    const/4 v11, 0x0

    const/4 v12, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v12, :cond_1

    iget-object v0, v9, Lcom/apple/android/music/library/LibraryDetailsViewModel$g;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->shouldTurnOffFastScroller(I)Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->turnOffFastScroller:Z

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/16 v7, 0x1c

    const/4 v8, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    .line 4
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateStructureController$default(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILjava/lang/String;JLjava/lang/String;ILjava/lang/Object;)V

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dataSource:Lf9/b;

    if-eqz v1, :cond_3

    iget-object v1, v1, Lf9/b;->e:Ljava/util/List;

    if-eqz v1, :cond_3

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    .line 6
    new-instance v2, Ljava/lang/Integer;

    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 7
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isTopLibrarySection()Z

    move-result v1

    if-eqz v1, :cond_9

    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dataSource:Lf9/b;

    if-eqz v1, :cond_4

    iget-object v1, v1, Lf9/b;->e:Ljava/util/List;

    goto :goto_2

    :cond_4
    const/4 v1, 0x0

    :goto_2
    check-cast v1, Ljava/util/Collection;

    if-eqz v1, :cond_5

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_9

    .line 8
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    if-eqz v1, :cond_7

    sget-object v2, Lja/Y;->a:Lja/Y;

    iput-object p0, v9, Lcom/apple/android/music/library/LibraryDetailsViewModel$g;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    iput v12, v9, Lcom/apple/android/music/library/LibraryDetailsViewModel$g;->d:I

    invoke-virtual {v2, v1, v9}, Lja/Y;->m(Lcom/apple/android/music/library/model/LibrarySections;Lgi/c;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v10, :cond_6

    return-object v10

    :cond_6
    move-object v0, p0

    :goto_3
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-ne v1, v12, :cond_8

    move v11, v12

    goto :goto_4

    :cond_7
    move-object v0, p0

    :cond_8
    :goto_4
    if-eqz v11, :cond_a

    const/4 v1, 0x6

    .line 9
    invoke-virtual {v0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showError(I)V

    goto :goto_5

    :cond_9
    move-object v0, p0

    .line 10
    :cond_a
    iget-object v0, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 11
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 13
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object v0
.end method

.method private final onQueryResult(Lcom/apple/android/medialibrary/results/l;I)V
    .locals 10

    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isLoadInProgress:Z

    .line 15
    invoke-direct {p0, p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->shouldTurnOffFastScroller(I)Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->turnOffFastScroller:Z

    if-eqz p1, :cond_0

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result v0

    :cond_0
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setupIndexListView(I)V

    const/16 v8, 0x1c

    const/4 v9, 0x0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    .line 17
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateStructureController$default(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;ILjava/lang/Object;)V

    if-eqz v2, :cond_1

    .line 18
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result p0

    if-nez p0, :cond_1

    return-void

    .line 19
    :cond_1
    iget-object p0, v1, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method

.method private static final onStart$lambda$11(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final queryArtistForFavoriteStatusById()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/library/LibraryDetailsViewModel$h;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel$h;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private final queryCmdForArtistFavoriteStatusDetailPage()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/Artist;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySearchAdamId:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 21
    .line 22
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setPersistentId(J)V

    .line 23
    .line 24
    .line 25
    new-instance p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 26
    .line 27
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    new-instance v0, LN6/b$a;

    .line 35
    .line 36
    invoke-direct {v0}, LN6/b$a;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v1, LN6/b;

    .line 40
    .line 41
    invoke-direct {v1, v0}, LN6/b;-><init>(LN6/b$a;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const/4 v1, 0x2

    .line 49
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    filled-new-array {v1}, [Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {v1}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const/4 v1, 0x1

    .line 66
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryOnlyEntityMetadata(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 71
    .line 72
    .line 73
    return-object p0
.end method

.method private final queryCmdForArtistFetchableDetailPage()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/Artist;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySearchAdamId:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 21
    .line 22
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setPersistentId(J)V

    .line 23
    .line 24
    .line 25
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 26
    .line 27
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v1, LN6/b$a;

    .line 35
    .line 36
    invoke-direct {v1}, LN6/b$a;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v2, LN6/b;

    .line 40
    .line 41
    invoke-direct {v2, v1}, LN6/b;-><init>(LN6/b$a;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->artistFetchableParams:Ljava/util/Map;

    .line 49
    .line 50
    invoke-virtual {v1, p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    const/4 v1, 0x1

    .line 55
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    filled-new-array {v1}, [Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v1}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const/4 v1, 0x0

    .line 72
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->ignoreCache(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 77
    .line 78
    .line 79
    return-object v0
.end method

.method private final registerLibrarySectionSearchResultsListener()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySectionSearchResultsJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySectionSearchResultsJob:LNj/r0;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v2, Lcom/apple/android/music/library/LibraryDetailsViewModel$i;

    .line 25
    .line 26
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel$i;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    const/4 v3, 0x3

    .line 30
    invoke-static {v0, v1, v1, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySectionSearchResultsJob:LNj/r0;

    .line 35
    .line 36
    return-void
.end method

.method private static final reinitializeLibrary$lambda$10(Lcom/apple/android/music/library/LibraryDetailsViewModel;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->hideProgressLoader()V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x4

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showError(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static final reinitializeLibrary$lambda$9(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 2

    .line 1
    const-string v0, "initializeError"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->hideProgressLoader()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 14
    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const/4 v0, 0x0

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    move-object v1, p1

    .line 32
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 33
    .line 34
    iget-object v1, v1, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move-object v1, v0

    .line 38
    :goto_0
    if-eqz p1, :cond_1

    .line 39
    .line 40
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 41
    .line 42
    iget-object v0, p1, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;

    .line 43
    .line 44
    :cond_1
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 45
    .line 46
    if-ne v1, p1, :cond_2

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    sget-object p1, Lcom/apple/android/medialibrary/results/h$a;->InitialLoadContainersFailed:Lcom/apple/android/medialibrary/results/h$a;

    .line 51
    .line 52
    iget-object v0, v0, Lcom/apple/android/medialibrary/results/h;->a:Lcom/apple/android/medialibrary/results/h$a;

    .line 53
    .line 54
    if-ne v0, p1, :cond_2

    .line 55
    .line 56
    const/4 p1, 0x4

    .line 57
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showError(I)V

    .line 58
    .line 59
    .line 60
    :cond_2
    return-void
.end method

.method private final setupAlbumsDetailsPageForType()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->sectionToDetail:I

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    const/4 v2, 0x3

    .line 5
    const/4 v3, 0x0

    .line 6
    if-eq v0, v1, :cond_8

    .line 7
    .line 8
    const/4 v1, 0x7

    .line 9
    if-eq v0, v1, :cond_6

    .line 10
    .line 11
    const/16 v1, 0x8

    .line 12
    .line 13
    if-eq v0, v1, :cond_4

    .line 14
    .line 15
    const/16 v1, 0x1a

    .line 16
    .line 17
    if-eq v0, v1, :cond_2

    .line 18
    .line 19
    const/16 v2, 0x21

    .line 20
    .line 21
    if-eq v0, v2, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iput v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 31
    .line 32
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getShowSeasons(J)Lzh/m;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    :cond_1
    new-instance v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 42
    .line 43
    iput-wide v1, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySearchAdamId:Ljava/lang/String;

    .line 46
    .line 47
    iput-object v1, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    .line 48
    .line 49
    invoke-direct {p0, v3, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleAlbumSubsectionQueryResult(Lzh/m;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    const/16 v0, 0x1b

    .line 54
    .line 55
    iput v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 56
    .line 57
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 62
    .line 63
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getSeasonEpisodes(J)Lzh/m;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    :cond_3
    new-instance v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 68
    .line 69
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 70
    .line 71
    .line 72
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 73
    .line 74
    iput-wide v1, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 75
    .line 76
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySearchAdamId:Ljava/lang/String;

    .line 77
    .line 78
    iput-object v1, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    .line 79
    .line 80
    invoke-direct {p0, v3, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleAlbumSubsectionQueryResult(Lzh/m;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_4
    iput v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 85
    .line 86
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 87
    .line 88
    if-eqz v0, :cond_5

    .line 89
    .line 90
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 91
    .line 92
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getGenreAlbums(J)Lzh/m;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    :cond_5
    new-instance v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 97
    .line 98
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-direct {p0, v3, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleAlbumSubsectionQueryResult(Lzh/m;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_6
    iput v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 106
    .line 107
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 108
    .line 109
    if-eqz v0, :cond_7

    .line 110
    .line 111
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 112
    .line 113
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getComposerAlbums(J)Lzh/m;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    :cond_7
    new-instance v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 118
    .line 119
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 120
    .line 121
    .line 122
    invoke-direct {p0, v3, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleAlbumSubsectionQueryResult(Lzh/m;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :cond_8
    iput v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 127
    .line 128
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 129
    .line 130
    if-eqz v0, :cond_9

    .line 131
    .line 132
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 133
    .line 134
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getArtistAlbums(J)Lzh/m;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    :cond_9
    new-instance v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;

    .line 139
    .line 140
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 141
    .line 142
    .line 143
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 144
    .line 145
    iput-wide v1, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 146
    .line 147
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySearchAdamId:Ljava/lang/String;

    .line 148
    .line 149
    iput-object v1, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->b:Ljava/lang/String;

    .line 150
    .line 151
    invoke-direct {p0, v3, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleAlbumSubsectionQueryResult(Lzh/m;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method private final setupAlbumsDetailsPageForTypeWithSearchFilter()V
    .locals 6

    .line 1
    iget v0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->sectionToDetail:I

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    const/4 v2, 0x3

    .line 5
    const/4 v3, 0x0

    .line 6
    if-eq v0, v1, :cond_5

    .line 7
    .line 8
    const/4 v1, 0x7

    .line 9
    if-eq v0, v1, :cond_4

    .line 10
    .line 11
    const/16 v1, 0x8

    .line 12
    .line 13
    if-eq v0, v1, :cond_3

    .line 14
    .line 15
    const/16 v1, 0x1a

    .line 16
    .line 17
    if-eq v0, v1, :cond_2

    .line 18
    .line 19
    const/16 v2, 0x21

    .line 20
    .line 21
    if-eq v0, v2, :cond_0

    .line 22
    .line 23
    move-object v2, v3

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    iput v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 26
    .line 27
    iget-wide v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 28
    .line 29
    invoke-static {v2, v0, v1}, LF9/o;->h(IJ)LM6/d;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 34
    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getShowSeasonsParams()LN6/g;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    :cond_1
    :goto_0
    move-object v2, v0

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    const/16 v0, 0x1b

    .line 44
    .line 45
    iput v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 46
    .line 47
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 48
    .line 49
    sget-object v1, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 50
    .line 51
    iget-wide v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 52
    .line 53
    new-instance v2, LM6/d;

    .line 54
    .line 55
    invoke-direct {v2, v0, v1, v4, v5}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 59
    .line 60
    if-eqz v0, :cond_6

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getSeasonEpisodesParams()LN6/g;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    iput v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 68
    .line 69
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeGenre:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 70
    .line 71
    sget-object v1, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 72
    .line 73
    iget-wide v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 74
    .line 75
    new-instance v2, LM6/d;

    .line 76
    .line 77
    invoke-direct {v2, v0, v1, v4, v5}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 81
    .line 82
    if-eqz v0, :cond_6

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getGenreAlbumsParams()LN6/g;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    goto :goto_1

    .line 89
    :cond_4
    iput v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 90
    .line 91
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeComposer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 92
    .line 93
    sget-object v1, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 94
    .line 95
    iget-wide v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 96
    .line 97
    new-instance v2, LM6/d;

    .line 98
    .line 99
    invoke-direct {v2, v0, v1, v4, v5}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 103
    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getComposerAlbumsParams()LN6/g;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    goto :goto_1

    .line 111
    :cond_5
    iput v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 112
    .line 113
    iget-wide v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 114
    .line 115
    invoke-static {v1, v4, v5}, LF9/o;->h(IJ)LM6/d;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 120
    .line 121
    if-eqz v1, :cond_1

    .line 122
    .line 123
    invoke-virtual {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getArtistAlbumsParams()LN6/g;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    goto :goto_0

    .line 128
    :cond_6
    :goto_1
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    if-eqz v3, :cond_7

    .line 135
    .line 136
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getSearchMediaParams()LN6/g;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-direct {p0, v3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getSearchDownloadState(LN6/g;)LN6/g$a;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-interface {v0, v1}, LN6/g;->b(LN6/g$a;)V

    .line 145
    .line 146
    .line 147
    invoke-interface {v0, v2}, LN6/g;->h(LM6/d;)V

    .line 148
    .line 149
    .line 150
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->searchWordFilter:Ljava/lang/String;

    .line 151
    .line 152
    if-eqz v1, :cond_7

    .line 153
    .line 154
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 155
    .line 156
    if-eqz p0, :cond_7

    .line 157
    .line 158
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 159
    .line 160
    invoke-interface {p0, v1, v0, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;->searchLibrary(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;)V

    .line 161
    .line 162
    .line 163
    :cond_7
    return-void
.end method

.method private final setupDetailPage(Lcom/apple/android/music/library/model/LibrarySections;)I
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$c;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p0, p0, p1

    const/4 p1, 0x4

    packed-switch p0, :pswitch_data_0

    const/4 p0, 0x0

    return p0

    :pswitch_0
    const/4 p0, 0x7

    return p0

    :pswitch_1
    const/4 p0, 0x5

    return p0

    :pswitch_2
    const/16 p0, 0x8

    return p0

    :pswitch_3
    const/4 p0, 0x2

    return p0

    :pswitch_4
    const/4 p0, 0x1

    return p0

    :pswitch_5
    const/4 p0, 0x6

    return p0

    :pswitch_6
    const/4 p0, 0x3

    return p0

    :pswitch_7
    return p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final setupDetailPage(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getSearchWordFilter()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_2

    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setupDetailPageWithSearchFilter()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0

    .line 5
    :cond_2
    :goto_1
    sget-object v0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->TAG:Ljava/lang/String;

    iget-object v2, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    iget-boolean v2, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType:Z

    if-eqz v2, :cond_3

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setupAlbumsDetailsPageForType()V

    goto :goto_3

    .line 9
    :cond_3
    iget-object v2, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    if-nez v2, :cond_4

    const/4 v2, -0x1

    goto :goto_2

    :cond_4
    sget-object v3, Lcom/apple/android/music/library/LibraryDetailsViewModel$c;->a:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v3, v2

    :goto_2
    const/4 v3, 0x1

    const/4 v4, 0x4

    packed-switch v2, :pswitch_data_0

    .line 10
    iget-object p0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "setupDetailPage: err not implemented "

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    invoke-static {p0}, LNj/K;->c(I)V

    .line 11
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0

    :pswitch_0
    const/4 v0, 0x7

    .line 12
    iput v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 13
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryComposers()Lzh/m;

    move-result-object v1

    :cond_5
    invoke-direct {p0, v1, v0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleQueryResult(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    .line 14
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    if-ne p0, p1, :cond_6

    return-object p0

    .line 15
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0

    :pswitch_1
    const/4 v0, 0x5

    .line 16
    iput v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 17
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    if-eqz v2, :cond_7

    invoke-virtual {v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryCompilations()Lzh/m;

    move-result-object v1

    :cond_7
    invoke-direct {p0, v1, v0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleQueryResult(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    .line 18
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    if-ne p0, p1, :cond_8

    return-object p0

    .line 19
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0

    :pswitch_2
    const/16 v0, 0x8

    .line 20
    iput v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 21
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    if-eqz v2, :cond_9

    invoke-virtual {v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryGenres()Lzh/m;

    move-result-object v1

    :cond_9
    invoke-direct {p0, v1, v0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleQueryResult(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    .line 22
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    if-ne p0, p1, :cond_a

    return-object p0

    .line 23
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0

    :pswitch_3
    const/4 v0, 0x2

    .line 24
    iput v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 25
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    if-eqz v2, :cond_b

    invoke-virtual {v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryMusicVideos()Lzh/m;

    move-result-object v1

    :cond_b
    invoke-direct {p0, v1, v0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleQueryResult(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    .line 26
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    if-ne p0, p1, :cond_c

    return-object p0

    .line 27
    :cond_c
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0

    .line 28
    :pswitch_4
    iput v3, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 29
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySongs()Lzh/m;

    move-result-object v1

    :cond_d
    invoke-direct {p0, v1, v3, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleQueryResult(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    .line 30
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    if-ne p0, p1, :cond_e

    return-object p0

    .line 31
    :cond_e
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0

    :pswitch_5
    const/4 v0, 0x6

    .line 32
    iput v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 33
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    if-eqz v2, :cond_f

    invoke-virtual {v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryArtists()Lzh/m;

    move-result-object v1

    :cond_f
    invoke-direct {p0, v1, v0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleQueryResult(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    .line 34
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    if-ne p0, p1, :cond_10

    return-object p0

    .line 35
    :cond_10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0

    :pswitch_6
    const/4 v0, 0x3

    .line 36
    iput v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 37
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    if-eqz v2, :cond_11

    invoke-virtual {v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryAlbums()Lzh/m;

    move-result-object v1

    :cond_11
    invoke-direct {p0, v1, v0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleQueryResult(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    .line 38
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    if-ne p0, p1, :cond_12

    return-object p0

    .line 39
    :cond_12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0

    .line 40
    :pswitch_7
    iput v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 41
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddItemToPlaylistMode:Z

    if-eqz v0, :cond_15

    .line 42
    iget-wide v5, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->parentPidForNewPlaylists:J

    .line 43
    new-instance v0, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    const/4 v2, 0x0

    invoke-direct {v0, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    iput-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 44
    iget-wide v7, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->parentPidForNewPlaylists:J

    invoke-virtual {v0, v7, v8, v3}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryRecentPlaylists(JI)Lzh/m;

    move-result-object v2

    if-eqz v2, :cond_13

    .line 45
    new-instance v1, Lcom/apple/android/music/library/LibraryDetailsViewModel$j;

    invoke-direct {v1, p0, v0, v5, v6}, Lcom/apple/android/music/library/LibraryDetailsViewModel$j;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/music/library/model/LibraryQueryHelper;J)V

    invoke-virtual {v2, v1}, Lzh/m;->f(LDh/g;)LMh/i;

    move-result-object v1

    .line 46
    :cond_13
    invoke-direct {p0, v1, v4, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleQueryResult(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    .line 47
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    if-ne p0, p1, :cond_14

    return-object p0

    .line 48
    :cond_14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0

    .line 49
    :cond_15
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    if-eqz v0, :cond_16

    iget-wide v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->parentPidForNewPlaylists:J

    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    move-result v5

    invoke-virtual {v0, v2, v3, v1, v5}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryPlaylists(JLjava/util/List;Z)Lzh/m;

    move-result-object v1

    :cond_16
    invoke-direct {p0, v1, v4, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleQueryResult(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    .line 50
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    if-ne p0, p1, :cond_17

    return-object p0

    .line 51
    :cond_17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0

    .line 52
    :pswitch_8
    iput v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 53
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    if-eqz v0, :cond_18

    iget-wide v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->parentPidForNewPlaylists:J

    invoke-virtual {v0, v2, v3, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryMadeForYou(JLN6/i$b;)Lzh/m;

    move-result-object v1

    :cond_18
    invoke-direct {p0, v1, v4, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->subscribeAndHandleQueryResult(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    .line 54
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    if-ne p0, p1, :cond_19

    return-object p0

    .line 55
    :cond_19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final setupDetailPageWithSearchFilter()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setupAlbumsDetailsPageForTypeWithSearchFilter()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeUnknown:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 12
    .line 13
    const/4 v2, -0x1

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    move v1, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    sget-object v3, Lcom/apple/android/music/library/LibraryDetailsViewModel$c;->a:[I

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    aget v1, v3, v1

    .line 25
    .line 26
    :goto_0
    const/4 v3, 0x0

    .line 27
    packed-switch v1, :pswitch_data_0

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 31
    .line 32
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    goto/16 :goto_2

    .line 36
    .line 37
    :pswitch_0
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryComposersParams()LN6/g;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    :cond_2
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeComposer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 46
    .line 47
    goto/16 :goto_2

    .line 48
    .line 49
    :pswitch_1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryCompilationsParams()LN6/g;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    :cond_3
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 58
    .line 59
    goto/16 :goto_2

    .line 60
    .line 61
    :pswitch_2
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 62
    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryGenresParams()LN6/g;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    :cond_4
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeGenre:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :pswitch_3
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 73
    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryMusicVideosParams()LN6/g;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    :cond_5
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :pswitch_4
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 84
    .line 85
    if-eqz v0, :cond_6

    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySongsParams()LN6/g;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    :cond_6
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :pswitch_5
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 95
    .line 96
    if-eqz v0, :cond_7

    .line 97
    .line 98
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryArtistsParams()LN6/g;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    :cond_7
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbumArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :pswitch_6
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 106
    .line 107
    if-eqz v0, :cond_8

    .line 108
    .line 109
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryAlbumsParams()LN6/g;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    :cond_8
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :pswitch_7
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddItemToPlaylistMode:Z

    .line 117
    .line 118
    if-eqz v0, :cond_9

    .line 119
    .line 120
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 121
    .line 122
    if-eqz v0, :cond_a

    .line 123
    .line 124
    iget-wide v3, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->parentPidForNewPlaylists:J

    .line 125
    .line 126
    sget-object v1, LN6/i$b;->USER_CREATED_PLAYLISTS:LN6/i$b;

    .line 127
    .line 128
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {v0, v3, v4, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryPlaylistsParams(JLjava/util/List;)LN6/g;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    goto :goto_1

    .line 137
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 138
    .line 139
    if-eqz v0, :cond_a

    .line 140
    .line 141
    iget-wide v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->parentPidForNewPlaylists:J

    .line 142
    .line 143
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    invoke-virtual {v0, v4, v5, v1, v3}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryPlaylistsParams(JLjava/util/List;Z)LN6/g;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    :cond_a
    :goto_1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :pswitch_8
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 159
    .line 160
    if-eqz v0, :cond_b

    .line 161
    .line 162
    iget-wide v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->parentPidForNewPlaylists:J

    .line 163
    .line 164
    invoke-virtual {v0, v4, v5, v3}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryMadeForYouParams(JLN6/i$b;)LN6/g;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    :cond_b
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 169
    .line 170
    :goto_2
    if-eqz v3, :cond_e

    .line 171
    .line 172
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getSearchMediaParams()LN6/g;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    iget-object v4, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 177
    .line 178
    if-nez v4, :cond_c

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :cond_c
    sget-object v2, Lcom/apple/android/music/library/LibraryDetailsViewModel$c;->a:[I

    .line 182
    .line 183
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 184
    .line 185
    .line 186
    move-result v4

    .line 187
    aget v2, v2, v4

    .line 188
    .line 189
    :goto_3
    const/4 v4, 0x1

    .line 190
    if-eq v2, v4, :cond_d

    .line 191
    .line 192
    const/4 v4, 0x2

    .line 193
    if-eq v2, v4, :cond_d

    .line 194
    .line 195
    const/4 v4, 0x6

    .line 196
    if-eq v2, v4, :cond_d

    .line 197
    .line 198
    goto :goto_4

    .line 199
    :cond_d
    move-object v1, v3

    .line 200
    :goto_4
    invoke-direct {p0, v3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getSearchDownloadState(LN6/g;)LN6/g$a;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    invoke-interface {v1, v2}, LN6/g;->b(LN6/g$a;)V

    .line 205
    .line 206
    .line 207
    invoke-interface {v3}, LN6/g;->e()Z

    .line 208
    .line 209
    .line 210
    move-result v2

    .line 211
    invoke-interface {v1, v2}, LN6/g;->c(Z)V

    .line 212
    .line 213
    .line 214
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->searchWordFilter:Ljava/lang/String;

    .line 215
    .line 216
    if-eqz v2, :cond_e

    .line 217
    .line 218
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 219
    .line 220
    if-eqz p0, :cond_e

    .line 221
    .line 222
    invoke-interface {p0, v2, v1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;->searchLibrary(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;)V

    .line 223
    .line 224
    .line 225
    :cond_e
    return-void

    .line 226
    nop

    .line 227
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final setupIndexListView(I)V
    .locals 1

    .line 1
    const/16 v0, 0x32

    .line 2
    .line 3
    if-lt p1, v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->enableDisableFastScroller(Z)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->enableDisableFastScroller(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private final setupResults(Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance p0, Lcom/apple/android/music/medialibrary/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, p0}, Lcom/apple/android/medialibrary/results/l;->addObserver(LZ6/f$a;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method private final shouldLoadData()Z
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->searchWordFilter:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->forceReloadData:Z

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    :cond_1
    iput-boolean v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->forceReloadData:Z

    .line 18
    .line 19
    return v1

    .line 20
    :cond_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v3, -0x1

    .line 25
    if-eqz v0, :cond_3

    .line 26
    .line 27
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 30
    .line 31
    .line 32
    move-result-wide v4

    .line 33
    long-to-int v0, v4

    .line 34
    goto :goto_0

    .line 35
    :cond_3
    move v0, v3

    .line 36
    :goto_0
    if-ne v0, v3, :cond_4

    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_4
    iget v3, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->svQueryResultVersionNumber:I

    .line 40
    .line 41
    if-eqz v3, :cond_5

    .line 42
    .line 43
    if-eq v3, v0, :cond_5

    .line 44
    .line 45
    move v0, v1

    .line 46
    goto :goto_1

    .line 47
    :cond_5
    move v0, v2

    .line 48
    :goto_1
    if-nez v3, :cond_6

    .line 49
    .line 50
    move v3, v1

    .line 51
    goto :goto_2

    .line 52
    :cond_6
    move v3, v2

    .line 53
    :goto_2
    iget-boolean v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isLoadInProgress:Z

    .line 54
    .line 55
    if-nez v4, :cond_8

    .line 56
    .line 57
    if-nez v3, :cond_7

    .line 58
    .line 59
    if-eqz v0, :cond_8

    .line 60
    .line 61
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 62
    .line 63
    if-eqz p0, :cond_8

    .line 64
    .line 65
    return v1

    .line 66
    :cond_8
    :goto_3
    return v2
.end method

.method private final shouldTurnOffFastScroller(I)Z
    .locals 0

    .line 1
    const/4 p0, 0x2

    .line 2
    if-eq p1, p0, :cond_0

    .line 3
    .line 4
    const/4 p0, 0x4

    .line 5
    if-eq p1, p0, :cond_0

    .line 6
    .line 7
    const/16 p0, 0x8

    .line 8
    .line 9
    if-eq p1, p0, :cond_0

    .line 10
    .line 11
    const/16 p0, 0x1a

    .line 12
    .line 13
    if-eq p1, p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method private final showCombinedResultForArtist(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-wide v2, p2, Lcom/apple/android/music/library/LibraryDetailsViewModel$a;->a:J

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    invoke-virtual {v0, v2, v3, v4}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getMusicVideosForArtist(JZ)Lzh/m;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object v0, v1

    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lcom/apple/android/music/library/LibraryDetailsViewModel$k;

    .line 26
    .line 27
    invoke-direct {v1, p0, p3, p2, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel$k;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;ZLcom/apple/android/music/library/LibraryDetailsViewModel$a;Lcom/apple/android/medialibrary/results/l;)V

    .line 28
    .line 29
    .line 30
    new-instance p1, Lcom/apple/android/music/common/D0;

    .line 31
    .line 32
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v0, v1, p1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    :cond_1
    if-eqz v1, :cond_2

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->compositeDisposable:LAh/a;

    .line 46
    .line 47
    invoke-virtual {p0, v1}, LAh/a;->c(LAh/b;)Z

    .line 48
    .line 49
    .line 50
    :cond_2
    return-void
.end method

.method private final showContent()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasConnectivity:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 13
    :goto_1
    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDisableNonOfflineContent:Z

    .line 14
    .line 15
    new-instance v1, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 21
    .line 22
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v1, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setCurrentLibraryState(Lcom/apple/android/music/library/model/LibraryState;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadData()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setRefreshLayoutState()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private final showProgressLoader(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistLoaderLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistLoaderTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private final subscribeAndHandleAlbumSubsectionQueryResult(Lzh/m;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;",
            "Lcom/apple/android/music/library/LibraryDetailsViewModel$a;",
            ")V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance v0, Lcom/apple/android/music/common/D0;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, LMh/e;

    .line 21
    .line 22
    invoke-direct {v1, p1, v0}, LMh/e;-><init>(Lzh/m;LDh/e;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, Lcom/apple/android/music/library/LibraryDetailsViewModel$n;

    .line 26
    .line 27
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel$n;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V

    .line 28
    .line 29
    .line 30
    sget-object p2, LFh/a;->e:LFh/a$j;

    .line 31
    .line 32
    invoke-virtual {v1, p1, p2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    :goto_0
    if-eqz p1, :cond_1

    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->compositeDisposable:LAh/a;

    .line 41
    .line 42
    invoke-virtual {p0, p1}, LAh/a;->c(LAh/b;)Z

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method private final subscribeAndHandleQueryResult(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/library/LibraryDetailsViewModel$o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$o;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$o;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$o;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/library/LibraryDetailsViewModel$o;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$o;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$o;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget p2, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$o;->b:I

    .line 37
    .line 38
    iget-object p0, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$o;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 39
    .line 40
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    if-eqz p1, :cond_4

    .line 56
    .line 57
    iput-object p0, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$o;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 58
    .line 59
    iput p2, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$o;->b:I

    .line 60
    .line 61
    iput v3, v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$o;->e:I

    .line 62
    .line 63
    invoke-static {p1, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    if-ne p3, v1, :cond_3

    .line 68
    .line 69
    return-object v1

    .line 70
    :cond_3
    :goto_1
    check-cast p3, Lcom/apple/android/medialibrary/results/l;

    .line 71
    .line 72
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 73
    .line 74
    .line 75
    invoke-direct {p0, p3, p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->onQueryResult(Lcom/apple/android/medialibrary/results/l;I)V

    .line 76
    .line 77
    .line 78
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0
.end method

.method private final updateDataSourceCurrentPlayingItem(Lf9/b;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->reportedPlayingTrack:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lkotlin/Pair;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->getCurrentPlaybackPersistentId()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->getCurrentPlaybackId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    new-instance v2, Lkotlin/Pair;

    .line 24
    .line 25
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    move-object v0, v2

    .line 29
    :cond_0
    invoke-virtual {v0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/lang/Number;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 36
    .line 37
    .line 38
    move-result-wide v1

    .line 39
    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Ljava/lang/String;

    .line 44
    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    iput-wide v1, p1, Lf9/b;->H:J

    .line 48
    .line 49
    :cond_1
    if-eqz p1, :cond_2

    .line 50
    .line 51
    iput-object v0, p1, Lf9/b;->L:Ljava/lang/String;

    .line 52
    .line 53
    :cond_2
    if-eqz p1, :cond_5

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->getCurrentPlaybackState()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    const/4 v1, 0x1

    .line 60
    if-eq v0, v1, :cond_4

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->getCurrentPlaybackState()I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-nez p0, :cond_3

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    const/4 v1, 0x0

    .line 70
    :cond_4
    :goto_0
    iput-boolean v1, p1, Lf9/b;->M:Z

    .line 71
    .line 72
    :cond_5
    return-void
.end method

.method private final updateStructureController(Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->createDataSource(Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;)Lf9/b;

    move-result-object p2

    .line 2
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateStructureController(Lf9/b;Lcom/apple/android/medialibrary/results/l;)V

    const/4 p2, 0x0

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->l()I

    move-result p3

    goto :goto_0

    :cond_0
    move p3, p2

    :goto_0
    iput p3, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->svQueryResultVersionNumber:I

    if-eqz p1, :cond_1

    .line 4
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->k()I

    move-result p2

    :cond_1
    iput p2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->downloadsSvQueryResultVersionNumber:I

    return-void
.end method

.method private final updateStructureController(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILjava/lang/String;JLjava/lang/String;)V
    .locals 0

    .line 5
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->createDataSource(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILjava/lang/String;JLjava/lang/String;)Lf9/b;

    move-result-object p2

    .line 6
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateStructureController(Lf9/b;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V

    return-void
.end method

.method private final updateStructureController(Lf9/b;Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 7
    invoke-direct {p0, p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setupResults(Lcom/apple/android/medialibrary/results/l;)V

    const/4 p2, 0x0

    .line 8
    iput-boolean p2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isLoadInProgress:Z

    .line 9
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->invalidateStructureController(Lf9/b;)V

    return-void
.end method

.method private final updateStructureController(Lf9/b;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V
    .locals 0

    const/4 p2, 0x0

    .line 10
    iput-boolean p2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isLoadInProgress:Z

    .line 11
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->invalidateStructureController(Lf9/b;)V

    return-void
.end method

.method public static synthetic updateStructureController$default(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;ILjava/lang/Object;)V
    .locals 1

    and-int/lit8 p8, p7, 0x4

    const/4 v0, 0x0

    if-eqz p8, :cond_0

    move-object p3, v0

    :cond_0
    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_1

    const-wide/16 p4, 0x0

    :cond_1
    and-int/lit8 p7, p7, 0x10

    if-eqz p7, :cond_2

    move-object p6, v0

    .line 1
    :cond_2
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateStructureController(Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;)V

    return-void
.end method

.method public static synthetic updateStructureController$default(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILjava/lang/String;JLjava/lang/String;ILjava/lang/Object;)V
    .locals 1

    and-int/lit8 p8, p7, 0x4

    const/4 v0, 0x0

    if-eqz p8, :cond_0

    move-object p3, v0

    :cond_0
    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_1

    const-wide/16 p4, 0x0

    :cond_1
    and-int/lit8 p7, p7, 0x10

    if-eqz p7, :cond_2

    move-object p6, v0

    .line 2
    :cond_2
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateStructureController(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILjava/lang/String;JLjava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final favoriteArtist()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->detailPageArtist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :cond_0
    if-eqz v1, :cond_2

    .line 11
    .line 12
    check-cast v1, Lcom/apple/android/music/model/BaseContentItem;

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    invoke-static {v0}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-static {v1, v2, v0, v3}, LF9/o;->v(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/medialibrary/library/MediaLibrary$f;IZ)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->detailPageArtist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setLikeState(I)V

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->invalidateOptionsMenu()V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public final getAdapterPosition()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->adapterPosition:I

    .line 2
    .line 3
    return p0
.end method

.method public final getArtistWithNoContentLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->artistWithNoContentLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getArtworkBgColor()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->artworkBgColor:I

    .line 2
    .line 3
    return p0
.end method

.method public final getArtworkUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->artworkUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getContext()Landroid/content/Context;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getDetailPageArtist()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->detailPageArtist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDisableArtistDetailPageHeaderLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->disableArtistDetailPageHeaderLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDismissFragmentLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dismissFragmentLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDownloadsSvQueryResultVersionNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->downloadsSvQueryResultVersionNumber:I

    .line 2
    .line 3
    return p0
.end method

.method public final getErrorDescriptionLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorDescriptionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getErrorPageButtonVisible()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorPageButtonVisible:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getErrorTitleLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFastScrollerVisibleLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->fastScrollerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFilterByEntity()LF9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->filterByEntity:LF9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getForceReloadData()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->forceReloadData:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getIndex(J)I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->songsSearchQueryResultsIndices:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/medialibrary/results/l;->c(J)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0

    .line 13
    :cond_0
    return v0
.end method

.method public final getInvalidateOptionMenuLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->invalidateOptionMenuLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibraryResponse()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lf9/b;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->libraryResponse:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibrarySearchAdamId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySearchAdamId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPageContentType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 2
    .line 3
    return p0
.end method

.method public final getPageTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getParams()LN6/g;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 8
    .line 9
    new-instance v0, LN6/i$a;

    .line 10
    .line 11
    invoke-direct {v0}, LN6/i$a;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v2, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->setOfflineFilterParam(LN6/h$a;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-boolean v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    iput-boolean v1, v0, LN6/h$a;->f:Z

    .line 26
    .line 27
    :cond_1
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->parentPidForNewPlaylists:J

    .line 28
    .line 29
    iput-wide v1, v0, LN6/i$a;->m:J

    .line 30
    .line 31
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 32
    .line 33
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    iput-object p0, v0, LN6/h$a;->a:LN6/l;

    .line 38
    .line 39
    invoke-virtual {v0}, LN6/i$a;->a()LN6/g;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public final getParentPidForNewPlaylists()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->parentPidForNewPlaylists:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPidToDetail()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPlaybackFilterContentType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playbackFilterContentType:I

    .line 2
    .line 3
    return p0
.end method

.method public final getPlaybackFilterId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playbackFilterId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPlaylistErrorButtonLabelLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistErrorButtonLabelLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistLoaderLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistLoaderLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistLoaderTextLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistLoaderTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistTrackCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistTrackCount:I

    .line 2
    .line 3
    return p0
.end method

.method public final getPlaylistsLoaderVisibleLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistsLoaderVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPreviousDataSource()Lf9/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->previousDataSource:Lf9/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRefreshLayoutEnabledLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->refreshLayoutEnabledLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResources()Landroid/content/res/Resources;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "getResources(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public final getSearchResultsPageLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/search/Search2PageResultsViewModel$d;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageResultsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchViewContentDescription()Ljava/lang/String;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 2
    .line 3
    const/16 v1, 0x2e

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const v0, 0x7f1408ce

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :pswitch_0
    const v0, 0x7f140618

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :pswitch_1
    const v0, 0x7f140617

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_2
    const v0, 0x7f140615

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :pswitch_3
    const v0, 0x7f140616

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :pswitch_4
    const v0, 0x7f14061b

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0

    .line 58
    :pswitch_5
    const v0, 0x7f140614

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    :pswitch_6
    const v0, 0x7f14061a

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :pswitch_7
    const v0, 0x7f14061c

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0

    .line 82
    :cond_0
    const v0, 0x7f140619

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    nop

    .line 91
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final getSearchViewQueryHint()Ljava/lang/String;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 2
    .line 3
    const/16 v1, 0x2e

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const v0, 0x7f1408ce

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :pswitch_0
    const v0, 0x7f140618

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :pswitch_1
    const v0, 0x7f140617

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_2
    const v0, 0x7f140615

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :pswitch_3
    const v0, 0x7f140616

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :pswitch_4
    const v0, 0x7f14061b

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0

    .line 58
    :pswitch_5
    const v0, 0x7f140614

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    :pswitch_6
    const v0, 0x7f14061a

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :pswitch_7
    const v0, 0x7f14061c

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0

    .line 82
    :cond_0
    const v0, 0x7f140619

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    nop

    .line 91
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final getSeeMoreCollectionItemView()Lcom/apple/android/music/model/CollectionItemView;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->seeMoreCollectionItemView:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->seeMoreTitle:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v1, Lcom/apple/android/music/library/LibraryDetailsViewModel$d;

    .line 8
    .line 9
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel$d;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->seeMoreCollectionItemView:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->seeMoreCollectionItemView:Lcom/apple/android/music/model/CollectionItemView;

    .line 15
    .line 16
    return-object p0
.end method

.method public final getString(I)Ljava/lang/String;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    const-string p1, "getString(...)"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public final varargs getString(I[Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    const-string v0, "args"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    move-result-object p0

    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "getString(...)"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public final getSvQueryResultVersionNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->svQueryResultVersionNumber:I

    .line 2
    .line 3
    return p0
.end method

.method public final init(Landroid/os/Bundle;)V
    .locals 8

    .line 1
    const-string v0, "args"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "intent_key_is_playlist_folder"

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->ALBUMS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const-string v4, "intent_key_library_detail_pagetype_position"

    .line 20
    .line 21
    invoke-virtual {p1, v4, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-static {v5}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    iput-boolean v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasConnectivity:Z

    .line 41
    .line 42
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isLibraryDownloadedMusicMode()Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_0

    .line 47
    .line 48
    const-string v4, "intent_key_ignore_downloadd_mode"

    .line 49
    .line 50
    invoke-virtual {p1, v4, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-nez v4, :cond_0

    .line 55
    .line 56
    const/4 v4, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    move v4, v1

    .line 59
    :goto_0
    iput-boolean v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 60
    .line 61
    invoke-static {v3}, Lcom/apple/android/music/library/model/LibrarySections;->getItemAtPosition(I)Lcom/apple/android/music/library/model/LibrarySections;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {p0, v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setDetailTypeSection(Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 66
    .line 67
    .line 68
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-direct {p0, v3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setupDetailPage(Lcom/apple/android/music/library/model/LibrarySections;)I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    iput v3, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 76
    .line 77
    const-string v3, "intent_key_show_albums_for_type"

    .line 78
    .line 79
    invoke-virtual {p1, v3, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    iput v4, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->sectionToDetail:I

    .line 84
    .line 85
    const/16 v5, 0x21

    .line 86
    .line 87
    if-eq v4, v5, :cond_1

    .line 88
    .line 89
    packed-switch v4, :pswitch_data_0

    .line 90
    .line 91
    .line 92
    :pswitch_0
    goto :goto_1

    .line 93
    :pswitch_1
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->GENRES:Lcom/apple/android/music/library/model/LibrarySections;

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :pswitch_2
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->COMPOSERS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :pswitch_3
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :pswitch_4
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->COMPILATIONS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :pswitch_5
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :pswitch_6
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_1
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 112
    .line 113
    :goto_1
    iput-object v2, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->librarySectionToShowAlbumSubSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 114
    .line 115
    const-string v2, "intent_key_show_albums"

    .line 116
    .line 117
    invoke-virtual {p1, v2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    iput-boolean v2, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType:Z

    .line 122
    .line 123
    const-string v2, "intent_key_add_item_to_playlist"

    .line 124
    .line 125
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    iput-boolean v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddItemToPlaylistMode:Z

    .line 130
    .line 131
    const-string v2, "intent_key_library_detail_title"

    .line 132
    .line 133
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    iput-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    .line 138
    .line 139
    const-string v2, "intent_key_library_see_more_title"

    .line 140
    .line 141
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    iput-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->seeMoreTitle:Ljava/lang/String;

    .line 146
    .line 147
    const-string v2, "intent_key_new_playlist_parent_pid"

    .line 148
    .line 149
    const-wide/16 v4, 0x0

    .line 150
    .line 151
    invoke-virtual {p1, v2, v4, v5}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 152
    .line 153
    .line 154
    move-result-wide v6

    .line 155
    iput-wide v6, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->parentPidForNewPlaylists:J

    .line 156
    .line 157
    const-string v2, "medialibrary_pid"

    .line 158
    .line 159
    if-eqz v0, :cond_2

    .line 160
    .line 161
    invoke-virtual {p1, v2, v4, v5}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 162
    .line 163
    .line 164
    move-result-wide v6

    .line 165
    iput-wide v6, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->parentPidForNewPlaylists:J

    .line 166
    .line 167
    :cond_2
    const-string v0, "adamId"

    .line 168
    .line 169
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySearchAdamId:Ljava/lang/String;

    .line 174
    .line 175
    const-string v0, "num"

    .line 176
    .line 177
    iget v6, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->adapterPosition:I

    .line 178
    .line 179
    invoke-virtual {p1, v0, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    iput v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->adapterPosition:I

    .line 184
    .line 185
    invoke-virtual {p1, v2, v4, v5}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 186
    .line 187
    .line 188
    move-result-wide v6

    .line 189
    iput-wide v6, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 190
    .line 191
    invoke-virtual {p1, v3, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    iput v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playbackFilterContentType:I

    .line 196
    .line 197
    invoke-virtual {p1, v2, v4, v5}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 198
    .line 199
    .line 200
    move-result-wide v2

    .line 201
    iput-wide v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playbackFilterId:J

    .line 202
    .line 203
    const-string v0, "intent_key_filter_by_entity"

    .line 204
    .line 205
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    check-cast v0, LF9/a;

    .line 210
    .line 211
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->filterByEntity:LF9/a;

    .line 212
    .line 213
    const-string v0, "intent_key_playlist_track_count"

    .line 214
    .line 215
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    iput v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistTrackCount:I

    .line 220
    .line 221
    const-string v0, "artwork_url"

    .line 222
    .line 223
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->artworkUrl:Ljava/lang/String;

    .line 228
    .line 229
    const-string v0, "artwork_background_color"

    .line 230
    .line 231
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    iput p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->artworkBgColor:I

    .line 236
    .line 237
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->createSearchSession()V

    .line 238
    .line 239
    .line 240
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->registerLibrarySectionSearchResultsListener()V

    .line 241
    .line 242
    .line 243
    return-void

    .line 244
    nop

    .line 245
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_6
        :pswitch_0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final invalidateOptionsMenu()V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->invalidateOptionMenuLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Integer;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    add-int/2addr v0, v1

    .line 17
    const v1, 0x7fffffff

    .line 18
    .line 19
    .line 20
    rem-int/2addr v0, v1

    .line 21
    xor-int v2, v0, v1

    .line 22
    .line 23
    neg-int v3, v0

    .line 24
    or-int/2addr v3, v0

    .line 25
    and-int/2addr v2, v3

    .line 26
    shr-int/lit8 v2, v2, 0x1f

    .line 27
    .line 28
    and-int/2addr v1, v2

    .line 29
    add-int/2addr v1, v0

    .line 30
    :cond_0
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final isAddItemToPlaylistMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddItemToPlaylistMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isAddMusicToPlaylistMode()Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final isDisableNonOfflineContent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDisableNonOfflineContent:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isDownloadedMusicMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isErrorLayoutVisibleLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isFastScrollerEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isFastScrollerEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isFavoritedArtist()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->detailPageArtist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final isHasConnectivity()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasConnectivity:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isHasMixedContentTypes()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasMixedContentTypes:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isRefreshingLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isRefreshingLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isShowSearchViewInList()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final isSubHeaderPosition(I)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->libraryResponse:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lf9/b;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lf9/b;->t(I)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    const/4 p1, 0x1

    .line 23
    if-ne p0, p1, :cond_0

    .line 24
    .line 25
    return p1

    .line 26
    :cond_0
    return v0
.end method

.method public final loadData()V
    .locals 4

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 6
    .line 7
    sget-object v1, LXj/b;->b:LXj/b;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadDataErrorHandler:LNj/D;

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x2

    .line 22
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onCleared()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseViewModel;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->compositeDisposable:LAh/a;

    .line 5
    .line 6
    invoke-virtual {v0}, LAh/a;->d()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->compositeDisposable:LAh/a;

    .line 10
    .line 11
    iget-boolean v0, v0, LAh/a;->b:Z

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->compositeDisposable:LAh/a;

    .line 16
    .line 17
    invoke-virtual {v0}, LAh/a;->dispose()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->libraryResponse:Landroidx/lifecycle/MutableLiveData;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->libraryResponse:Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Lf9/b;

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0}, Lf9/b;->release()V

    .line 45
    .line 46
    .line 47
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->songsSearchQueryResultsIndices:Lcom/apple/android/medialibrary/results/l;

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 52
    .line 53
    .line 54
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemJob:LNj/r0;

    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    const/4 v2, 0x1

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-ne v0, v2, :cond_3

    .line 65
    .line 66
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemJob:LNj/r0;

    .line 67
    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 71
    .line 72
    .line 73
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemStateJob:LNj/r0;

    .line 74
    .line 75
    if-eqz v0, :cond_4

    .line 76
    .line 77
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-ne v0, v2, :cond_4

    .line 82
    .line 83
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemStateJob:LNj/r0;

    .line 84
    .line 85
    if-eqz v0, :cond_4

    .line 86
    .line 87
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 88
    .line 89
    .line 90
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySectionSearchResultsJob:LNj/r0;

    .line 91
    .line 92
    if-eqz v0, :cond_5

    .line 93
    .line 94
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-ne v0, v2, :cond_5

    .line 99
    .line 100
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySectionSearchResultsJob:LNj/r0;

    .line 101
    .line 102
    if-eqz v0, :cond_5

    .line 103
    .line 104
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 105
    .line 106
    .line 107
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dataSource:Lf9/b;

    .line 108
    .line 109
    if-eqz v0, :cond_6

    .line 110
    .line 111
    invoke-virtual {v0}, Lf9/b;->release()V

    .line 112
    .line 113
    .line 114
    iput-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dataSource:Lf9/b;

    .line 115
    .line 116
    :cond_6
    return-void
.end method

.method public final onDownloadedLibraryStateChanged()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasConnectivity:Z

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 22
    :goto_1
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDisableNonOfflineContent:Z

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setRefreshLayoutState()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadData()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onNetworkChange()V
    .locals 3

    .line 1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {v1}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasConnectivity:Z

    .line 17
    .line 18
    iget-boolean v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v0, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 29
    :goto_1
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDisableNonOfflineContent:Z

    .line 30
    .line 31
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isReinitializeLibraryPending:Z

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    iput-boolean v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isReinitializeLibraryPending:Z

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->reinitializeLibrary()V

    .line 38
    .line 39
    .line 40
    :cond_2
    return-void
.end method

.method public final onStart()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showContent()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isArtistDetailPage()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryArtistForFavoriteStatusById()V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getUpdateLibraryObserver()LSh/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-static {v0, v1}, LF9/o;->l(Lzh/k;Lzh/k;)LKh/o;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, LH6/d;

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    invoke-direct {v1, v2}, LH6/d;-><init>(I)V

    .line 26
    .line 27
    .line 28
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 29
    .line 30
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v0, v1, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->compositeDisposable:LAh/a;

    .line 42
    .line 43
    invoke-virtual {v1, v0}, LAh/a;->c(LAh/b;)Z

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isArtistDetailPage()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isLibraryArtistFetchable()V

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void
.end method

.method public final onUpdateLibraryEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 5

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isRefreshingLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget p1, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 14
    .line 15
    const/16 v0, 0x1e

    .line 16
    .line 17
    if-eq p1, v0, :cond_c

    .line 18
    .line 19
    const/16 v0, 0x32

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    const/4 v2, 0x1

    .line 23
    const/4 v3, -0x1

    .line 24
    if-eq p1, v0, :cond_5

    .line 25
    .line 26
    const/16 v0, 0x33

    .line 27
    .line 28
    if-eq p1, v0, :cond_4

    .line 29
    .line 30
    const/16 v0, 0x3c

    .line 31
    .line 32
    if-eq p1, v0, :cond_3

    .line 33
    .line 34
    const/16 v0, 0x3d

    .line 35
    .line 36
    if-eq p1, v0, :cond_c

    .line 37
    .line 38
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    long-to-int p1, v0

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move p1, v3

    .line 53
    :goto_0
    iget v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->svQueryResultVersionNumber:I

    .line 54
    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    if-eq v0, p1, :cond_1

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadData()V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    iget-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 64
    .line 65
    if-eqz p1, :cond_b

    .line 66
    .line 67
    iget p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->downloadsSvQueryResultVersionNumber:I

    .line 68
    .line 69
    if-eq p1, v3, :cond_b

    .line 70
    .line 71
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 78
    .line 79
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->a0()J

    .line 80
    .line 81
    .line 82
    move-result-wide v0

    .line 83
    long-to-int v3, v0

    .line 84
    :cond_2
    if-eq p1, v3, :cond_b

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadData()V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_3
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showError(I)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_4
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showError(I)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 99
    .line 100
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 101
    .line 102
    if-ne p1, v0, :cond_b

    .line 103
    .line 104
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    const/4 v0, 0x0

    .line 109
    if-eqz p1, :cond_6

    .line 110
    .line 111
    move-object v4, p1

    .line 112
    check-cast v4, Lcom/apple/android/medialibrary/library/a;

    .line 113
    .line 114
    iget-object v4, v4, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_6
    move-object v4, v0

    .line 118
    :goto_1
    if-eqz p1, :cond_7

    .line 119
    .line 120
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 121
    .line 122
    iget-object v0, p1, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;

    .line 123
    .line 124
    :cond_7
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 125
    .line 126
    if-ne v4, p1, :cond_b

    .line 127
    .line 128
    if-eqz v0, :cond_b

    .line 129
    .line 130
    iget-object p1, v0, Lcom/apple/android/medialibrary/results/h;->a:Lcom/apple/android/medialibrary/results/h$a;

    .line 131
    .line 132
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    if-nez p1, :cond_8

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_8
    sget-object v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$c;->b:[I

    .line 139
    .line 140
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    aget v3, v0, v3

    .line 145
    .line 146
    :goto_2
    if-eq v3, v2, :cond_a

    .line 147
    .line 148
    if-eq v3, v1, :cond_9

    .line 149
    .line 150
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :cond_9
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dismissFragmentLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 155
    .line 156
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 157
    .line 158
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :cond_a
    const/4 p1, 0x4

    .line 163
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showError(I)V

    .line 164
    .line 165
    .line 166
    :cond_b
    return-void

    .line 167
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadData()V

    .line 168
    .line 169
    .line 170
    return-void
.end method

.method public final reinitializeLibrary()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const v0, 0x7f14080d

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showProgressLoader(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getReinitializeInstanceSingle()Lzh/m;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, LG8/w;

    .line 31
    .line 32
    const/4 v2, 0x4

    .line 33
    invoke-direct {v1, p0, v2}, LG8/w;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 37
    .line 38
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v3, LI3/u;

    .line 42
    .line 43
    invoke-direct {v3, p0}, LI3/u;-><init>(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iput-object v3, v2, Lcom/apple/android/music/common/D0;->a:LDh/e;

    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public reloadFromCloudServiceEvent()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->a(Ljava/lang/Integer;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadData()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final resetSearch()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_3

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->libraryResponse:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lf9/b;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v0, v1

    .line 23
    :goto_0
    if-eqz v0, :cond_3

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->songsSearchQueryResultsIndices:Lcom/apple/android/medialibrary/results/l;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->libraryResponse:Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lf9/b;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    iput-boolean v1, v0, Lf9/b;->X:Z

    .line 50
    .line 51
    iget-object v1, v0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    .line 52
    .line 53
    :cond_2
    iput-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->songsSearchQueryResultsIndices:Lcom/apple/android/medialibrary/results/l;

    .line 54
    .line 55
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadData()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final setAdapterPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->adapterPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public final setAddItemToPlaylistMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddItemToPlaylistMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setArtworkBgColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->artworkBgColor:I

    .line 2
    .line 3
    return-void
.end method

.method public final setArtworkUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->artworkUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setConnectivity(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasConnectivity:Z

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showContent()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setDisableArtistDetailPageHeaderLiveData(Landroidx/lifecycle/MutableLiveData;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->disableArtistDetailPageHeaderLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    return-void
.end method

.method public final setDisableNonOfflineContent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDisableNonOfflineContent:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setDownloadedMusicMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setDownloadsSvQueryResultVersionNumber(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->downloadsSvQueryResultVersionNumber:I

    .line 2
    .line 3
    return-void
.end method

.method public final setErrorDescriptionLiveData(Landroidx/lifecycle/MutableLiveData;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorDescriptionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    return-void
.end method

.method public final setErrorLayoutVisibleLiveData(Landroidx/lifecycle/MutableLiveData;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    return-void
.end method

.method public final setErrorTitleLiveData(Landroidx/lifecycle/MutableLiveData;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    return-void
.end method

.method public final setFastScrollerEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isFastScrollerEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setForceReloadData(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->forceReloadData:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHasConnectivity(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasConnectivity:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHasMixedContentTypes(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasMixedContentTypes:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setLibrarySearchAdamId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->librarySearchAdamId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPageContentType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageContentType:I

    .line 2
    .line 3
    return-void
.end method

.method public final setPageTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pageTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setParentPidForNewPlaylists(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->parentPidForNewPlaylists:J

    .line 2
    .line 3
    return-void
.end method

.method public final setPidToDetail(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->pidToDetail:J

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaybackFilterContentType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playbackFilterContentType:I

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaybackFilterId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playbackFilterId:J

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylistsLoaderVisibleLiveData(Landroidx/lifecycle/MutableLiveData;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistsLoaderVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    return-void
.end method

.method public final setRefreshLayoutState()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddMusicToPlaylistMode()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->refreshLayoutEnabledLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 13
    .line 14
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->refreshLayoutEnabledLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 21
    .line 22
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final setSearchWordFilter(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "searchWordFilter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->searchWordFilter:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->searchWordFilter:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadData()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final setSvQueryResultVersionNumber(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->svQueryResultVersionNumber:I

    .line 2
    .line 3
    return-void
.end method

.method public final setUserVisibleHint(ZLandroid/os/Bundle;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    if-eqz p2, :cond_4

    .line 4
    .line 5
    const-string p1, "intent_key_library_downloaded_music"

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 8
    .line 9
    invoke-virtual {p2, p1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iget-boolean p2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 14
    .line 15
    if-eq p1, p2, :cond_2

    .line 16
    .line 17
    if-nez p2, :cond_1

    .line 18
    .line 19
    iget-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasConnectivity:Z

    .line 20
    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 27
    :goto_1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDisableNonOfflineContent:Z

    .line 28
    .line 29
    new-instance p1, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 30
    .line 31
    invoke-direct {p1, p2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->queryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadData()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    if-eqz p2, :cond_4

    .line 41
    .line 42
    iget p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->downloadsSvQueryResultVersionNumber:I

    .line 43
    .line 44
    const/4 p2, -0x1

    .line 45
    if-eq p1, p2, :cond_4

    .line 46
    .line 47
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->a0()J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    long-to-int p2, v0

    .line 60
    :cond_3
    if-eq p1, p2, :cond_4

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadData()V

    .line 63
    .line 64
    .line 65
    :cond_4
    return-void
.end method

.method public final showError(I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 4
    .line 5
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistsLoaderVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    if-ne p1, v0, :cond_1

    .line 18
    .line 19
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 20
    .line 21
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistsLoaderVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 27
    .line 28
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistLoaderTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 34
    .line 35
    const v0, 0x7f14080d

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    const/4 v0, 0x2

    .line 47
    if-ne p1, v0, :cond_2

    .line 48
    .line 49
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 50
    .line 51
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistsLoaderVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 57
    .line 58
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorPageButtonVisible:Landroidx/lifecycle/MutableLiveData;

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    const/4 v0, 0x3

    .line 70
    const/4 v1, 0x0

    .line 71
    if-ne p1, v0, :cond_6

    .line 72
    .line 73
    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isLoadInProgress:Z

    .line 74
    .line 75
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 76
    .line 77
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 83
    .line 84
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 85
    .line 86
    if-ne p1, v0, :cond_3

    .line 87
    .line 88
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->customizeErrorForPlaylist()V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_3
    iget-boolean p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 93
    .line 94
    if-eqz p1, :cond_4

    .line 95
    .line 96
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 97
    .line 98
    const v0, 0x7f140496

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorDescriptionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 109
    .line 110
    const v0, 0x7f140495

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 122
    .line 123
    const v0, 0x7f14049b

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    .line 138
    .line 139
    if-ne p1, v0, :cond_5

    .line 140
    .line 141
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorDescriptionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 142
    .line 143
    const v0, 0x7f14049c

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorDescriptionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 155
    .line 156
    const v0, 0x7f140499

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorPageButtonVisible:Landroidx/lifecycle/MutableLiveData;

    .line 167
    .line 168
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 169
    .line 170
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    return-void

    .line 174
    :cond_6
    const/4 v0, 0x4

    .line 175
    if-ne p1, v0, :cond_7

    .line 176
    .line 177
    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isLoadInProgress:Z

    .line 178
    .line 179
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 180
    .line 181
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 182
    .line 183
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 187
    .line 188
    const v1, 0x7f1405e4

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorDescriptionVisible:Landroidx/lifecycle/MutableLiveData;

    .line 199
    .line 200
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 201
    .line 202
    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorPageButtonVisible:Landroidx/lifecycle/MutableLiveData;

    .line 206
    .line 207
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistErrorButtonLabelLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 211
    .line 212
    const v0, 0x7f1405fb

    .line 213
    .line 214
    .line 215
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    return-void

    .line 223
    :cond_7
    const/4 v0, 0x5

    .line 224
    if-ne p1, v0, :cond_8

    .line 225
    .line 226
    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isLoadInProgress:Z

    .line 227
    .line 228
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 229
    .line 230
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 231
    .line 232
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 236
    .line 237
    const v0, 0x7f140781

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorDescriptionVisible:Landroidx/lifecycle/MutableLiveData;

    .line 248
    .line 249
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 250
    .line 251
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorPageButtonVisible:Landroidx/lifecycle/MutableLiveData;

    .line 255
    .line 256
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    return-void

    .line 260
    :cond_8
    const/4 v0, 0x6

    .line 261
    if-ne p1, v0, :cond_9

    .line 262
    .line 263
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 264
    .line 265
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 266
    .line 267
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorTitleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 271
    .line 272
    const v1, 0x7f1408f1

    .line 273
    .line 274
    .line 275
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorDescriptionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 283
    .line 284
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getFilterOnSearchWithNoResultsErrorDescription()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->errorPageButtonVisible:Landroidx/lifecycle/MutableLiveData;

    .line 292
    .line 293
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 294
    .line 295
    .line 296
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->playlistErrorButtonLabelLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 297
    .line 298
    const v0, 0x7f1405e9

    .line 299
    .line 300
    .line 301
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getString(I)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    :cond_9
    return-void
.end method

.method public final startStation(Landroid/app/Activity;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->detailPageArtist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p1, p0}, Lcom/apple/android/music/player/L0;->n(Landroid/app/Activity;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final unfavoriteArtist()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->detailPageArtist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :cond_0
    if-eqz v1, :cond_2

    .line 11
    .line 12
    check-cast v1, Lcom/apple/android/music/model/BaseContentItem;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-static {v0}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-static {v1, v2, v0, v0}, LF9/o;->v(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/medialibrary/library/MediaLibrary$f;IZ)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->detailPageArtist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setLikeState(I)V

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->invalidateOptionsMenu()V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method public final updateAdapterAtPos(IZ)V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p1, v0, :cond_2

    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dataSource:Lf9/b;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lf9/b;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-interface {p1, p2}, Lcom/apple/android/music/model/CollectionItemView;->setPlaying(Z)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dataSource:Lf9/b;

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    const/16 p2, 0xf4

    .line 26
    .line 27
    invoke-virtual {p1, p2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dataSource:Lf9/b;

    .line 31
    .line 32
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->invalidateStructureController(Lf9/b;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    :goto_0
    return-void
.end method

.method public final updateCurrentPlayingItem(JLjava/lang/String;)V
    .locals 8

    .line 1
    const-string v0, "newCurrentPlayingId"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->reportedPlayingTrack:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Lkotlin/Pair;

    .line 13
    .line 14
    invoke-direct {v2, v1, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dataSource:Lf9/b;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 29
    .line 30
    sget-object v1, LUj/q;->a:LOj/e;

    .line 31
    .line 32
    invoke-virtual {v1}, LOj/e;->z0()LOj/e;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemErrorHandler:LNj/D;

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    new-instance v2, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;

    .line 43
    .line 44
    const/4 v7, 0x0

    .line 45
    move-object v3, p0

    .line 46
    move-wide v4, p1

    .line 47
    move-object v6, p3

    .line 48
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;JLjava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 49
    .line 50
    .line 51
    const/4 p0, 0x2

    .line 52
    const/4 p1, 0x0

    .line 53
    invoke-static {v0, v1, p1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    iput-object p0, v3, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemJob:LNj/r0;

    .line 58
    .line 59
    :cond_0
    return-void
.end method

.method public final updateCurrentPlayingItemState(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->dataSource:Lf9/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 10
    .line 11
    sget-object v1, LUj/q;->a:LOj/e;

    .line 12
    .line 13
    invoke-virtual {v1}, LOj/e;->z0()LOj/e;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemErrorHandler:LNj/D;

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    new-instance v2, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-direct {v2, p0, p1, v3}, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x2

    .line 30
    invoke-static {v0, v1, v3, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemStateJob:LNj/r0;

    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public final updateDownloadMusicMode(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "args"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isLibraryDownloadedMusicMode()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string v0, "intent_key_ignore_downloadd_mode"

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    :cond_0
    iput-boolean v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode:Z

    .line 23
    .line 24
    return-void
.end method
