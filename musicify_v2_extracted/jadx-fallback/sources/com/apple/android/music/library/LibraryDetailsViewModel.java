package com.apple.android.music.library;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000È\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ë\u00022\u00020\u0001:\u0004ì\u0002í\u0002B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00122\b\b\u0001\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010$\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0010¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0012¢\u0006\u0004\b-\u0010\u001bJ\r\u0010.\u001a\u00020\u0012¢\u0006\u0004\b.\u0010\u001bJ\u0015\u00100\u001a\u00020\u00122\u0006\u0010/\u001a\u00020&¢\u0006\u0004\b0\u0010)J\r\u00101\u001a\u00020\u0012¢\u0006\u0004\b1\u0010\u001bJ\r\u00102\u001a\u00020\u0012¢\u0006\u0004\b2\u0010\u001bJ\u0015\u00105\u001a\u00020\u00122\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0012H\u0016¢\u0006\u0004\b7\u0010\u001bJ-\u0010;\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u001d2\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010:09\"\u0004\u0018\u00010:¢\u0006\u0004\b;\u0010<J\u0015\u0010;\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u001d¢\u0006\u0004\b;\u0010=J\u001f\u0010?\u001a\u00020\u00122\u0006\u0010>\u001a\u00020&2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b?\u0010@J\u0015\u0010B\u001a\u00020&2\u0006\u0010A\u001a\u00020\u001d¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0012¢\u0006\u0004\bD\u0010\u001bJ\r\u0010E\u001a\u00020&¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020\u001d2\u0006\u0010G\u001a\u00020!¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0012H\u0016¢\u0006\u0004\bJ\u0010\u001bJ\u000f\u0010L\u001a\u0004\u0018\u00010K¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020\u0012¢\u0006\u0004\bN\u0010\u001bJ\r\u0010O\u001a\u00020\u0012¢\u0006\u0004\bO\u0010\u001bJ\r\u0010P\u001a\u00020\u0012¢\u0006\u0004\bP\u0010\u001bJ\r\u0010Q\u001a\u00020&¢\u0006\u0004\bQ\u0010FJ\u0015\u0010T\u001a\u00020\u00122\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UJ\u000f\u0010W\u001a\u0004\u0018\u00010V¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u0012H\u0002¢\u0006\u0004\bY\u0010\u001bJ\u0011\u0010Z\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\\\u0010\u001bJ\u0017\u0010_\u001a\u00020\u001d2\u0006\u0010^\u001a\u00020]H\u0002¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020&H\u0002¢\u0006\u0004\ba\u0010FJ\u000f\u0010b\u001a\u00020\u0012H\u0002¢\u0006\u0004\bb\u0010\u001bJ\u0010\u0010_\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b_\u0010cJ(\u0010h\u001a\u00020\u00122\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00020e\u0018\u00010d2\u0006\u0010g\u001a\u00020\u001dH\u0082@¢\u0006\u0004\bh\u0010iJ\"\u0010l\u001a\u00020\u00122\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010g\u001a\u00020\u001dH\u0082@¢\u0006\u0004\bl\u0010mJ!\u0010n\u001a\u00020\u001d2\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010g\u001a\u00020\u001dH\u0002¢\u0006\u0004\bn\u0010oJ!\u0010l\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010g\u001a\u00020\u001dH\u0002¢\u0006\u0004\bl\u0010qJ\u0017\u0010s\u001a\u00020&2\u0006\u0010r\u001a\u00020\u001dH\u0002¢\u0006\u0004\bs\u0010CJ\u0017\u0010u\u001a\u00020\u00122\u0006\u0010t\u001a\u00020&H\u0002¢\u0006\u0004\bu\u0010)J\u000f\u0010v\u001a\u00020\u0012H\u0002¢\u0006\u0004\bv\u0010\u001bJ\u000f\u0010w\u001a\u00020\u0012H\u0002¢\u0006\u0004\bw\u0010\u001bJ'\u0010z\u001a\u00020\u00122\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00020e\u0018\u00010d2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\bz\u0010{J\u0011\u0010|\u001a\u0004\u0018\u00010xH\u0002¢\u0006\u0004\b|\u0010}J!\u0010~\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\b~\u0010\u007fJ$\u0010~\u001a\u00020\u00122\b\u0010k\u001a\u0004\u0018\u00010j2\b\u0010y\u001a\u0004\u0018\u00010xH\u0002¢\u0006\u0005\b~\u0010\u0080\u0001J\u001a\u0010\u0082\u0001\u001a\u00020\u00122\u0007\u0010\u0081\u0001\u001a\u00020\u001dH\u0002¢\u0006\u0005\b\u0082\u0001\u0010 JI\u0010\u0086\u0001\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010r\u001a\u00020\u001d2\u000b\b\u0002\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\t\b\u0002\u0010\u0084\u0001\u001a\u00020!2\u000b\b\u0002\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001JI\u0010\u0086\u0001\u001a\u00020\u00122\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010r\u001a\u00020\u001d2\u000b\b\u0002\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\t\b\u0002\u0010\u0084\u0001\u001a\u00020!2\u000b\b\u0002\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0088\u0001J(\u0010\u0086\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\b\u0010p\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u008b\u0001J(\u0010\u0086\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\b\u0010k\u001a\u0004\u0018\u00010jH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u008c\u0001J\u001c\u0010\u008d\u0001\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001JC\u0010\u008f\u0001\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010e2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010r\u001a\u00020\u001dH\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001JF\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0089\u00012\b\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010r\u001a\u00020\u001d2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001JF\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0089\u00012\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010r\u001a\u00020\u001d2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0093\u0001JQ\u0010\u0095\u0001\u001a\u00020\u00122\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010r\u001a\u00020\u001d2\u0016\u0010p\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010e09\"\u0004\u0018\u00010eH\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J_\u0010\u0095\u0001\u001a\u00020\u00122\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010r\u001a\u00020\u001d2$\u0010p\u001a\u0013\u0012\u000f\b\u0001\u0012\u000b\u0012\u0004\u0012\u00020V\u0018\u00010\u0097\u000109\"\u000b\u0012\u0004\u0012\u00020V\u0018\u00010\u0097\u0001H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0098\u0001J\u001e\u0010\u0099\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001e\u0010\u009b\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009a\u0001J.\u0010\u009e\u0001\u001a\u00020\u00122\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010e2\u0006\u0010y\u001a\u00020x2\u0007\u0010\u009d\u0001\u001a\u00020&H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u0011\u0010 \u0001\u001a\u00020&H\u0002¢\u0006\u0005\b \u0001\u0010FJ\u0012\u0010¡\u0001\u001a\u00020\u0012H\u0082@¢\u0006\u0005\b¡\u0001\u0010cJ\u0011\u0010¢\u0001\u001a\u00020&H\u0002¢\u0006\u0005\b¢\u0001\u0010FJ\u0012\u0010£\u0001\u001a\u00020\u0012H\u0082@¢\u0006\u0005\b£\u0001\u0010cJ\u0011\u0010¤\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b¤\u0001\u0010\u001bJ\u001a\u0010¦\u0001\u001a\u00020\u00122\u0007\u0010¥\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b¦\u0001\u0010\u0014J\u0011\u0010§\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b§\u0001\u0010\u001bJ\u0011\u0010¨\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b¨\u0001\u0010\u001bJ-\u0010©\u0001\u001a\u000b\u0012\u0004\u0012\u00020V\u0018\u00010\u0097\u00012\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010g\u001a\u00020\u001dH\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u0013\u0010¬\u0001\u001a\u00030«\u0001H\u0002¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u001f\u0010°\u0001\u001a\u00030¯\u00012\n\u0010®\u0001\u001a\u0005\u0018\u00010«\u0001H\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0011\u0010²\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b²\u0001\u0010\u001bJ\u001e\u0010µ\u0001\u001a\u00020&2\n\u0010´\u0001\u001a\u0005\u0018\u00010³\u0001H\u0002¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0011\u0010·\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b·\u0001\u0010\u001bJ\u0013\u0010¹\u0001\u001a\u00030¸\u0001H\u0002¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u0013\u0010»\u0001\u001a\u00030¸\u0001H\u0002¢\u0006\u0006\b»\u0001\u0010º\u0001R'\u0010¼\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0005\b¼\u0001\u0010F\"\u0005\b¾\u0001\u0010)R'\u0010¿\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¿\u0001\u0010½\u0001\u001a\u0005\b¿\u0001\u0010F\"\u0005\bÀ\u0001\u0010)R)\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0085\u0001\u0010Á\u0001\u001a\u0005\bÂ\u0001\u0010[\"\u0005\bÃ\u0001\u0010\u0014R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010Ä\u0001R0\u0010Æ\u0001\u001a\u0005\u0018\u00010\u0089\u00012\n\u0010Å\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bÆ\u0001\u0010Ä\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R(\u0010É\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0005\bÍ\u0001\u0010 R)\u0010Î\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÎ\u0001\u0010Á\u0001\u001a\u0005\bÏ\u0001\u0010[\"\u0005\bÐ\u0001\u0010\u0014R)\u0010Ñ\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R\u001b\u0010×\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Á\u0001R)\u0010Ø\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bØ\u0001\u0010Ò\u0001\u001a\u0006\bÙ\u0001\u0010Ô\u0001\"\u0006\bÚ\u0001\u0010Ö\u0001R)\u0010Û\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Ò\u0001\u001a\u0006\bÜ\u0001\u0010Ô\u0001\"\u0006\bÝ\u0001\u0010Ö\u0001R/\u0010Þ\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u001e\n\u0006\bÞ\u0001\u0010Ê\u0001\u0012\u0005\bá\u0001\u0010\u001b\u001a\u0006\bß\u0001\u0010Ì\u0001\"\u0005\bà\u0001\u0010 R'\u0010â\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bâ\u0001\u0010½\u0001\u001a\u0005\bâ\u0001\u0010F\"\u0005\bã\u0001\u0010)R\u0019\u0010ä\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010½\u0001R\u001b\u0010å\u0001\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u0019\u0010ç\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010½\u0001R'\u0010è\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bè\u0001\u0010½\u0001\u001a\u0005\bè\u0001\u0010F\"\u0005\bé\u0001\u0010)R\u0019\u0010ê\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010½\u0001R\u001c\u0010ì\u0001\u001a\u0005\u0018\u00010ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u0018\u0010ï\u0001\u001a\u00030î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R(\u0010ñ\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bñ\u0001\u0010Ê\u0001\u001a\u0006\bò\u0001\u0010Ì\u0001\"\u0005\bó\u0001\u0010 R(\u0010ô\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bô\u0001\u0010Ê\u0001\u001a\u0006\bõ\u0001\u0010Ì\u0001\"\u0005\bö\u0001\u0010 R(\u0010÷\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b÷\u0001\u0010Ê\u0001\u001a\u0006\bø\u0001\u0010Ì\u0001\"\u0005\bù\u0001\u0010 R'\u0010ú\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bú\u0001\u0010½\u0001\u001a\u0005\bú\u0001\u0010F\"\u0005\bû\u0001\u0010)R)\u0010ü\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bü\u0001\u0010Á\u0001\u001a\u0005\bý\u0001\u0010[\"\u0005\bþ\u0001\u0010\u0014R(\u0010ÿ\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÿ\u0001\u0010Ê\u0001\u001a\u0006\b\u0080\u0002\u0010Ì\u0001\"\u0005\b\u0081\u0002\u0010 R\u001b\u0010\u0082\u0002\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R!\u0010\u0084\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u0084\u0002\u0010\u0085\u0002\u001a\u0005\b\u0086\u0002\u0010\u000fR!\u0010\u0087\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u0087\u0002\u0010\u0085\u0002\u001a\u0005\b\u0087\u0002\u0010\u000fR!\u0010\u0088\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u0088\u0002\u0010\u0085\u0002\u001a\u0005\b\u0089\u0002\u0010\u000fR!\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u008a\u0002\u0010\u0085\u0002\u001a\u0005\b\u008b\u0002\u0010\u000fR.\u0010\u008c\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008c\u0002\u0010\u0085\u0002\u001a\u0005\b\u008d\u0002\u0010\u000f\"\u0006\b\u008e\u0002\u0010\u008f\u0002R.\u0010\u0090\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0090\u0002\u0010\u0085\u0002\u001a\u0005\b\u0091\u0002\u0010\u000f\"\u0006\b\u0092\u0002\u0010\u008f\u0002R\u001f\u0010\u0093\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010\u0085\u0002R.\u0010\u0094\u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0094\u0002\u0010\u0085\u0002\u001a\u0005\b\u0095\u0002\u0010\u000f\"\u0006\b\u0096\u0002\u0010\u008f\u0002R.\u0010\u0097\u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0097\u0002\u0010\u0085\u0002\u001a\u0005\b\u0098\u0002\u0010\u000f\"\u0006\b\u0099\u0002\u0010\u008f\u0002R.\u0010\u009a\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009a\u0002\u0010\u0085\u0002\u001a\u0005\b\u009a\u0002\u0010\u000f\"\u0006\b\u009b\u0002\u0010\u008f\u0002R!\u0010\u009c\u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0006¢\u0006\u000f\n\u0006\b\u009c\u0002\u0010\u0085\u0002\u001a\u0005\b\u009d\u0002\u0010\u000fR!\u0010\u009e\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u009e\u0002\u0010\u0085\u0002\u001a\u0005\b\u009f\u0002\u0010\u000fR!\u0010 \u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0006¢\u0006\u000f\n\u0006\b \u0002\u0010\u0085\u0002\u001a\u0005\b¡\u0002\u0010\u000fR!\u0010¢\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b¢\u0002\u0010\u0085\u0002\u001a\u0005\b£\u0002\u0010\u000fR!\u0010¤\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b¤\u0002\u0010\u0085\u0002\u001a\u0005\b¥\u0002\u0010\u000fR!\u0010¦\u0002\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000b8\u0006¢\u0006\u000f\n\u0006\b¦\u0002\u0010\u0085\u0002\u001a\u0005\b§\u0002\u0010\u000fR,\u0010¨\u0002\u001a\u0013\u0012\u000f\u0012\r\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u0001\u0018\u00010\f0\u000b8\u0006¢\u0006\u000f\n\u0006\b¨\u0002\u0010\u0085\u0002\u001a\u0005\b©\u0002\u0010\u000fR\u001c\u0010«\u0002\u001a\u0005\u0018\u00010ª\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0002\u0010¬\u0002R\u0019\u0010µ\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010½\u0001R*\u0010\u00ad\u0002\u001a\u00020\u001d2\u0007\u0010Å\u0001\u001a\u00020\u001d8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010Ê\u0001\u001a\u0006\b®\u0002\u0010Ì\u0001R0\u0010°\u0002\u001a\u0005\u0018\u00010¯\u00022\n\u0010Å\u0001\u001a\u0005\u0018\u00010¯\u00028\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b°\u0002\u0010±\u0002\u001a\u0006\b²\u0002\u0010³\u0002R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010Á\u0001R\u001b\u0010´\u0002\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0002\u0010µ\u0002R'\u0010¶\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0002\u0010\u0085\u0002R\u001c\u0010¸\u0002\u001a\u0005\u0018\u00010·\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0002\u0010¹\u0002R\u001c\u0010º\u0002\u001a\u0005\u0018\u00010·\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0002\u0010¹\u0002R/\u0010½\u0002\u001a\u001a\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020!\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010¼\u00020»\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0002\u0010¾\u0002R\u001c\u0010¿\u0002\u001a\u0005\u0018\u00010·\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0002\u0010¹\u0002R\u001c\u0010À\u0002\u001a\u0005\u0018\u00010·\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0002\u0010¹\u0002R'\u0010Á\u0002\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÁ\u0002\u0010½\u0001\u001a\u0005\bÂ\u0002\u0010F\"\u0005\bÃ\u0002\u0010)R\u0018\u0010Å\u0002\u001a\u00030Ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0002\u0010Æ\u0002R\u0018\u0010Ç\u0002\u001a\u00030Ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0002\u0010Æ\u0002R'\u0010È\u0002\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÈ\u0002\u0010½\u0001\u001a\u0005\bÈ\u0002\u0010F\"\u0005\bÉ\u0002\u0010)R\u001b\u0010Ê\u0002\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010æ\u0001R$\u0010Ì\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100Ë\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0002\u0010Í\u0002R\u0015\u0010Ï\u0002\u001a\u00030«\u00018F¢\u0006\b\u001a\u0006\bÎ\u0002\u0010\u00ad\u0001R\u0013\u0010Ð\u0002\u001a\u00020&8F¢\u0006\u0007\u001a\u0005\bÐ\u0002\u0010FR\u0014\u0010S\u001a\u00030Ñ\u00028F¢\u0006\b\u001a\u0006\bÒ\u0002\u0010Ó\u0002R\u0015\u0010×\u0002\u001a\u00030Ô\u00028F¢\u0006\b\u001a\u0006\bÕ\u0002\u0010Ö\u0002R\u0013\u0010Ù\u0002\u001a\u00020\u00108F¢\u0006\u0007\u001a\u0005\bØ\u0002\u0010[R\u0013\u0010Û\u0002\u001a\u00020\u00108F¢\u0006\u0007\u001a\u0005\bÚ\u0002\u0010[R\u001e\u0010ß\u0002\u001a\t\u0012\u0005\u0012\u00030Ü\u00020d8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÝ\u0002\u0010Þ\u0002R\u001e\u0010ã\u0002\u001a\t\u0012\u0004\u0012\u0002030à\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bá\u0002\u0010â\u0002R\u0016\u0010ä\u0002\u001a\u00020&8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bä\u0002\u0010FR\u001a\u0010è\u0002\u001a\u0005\u0018\u00010å\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bæ\u0002\u0010ç\u0002R\u0016\u0010ê\u0002\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bé\u0002\u0010[¨\u0006î\u0002"}, d2 = {"Lcom/apple/android/music/library/LibraryDetailsViewModel;", "Lcom/apple/android/music/library/LibrarySortOptionsViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/search/Search2PageResultsViewModel$d;", "getSearchResultsPageLiveData", "()Landroidx/lifecycle/MutableLiveData;", "", "searchWordFilter", "", "setSearchWordFilter", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "args", "updateDownloadMusicMode", "(Landroid/os/Bundle;)V", "init", "loadData", "()V", "onNetworkChange", "", "error", "showError", "(I)V", "", "newCurrentPlayingPersistentIdId", "newCurrentPlayingId", "updateCurrentPlayingItem", "(JLjava/lang/String;)V", "", "isPlaying", "updateCurrentPlayingItemState", "(Z)V", "pos", "updateAdapterAtPos", "(IZ)V", "reinitializeLibrary", "onStart", "connectivity", "setConnectivity", "setRefreshLayoutState", "onDownloadedLibraryStateChanged", "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;", "event", "onUpdateLibraryEvent", "(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V", "onCleared", "id", "", "", "getString", "(I[Ljava/lang/Object;)Ljava/lang/String;", "(I)Ljava/lang/String;", "isVisibleToUser", "setUserVisibleHint", "(ZLandroid/os/Bundle;)V", "position", "isSubHeaderPosition", "(I)Z", "resetSearch", "isShowSearchViewInList", "()Z", "persistentID", "getIndex", "(J)I", "reloadFromCloudServiceEvent", "Lcom/apple/android/music/model/CollectionItemView;", "getSeeMoreCollectionItemView", "()Lcom/apple/android/music/model/CollectionItemView;", "invalidateOptionsMenu", "favoriteArtist", "unfavoriteArtist", "isFavoritedArtist", "Landroid/app/Activity;", "context", "startStation", "(Landroid/app/Activity;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getDetailPageArtist", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "registerLibrarySectionSearchResultsListener", "getSearchWordFilter", "()Ljava/lang/String;", "createSearchSession", "Lcom/apple/android/music/library/model/LibrarySections;", "detailTypeSection", "setupDetailPage", "(Lcom/apple/android/music/library/model/LibrarySections;)I", "shouldLoadData", "setupDetailPageWithSearchFilter", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzh/m;", "Lcom/apple/android/medialibrary/results/l;", "queryResult", "contentType", "subscribeAndHandleQueryResult", "(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "mediaApiSearchResultsResponse", "onQueryResult", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getItemCount", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)I", "svQueryResults", "(Lcom/apple/android/medialibrary/results/l;I)V", "type", "shouldTurnOffFastScroller", "fastScrollerEnabled", "enableDisableFastScroller", "setupAlbumsDetailsPageForType", "setupAlbumsDetailsPageForTypeWithSearchFilter", "Lcom/apple/android/music/library/LibraryDetailsViewModel$a;", "attributesBuilder", "subscribeAndHandleAlbumSubsectionQueryResult", "(Lzh/m;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V", "getSubSectionAttributes", "()Lcom/apple/android/music/library/LibraryDetailsViewModel$a;", "onAlbumSubSectionQueryResult", "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V", "count", "setupIndexListView", "artistId", "artistPid", "pageTitle", "updateStructureController", "(Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;)V", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILjava/lang/String;JLjava/lang/String;)V", "Lf9/b;", "dataSource", "(Lf9/b;Lcom/apple/android/medialibrary/results/l;)V", "(Lf9/b;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V", "setupResults", "(Lcom/apple/android/medialibrary/results/l;)V", "createDataSourceForLinearContent", "(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;JLjava/lang/String;I)V", "createDataSource", "(Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;)Lf9/b;", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILjava/lang/String;JLjava/lang/String;)Lf9/b;", "artistName", "createDataSourceWithMultipleSubsections", "(Ljava/lang/String;JLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V", "", "(Ljava/lang/String;JLjava/lang/String;I[Ljava/util/List;)V", "invalidateStructureController", "(Lf9/b;)V", "updateDataSourceCurrentPlayingItem", "artistAlbumQueryResults", "emptyResults", "showCombinedResultForArtist", "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;Z)V", "isUpdateCurrentPlayingItemInProgress", "awaitUpdateCurrentPlayingItemFinish", "isUpdateCurrentPlayingItemStateInProgress", "awaitUpdateCurrentPlayingItemStateFinish", "customizeErrorForPlaylist", "text", "showProgressLoader", "showContent", "hideProgressLoader", "getLibrarySection", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)Ljava/util/List;", "LN6/g;", "getSearchMediaParams", "()LN6/g;", "libraryQueryParams", "LN6/g$a;", "getSearchDownloadState", "(LN6/g;)LN6/g$a;", "isLibraryArtistFetchable", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "artistResponseResult", "isArtistFetchable", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z", "queryArtistForFavoriteStatusById", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "queryCmdForArtistFavoriteStatusDetailPage", "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "queryCmdForArtistFetchableDetailPage", "isHasMixedContentTypes", "Z", "setHasMixedContentTypes", "isHasConnectivity", "setHasConnectivity", "Ljava/lang/String;", "getPageTitle", "setPageTitle", "Lf9/b;", "value", "previousDataSource", "getPreviousDataSource", "()Lf9/b;", "pageContentType", "I", "getPageContentType", "()I", "setPageContentType", "librarySearchAdamId", "getLibrarySearchAdamId", "setLibrarySearchAdamId", "pidToDetail", "J", "getPidToDetail", "()J", "setPidToDetail", "(J)V", "seeMoreTitle", "parentPidForNewPlaylists", "getParentPidForNewPlaylists", "setParentPidForNewPlaylists", "playbackFilterId", "getPlaybackFilterId", "setPlaybackFilterId", "playbackFilterContentType", "getPlaybackFilterContentType", "setPlaybackFilterContentType", "getPlaybackFilterContentType$annotations", "isDisableNonOfflineContent", "setDisableNonOfflineContent", "isLoadInProgress", "mostRecentlyEditedPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "turnOffFastScroller", "isFastScrollerEnabled", "setFastScrollerEnabled", "isReinitializeLibraryPending", "Lcom/apple/android/music/library/model/LibraryQueryHelper;", "queryHelper", "Lcom/apple/android/music/library/model/LibraryQueryHelper;", "LAh/a;", "compositeDisposable", "LAh/a;", "svQueryResultVersionNumber", "getSvQueryResultVersionNumber", "setSvQueryResultVersionNumber", "downloadsSvQueryResultVersionNumber", "getDownloadsSvQueryResultVersionNumber", "setDownloadsSvQueryResultVersionNumber", "adapterPosition", "getAdapterPosition", "setAdapterPosition", "isAddItemToPlaylistMode", "setAddItemToPlaylistMode", "artworkUrl", "getArtworkUrl", "setArtworkUrl", "artworkBgColor", "getArtworkBgColor", "setArtworkBgColor", "detailPageArtist", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "fastScrollerVisibleLiveData", "Landroidx/lifecycle/MutableLiveData;", "getFastScrollerVisibleLiveData", "isRefreshingLiveData", "refreshLayoutEnabledLiveData", "getRefreshLayoutEnabledLiveData", "errorPageButtonVisible", "getErrorPageButtonVisible", "disableArtistDetailPageHeaderLiveData", "getDisableArtistDetailPageHeaderLiveData", "setDisableArtistDetailPageHeaderLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "playlistsLoaderVisibleLiveData", "getPlaylistsLoaderVisibleLiveData", "setPlaylistsLoaderVisibleLiveData", "errorDescriptionVisible", "errorTitleLiveData", "getErrorTitleLiveData", "setErrorTitleLiveData", "errorDescriptionLiveData", "getErrorDescriptionLiveData", "setErrorDescriptionLiveData", "isErrorLayoutVisibleLiveData", "setErrorLayoutVisibleLiveData", "playlistLoaderTextLiveData", "getPlaylistLoaderTextLiveData", "playlistLoaderLiveData", "getPlaylistLoaderLiveData", "playlistErrorButtonLabelLiveData", "getPlaylistErrorButtonLabelLiveData", "dismissFragmentLiveData", "getDismissFragmentLiveData", "artistWithNoContentLiveData", "getArtistWithNoContentLiveData", "invalidateOptionMenuLiveData", "getInvalidateOptionMenuLiveData", "libraryResponse", "getLibraryResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "searchSession", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "playlistTrackCount", "getPlaylistTrackCount", "LF9/a;", "filterByEntity", "LF9/a;", "getFilterByEntity", "()LF9/a;", "songsSearchQueryResultsIndices", "Lcom/apple/android/medialibrary/results/l;", "pageResultsLiveData", "LNj/r0;", "updateCurrentPlayingItemJob", "LNj/r0;", "updateCurrentPlayingItemStateJob", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlin/Pair;", "reportedPlayingTrack", "Ljava/util/concurrent/atomic/AtomicReference;", "librarySectionSearchResultsJob", "isArtistFetchableJob", "forceReloadData", "getForceReloadData", "setForceReloadData", "LNj/D;", "loadDataErrorHandler", "LNj/D;", "updateCurrentPlayingItemErrorHandler", "isDownloadedMusicMode", "setDownloadedMusicMode", "seeMoreCollectionItemView", "", "artistFetchableParams", "Ljava/util/Map;", "getParams", "params", "isAddMusicToPlaylistMode", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/content/res/Resources;", "getResources", "()Landroid/content/res/Resources;", "resources", "getSearchViewQueryHint", "searchViewQueryHint", "getSearchViewContentDescription", "searchViewContentDescription", "Lcom/apple/android/medialibrary/results/SVMediaError;", "getReinitializeInstanceSingle", "()Lzh/m;", "reinitializeInstanceSingle", "LSh/a;", "getUpdateLibraryObserver", "()LSh/a;", "updateLibraryObserver", "isLibraryDownloadedMusicMode", "Lcom/apple/android/music/library/model/LibraryState;", "getCurrentLibraryState", "()Lcom/apple/android/music/library/model/LibraryState;", "currentLibraryState", "getFilterOnSearchWithNoResultsErrorDescription", "filterOnSearchWithNoResultsErrorDescription", "Companion", "a", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryDetailsViewModel extends com.apple.android.music.library.LibrarySortOptionsViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.library.LibraryDetailsViewModel.b Companion = null;
    private static final java.lang.String TAG = "LibraryDetailsViewModel";
    private static final java.lang.String VARIOUS_ARTIST = "Various Artists";
    private int adapterPosition;
    private final java.util.Map<java.lang.String, java.lang.String> artistFetchableParams;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> artistWithNoContentLiveData;
    private int artworkBgColor;
    private java.lang.String artworkUrl;
    private final Ah.a compositeDisposable;
    private p120f9.b dataSource;
    private com.apple.android.music.mediaapi.models.MediaEntity detailPageArtist;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> disableArtistDetailPageHeaderLiveData;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> dismissFragmentLiveData;
    private int downloadsSvQueryResultVersionNumber;
    private androidx.lifecycle.MutableLiveData<java.lang.String> errorDescriptionLiveData;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> errorDescriptionVisible;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> errorPageButtonVisible;
    private androidx.lifecycle.MutableLiveData<java.lang.String> errorTitleLiveData;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> fastScrollerVisibleLiveData;
    private F9.a filterByEntity;
    private boolean forceReloadData;
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> invalidateOptionMenuLiveData;
    private boolean isAddItemToPlaylistMode;
    private boolean isArtistFetchable;
    private Nj.InterfaceC1721r0 isArtistFetchableJob;
    private boolean isDisableNonOfflineContent;
    private boolean isDownloadedMusicMode;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> isErrorLayoutVisibleLiveData;
    private boolean isFastScrollerEnabled;
    private boolean isHasConnectivity;
    private boolean isHasMixedContentTypes;
    private boolean isLoadInProgress;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> isRefreshingLiveData;
    private boolean isReinitializeLibraryPending;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<p120f9.b>> libraryResponse;
    private java.lang.String librarySearchAdamId;
    private Nj.InterfaceC1721r0 librarySectionSearchResultsJob;
    private final Nj.D loadDataErrorHandler;
    private com.apple.android.music.model.CollectionItemView mostRecentlyEditedPlaylist;
    private int pageContentType;
    private androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel.d>> pageResultsLiveData;
    private java.lang.String pageTitle;
    private long parentPidForNewPlaylists;
    private long pidToDetail;
    private int playbackFilterContentType;
    private long playbackFilterId;
    private final androidx.lifecycle.MutableLiveData<java.lang.String> playlistErrorButtonLabelLiveData;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> playlistLoaderLiveData;
    private final androidx.lifecycle.MutableLiveData<java.lang.String> playlistLoaderTextLiveData;
    private int playlistTrackCount;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> playlistsLoaderVisibleLiveData;
    private p120f9.b previousDataSource;
    private com.apple.android.music.library.model.LibraryQueryHelper queryHelper;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> refreshLayoutEnabledLiveData;
    private final java.util.concurrent.atomic.AtomicReference<kotlin.Pair<java.lang.Long, java.lang.String>> reportedPlayingTrack;
    private com.apple.android.music.mediaapi.repository.MediaApiSearchSession searchSession;
    private java.lang.String searchWordFilter;
    private com.apple.android.music.model.CollectionItemView seeMoreCollectionItemView;
    private java.lang.String seeMoreTitle;
    private com.apple.android.medialibrary.results.l songsSearchQueryResultsIndices;
    private int svQueryResultVersionNumber;
    private boolean turnOffFastScroller;
    private final Nj.D updateCurrentPlayingItemErrorHandler;
    private Nj.InterfaceC1721r0 updateCurrentPlayingItemJob;
    private Nj.InterfaceC1721r0 updateCurrentPlayingItemStateJob;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f43667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f43668b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43669a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f43670b = null;

        static {
                com.apple.android.music.library.model.LibrarySections[] r0 = com.apple.android.music.library.model.LibrarySections.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.ALBUMS     // Catch: java.lang.NoSuchFieldError -> L22
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r4 = 3
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.ARTISTS     // Catch: java.lang.NoSuchFieldError -> L2b
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r4 = 4
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.SONGS     // Catch: java.lang.NoSuchFieldError -> L34
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r4 = 5
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS     // Catch: java.lang.NoSuchFieldError -> L3d
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r4 = 6
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.GENRES     // Catch: java.lang.NoSuchFieldError -> L46
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r4 = 7
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.COMPILATIONS     // Catch: java.lang.NoSuchFieldError -> L50
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r4 = 8
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.COMPOSERS     // Catch: java.lang.NoSuchFieldError -> L5a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r4 = 9
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                com.apple.android.music.library.LibraryDetailsViewModel.c.f43669a = r0
                com.apple.android.medialibrary.results.h$a[] r0 = com.apple.android.medialibrary.results.h.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.medialibrary.results.h$a r3 = com.apple.android.medialibrary.results.h.a.InitialLoadContainersFailed     // Catch: java.lang.NoSuchFieldError -> L6b
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6b
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L6b
            L6b:
                com.apple.android.medialibrary.results.h$a r1 = com.apple.android.medialibrary.results.h.a.InitialLoadItemsFailed     // Catch: java.lang.NoSuchFieldError -> L73
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L73
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L73
            L73:
                com.apple.android.music.library.LibraryDetailsViewModel.c.f43670b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends com.apple.android.music.model.CommonHeaderCollectionItem {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43671a;

        public d(com.apple.android.music.library.LibraryDetailsViewModel r1, java.lang.String r2) {
                r0 = this;
                r0.f43671a = r1
                r0.<init>(r2)
                return
        }

        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
        public final int getContentType() {
                r0 = this;
                r0 = 39
                return r0
        }

        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getId() {
                r0 = this;
                com.apple.android.music.library.LibraryDetailsViewModel r0 = r0.f43671a
                java.lang.String r0 = r0.getLibrarySearchAdamId()
                kotlin.jvm.internal.l.d(r0)
                return r0
        }

        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem
        public final long getPersistentId() {
                r2 = this;
                com.apple.android.music.library.LibraryDetailsViewModel r2 = r2.f43671a
                long r0 = r2.getPidToDetail()
                return r0
        }

        @Override // com.apple.android.music.model.CommonHeaderCollectionItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getSubTitle() {
                r0 = this;
                com.apple.android.music.library.LibraryDetailsViewModel r0 = r0.f43671a
                java.lang.String r0 = r0.getPageTitle()
                kotlin.jvm.internal.l.d(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel$isLibraryArtistFetchable$1", f = "LibraryDetailsViewModel.kt", l = {1738}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43673b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43674a;

            public a(com.apple.android.music.library.LibraryDetailsViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f43674a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
                    if (r2 == 0) goto L2a
                    boolean r3 = r2.isCommandCompleted()
                    r0 = 1
                    if (r3 != r0) goto L2a
                    com.apple.android.music.library.LibraryDetailsViewModel r1 = r1.f43674a
                    boolean r2 = com.apple.android.music.library.LibraryDetailsViewModel.access$isArtistFetchable(r1, r2)
                    com.apple.android.music.library.LibraryDetailsViewModel.access$setArtistFetchable$p(r1, r2)
                    com.apple.android.music.library.LibraryDetailsViewModel.access$getTAG$cp()
                    com.apple.android.music.library.LibraryDetailsViewModel.access$isArtistFetchable$p(r1)
                    androidx.lifecycle.MutableLiveData r2 = r1.getDisableArtistDetailPageHeaderLiveData()
                    boolean r1 = com.apple.android.music.library.LibraryDetailsViewModel.access$isArtistFetchable$p(r1)
                    r1 = r1 ^ r0
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    r2.postValue(r1)
                L2a:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public e(com.apple.android.music.library.LibraryDetailsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library.LibraryDetailsViewModel.e> r2) {
                r0 = this;
                r0.f43673b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.library.LibraryDetailsViewModel$e r1 = new com.apple.android.music.library.LibraryDetailsViewModel$e
                com.apple.android.music.library.LibraryDetailsViewModel r0 = r0.f43673b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library.LibraryDetailsViewModel$e r0 = (com.apple.android.music.library.LibraryDetailsViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f43672a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L3a
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.library.LibraryDetailsViewModel r5 = r4.f43673b
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = com.apple.android.music.library.LibraryDetailsViewModel.access$queryCmdForArtistFetchableDetailPage(r5)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r3 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r3 = r3.getInstance()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r1.build()
                Qj.g r1 = r3.queryEntityWithFlow(r1)
                com.apple.android.music.library.LibraryDetailsViewModel$e$a r3 = new com.apple.android.music.library.LibraryDetailsViewModel$e$a
                r3.<init>(r5)
                r4.f43672a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L3a
                return r0
            L3a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel$loadData$1", f = "LibraryDetailsViewModel.kt", l = {316, 317}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.medialibrary.library.MediaLibrary f43675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f43676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43677c;

        public f(com.apple.android.music.library.LibraryDetailsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library.LibraryDetailsViewModel.f> r2) {
                r0 = this;
                r0.f43677c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.library.LibraryDetailsViewModel$f r1 = new com.apple.android.music.library.LibraryDetailsViewModel$f
                com.apple.android.music.library.LibraryDetailsViewModel r0 = r0.f43677c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library.LibraryDetailsViewModel$f r0 = (com.apple.android.music.library.LibraryDetailsViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f43676b
                com.apple.android.music.library.LibraryDetailsViewModel r2 = r8.f43677c
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L24
                if (r1 == r5) goto L1d
                if (r1 != r4) goto L15
                com.apple.android.medialibrary.library.MediaLibrary r8 = r8.f43675a
                p020ai.r.b(r9)
                goto L7a
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1d:
                com.apple.android.medialibrary.library.MediaLibrary r1 = r8.f43675a
                p020ai.r.b(r9)
                r9 = r1
                goto L58
            L24:
                p020ai.r.b(r9)
                com.apple.android.medialibrary.library.MediaLibrary r9 = com.apple.android.medialibrary.library.a.d0()
                if (r9 == 0) goto Lac
                r1 = r9
                com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r1.f37779h
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r6 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ITEMS_INITIALIZED
                if (r1 != r6) goto L41
                com.apple.android.music.library.model.LibrarySections r1 = r2.detailTypeSection
                com.apple.android.music.library.model.LibrarySections r6 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
                if (r1 != r6) goto L41
                r2.showError(r5)
                goto Laf
            L41:
                boolean r1 = com.apple.android.music.library.LibraryDetailsViewModel.access$shouldLoadData(r2)
                if (r1 == 0) goto Laf
                com.apple.android.music.library.LibraryDetailsViewModel.access$hideProgressLoader(r2)
                com.apple.android.music.library.LibraryDetailsViewModel.access$setLoadInProgress$p(r2, r5)
                r8.f43675a = r9
                r8.f43676b = r5
                java.lang.Object r1 = com.apple.android.music.library.LibraryDetailsViewModel.access$setupDetailPage(r2, r8)
                if (r1 != r0) goto L58
                goto L76
            L58:
                com.apple.android.music.library.model.LibrarySections r1 = r2.detailTypeSection
                boolean r6 = r2.isAddItemToPlaylistMode()
                if (r6 != 0) goto L67
                boolean r6 = r2.isDownloadedMusicMode()
                if (r6 == 0) goto L67
                goto L68
            L67:
                r5 = 0
            L68:
                zh.m r1 = com.apple.android.music.library.model.LibraryQueryHelper.isEntityEmpty(r1, r5)
                r8.f43675a = r9
                r8.f43676b = r4
                java.lang.Object r8 = com.apple.android.music.utils.P0.a(r1, r8)
                if (r8 != r0) goto L77
            L76:
                return r0
            L77:
                r7 = r9
                r9 = r8
                r8 = r7
            L7a:
                java.lang.String r0 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r9, r0)
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto Laf
                com.apple.android.music.library.model.LibrarySections r9 = r2.detailTypeSection
                com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
                if (r9 != r0) goto La8
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r9 = r8.state()
                com.apple.android.medialibrary.results.h r8 = r8.c()
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
                if (r9 != r0) goto La8
                if (r8 == 0) goto La8
                com.apple.android.medialibrary.results.h$a r9 = com.apple.android.medialibrary.results.h.a.InitialLoadContainersFailed
                com.apple.android.medialibrary.results.h$a r8 = r8.f37822a
                if (r8 != r9) goto La8
                r8 = 4
                r2.showError(r8)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            La8:
                r2.showError(r3)
                goto Laf
            Lac:
                r2.showError(r3)
            Laf:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel", f = "LibraryDetailsViewModel.kt", l = {509}, m = "onQueryResult")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.library.LibraryDetailsViewModel f43678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f43679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43680c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f43681d;

        public g(com.apple.android.music.library.LibraryDetailsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library.LibraryDetailsViewModel.g> r2) {
                r0 = this;
                r0.f43680c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f43679b = r3
                int r3 = r2.f43681d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f43681d = r3
                r3 = 0
                r0 = 0
                com.apple.android.music.library.LibraryDetailsViewModel r1 = r2.f43680c
                java.lang.Object r2 = com.apple.android.music.library.LibraryDetailsViewModel.access$onQueryResult(r1, r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel$queryArtistForFavoriteStatusById$1", f = "LibraryDetailsViewModel.kt", l = {1765}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43682a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43683b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43684a;

            public a(com.apple.android.music.library.LibraryDetailsViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f43684a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                    com.apple.android.music.library.LibraryDetailsViewModel.access$getTAG$cp()
                    if (r1 == 0) goto L18
                    com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r1.getData()
                    if (r2 == 0) goto L18
                    java.lang.Object r2 = p042bi.n.S(r2)
                    com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
                    if (r2 == 0) goto L18
                    r2.getTitle()
                L18:
                    if (r1 == 0) goto L27
                    com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getData()
                    if (r1 == 0) goto L27
                    java.lang.Object r1 = p042bi.n.S(r1)
                    com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                    goto L28
                L27:
                    r1 = 0
                L28:
                    com.apple.android.music.library.LibraryDetailsViewModel r0 = r0.f43684a
                    com.apple.android.music.library.LibraryDetailsViewModel.access$setDetailPageArtist$p(r0, r1)
                    r0.invalidateOptionsMenu()
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public h(com.apple.android.music.library.LibraryDetailsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library.LibraryDetailsViewModel.h> r2) {
                r0 = this;
                r0.f43683b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.library.LibraryDetailsViewModel$h r1 = new com.apple.android.music.library.LibraryDetailsViewModel$h
                com.apple.android.music.library.LibraryDetailsViewModel r0 = r0.f43683b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library.LibraryDetailsViewModel$h r0 = (com.apple.android.music.library.LibraryDetailsViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f43682a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L3a
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.library.LibraryDetailsViewModel r5 = r4.f43683b
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = com.apple.android.music.library.LibraryDetailsViewModel.access$queryCmdForArtistFavoriteStatusDetailPage(r5)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r3 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r3 = r3.getInstance()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r1.build()
                Qj.g r1 = r3.queryEntityWithFlow(r1)
                com.apple.android.music.library.LibraryDetailsViewModel$h$a r3 = new com.apple.android.music.library.LibraryDetailsViewModel$h$a
                r3.<init>(r5)
                r4.f43682a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L3a
                return r0
            L3a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel$registerLibrarySectionSearchResultsListener$1", f = "LibraryDetailsViewModel.kt", l = {186}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43686b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43687a;

            public a(com.apple.android.music.library.LibraryDetailsViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f43687a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r2
                    com.apple.android.music.mediaapi.models.Error r0 = r2.getError()
                    com.apple.android.music.library.LibraryDetailsViewModel r1 = r1.f43687a
                    if (r0 == 0) goto L28
                    java.lang.String r2 = com.apple.android.music.library.LibraryDetailsViewModel.access$getTAG$cp()
                    int r1 = r1.getPageContentType()
                    java.lang.StringBuilder r3 = new java.lang.StringBuilder
                    java.lang.String r0 = "ERROR on Search library query. pageContentType: "
                    r3.<init>(r0)
                    r3.append(r1)
                    java.lang.String r1 = r3.toString()
                    int r1 = android.util.Log.d(r2, r1)
                    Nj.K.c(r1)
                    goto L36
                L28:
                    com.apple.android.music.library.LibraryDetailsViewModel.access$getTAG$cp()
                    boolean r0 = r1.isShowAlbumsListForContentType
                    if (r0 == 0) goto L39
                    com.apple.android.music.library.LibraryDetailsViewModel$a r3 = com.apple.android.music.library.LibraryDetailsViewModel.access$getSubSectionAttributes(r1)
                    com.apple.android.music.library.LibraryDetailsViewModel.access$onAlbumSubSectionQueryResult(r1, r2, r3)
                L36:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
                L39:
                    int r0 = r1.getPageContentType()
                    java.lang.Object r1 = com.apple.android.music.library.LibraryDetailsViewModel.access$onQueryResult(r1, r2, r0, r3)
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    if (r1 != r2) goto L46
                    return r1
                L46:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public i(com.apple.android.music.library.LibraryDetailsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library.LibraryDetailsViewModel.i> r2) {
                r0 = this;
                r0.f43686b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.library.LibraryDetailsViewModel$i r1 = new com.apple.android.music.library.LibraryDetailsViewModel$i
                com.apple.android.music.library.LibraryDetailsViewModel r0 = r0.f43686b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library.LibraryDetailsViewModel$i r0 = (com.apple.android.music.library.LibraryDetailsViewModel.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f43685a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L11:
                p020ai.r.b(r5)
                goto L34
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.library.LibraryDetailsViewModel r5 = r4.f43686b
                com.apple.android.music.mediaapi.repository.MediaApiSearchSession r1 = com.apple.android.music.library.LibraryDetailsViewModel.access$getSearchSession$p(r5)
                if (r1 == 0) goto L3a
                Qj.n0 r1 = r1.searchResultsResponseSharedFlow()
                if (r1 == 0) goto L3a
                com.apple.android.music.library.LibraryDetailsViewModel$i$a r3 = new com.apple.android.music.library.LibraryDetailsViewModel$i$a
                r3.<init>(r5)
                r4.f43685a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L34
                return r0
            L34:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
            L3a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j<T, R> implements Dh.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.model.LibraryQueryHelper f43689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f43690c;

        public j(com.apple.android.music.library.LibraryDetailsViewModel r1, com.apple.android.music.library.model.LibraryQueryHelper r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.f43688a = r1
                r0.f43689b = r2
                r0.f43690c = r3
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final java.lang.Object mo3apply(java.lang.Object r4) {
                r3 = this;
                com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
                java.lang.String r0 = "recentQueryResults"
                kotlin.jvm.internal.l.g(r4, r0)
                r0 = 0
                com.apple.android.music.model.CollectionItemView r4 = r4.getItemAtIndex(r0)
                com.apple.android.music.library.LibraryDetailsViewModel r0 = r3.f43688a
                com.apple.android.music.library.LibraryDetailsViewModel.access$setMostRecentlyEditedPlaylist$p(r0, r4)
                N6.i$b r4 = N6.i.b.USER_CREATED_PLAYLISTS
                N6.i$b r0 = N6.i.b.COLLABORATIVE_PLAYLISTS
                N6.i$b[] r4 = new N6.i.b[]{r4, r0}
                java.util.List r4 = p042bi.o.t(r4)
                com.apple.android.music.library.model.LibraryQueryHelper r0 = r3.f43689b
                long r1 = r3.f43690c
                zh.m r3 = r0.getLibraryPlaylists(r1, r4)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements Dh.e<com.apple.android.medialibrary.results.l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f43692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel.a f43693c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.medialibrary.results.l f43694d;

        public k(com.apple.android.music.library.LibraryDetailsViewModel r1, boolean r2, com.apple.android.music.library.LibraryDetailsViewModel.a r3, com.apple.android.medialibrary.results.l r4) {
                r0 = this;
                r0.<init>()
                r0.f43691a = r1
                r0.f43692b = r2
                r0.f43693c = r3
                r0.f43694d = r4
                return
        }

        @Override // Dh.e
        public final void accept(com.apple.android.medialibrary.results.l r9) {
                r8 = this;
                com.apple.android.medialibrary.results.l r9 = (com.apple.android.medialibrary.results.l) r9
                java.lang.String r0 = "artistVideosQueryResult"
                kotlin.jvm.internal.l.g(r9, r0)
                com.apple.android.music.library.LibraryDetailsViewModel.access$getTAG$cp()
                r9.toString()
                int r0 = r9.getItemCount()
                com.apple.android.music.library.LibraryDetailsViewModel r1 = r8.f43691a
                com.apple.android.medialibrary.results.l r2 = r8.f43694d
                com.apple.android.music.library.LibraryDetailsViewModel$a r3 = r8.f43693c
                if (r0 != 0) goto L47
                com.apple.android.music.library.LibraryDetailsViewModel.access$getTAG$cp()
                r1.getPageTitle()
                r9.release()
                boolean r8 = r8.f43692b
                if (r8 == 0) goto L30
                androidx.lifecycle.MutableLiveData r8 = r1.getArtistWithNoContentLiveData()
                java.lang.Boolean r9 = java.lang.Boolean.TRUE
                r8.postValue(r9)
                return
            L30:
                r8 = r2
                java.lang.String r2 = r1.getPageTitle()
                r0 = r3
                long r3 = r0.f43667a
                java.lang.String r5 = r0.f43668b
                int r6 = r1.sectionToDetail
                kotlin.jvm.internal.l.d(r8)
                com.apple.android.medialibrary.results.l[] r7 = new com.apple.android.medialibrary.results.l[]{r8}
                com.apple.android.music.library.LibraryDetailsViewModel.access$createDataSourceWithMultipleSubsections(r1, r2, r3, r5, r6, r7)
                return
            L47:
                r8 = r2
                r0 = r3
                com.apple.android.music.library.LibraryDetailsViewModel.access$getTAG$cp()
                r9.getItemCount()
                r1.getPageTitle()
                java.lang.String r2 = r1.getPageTitle()
                long r3 = r0.f43667a
                java.lang.String r5 = r0.f43668b
                int r6 = r1.sectionToDetail
                com.apple.android.medialibrary.results.l[] r7 = new com.apple.android.medialibrary.results.l[]{r8, r9}
                com.apple.android.music.library.LibraryDetailsViewModel.access$createDataSourceWithMultipleSubsections(r1, r2, r3, r5, r6, r7)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.library.LibraryDetailsViewModel.access$getTAG$cp()
                com.apple.android.music.library.LibraryDetailsViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.library.LibraryDetailsViewModel.access$getTAG$cp()
                com.apple.android.music.library.LibraryDetailsViewModel.access$getTAG$cp()
                java.util.Objects.toString(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel.a f43696b;

        public n(com.apple.android.music.library.LibraryDetailsViewModel r1, com.apple.android.music.library.LibraryDetailsViewModel.a r2) {
                r0 = this;
                r0.<init>()
                r0.f43695a = r1
                r0.f43696b = r2
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r2) {
                r1 = this;
                com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
                com.apple.android.music.library.LibraryDetailsViewModel r0 = r1.f43695a
                com.apple.android.music.library.LibraryDetailsViewModel$a r1 = r1.f43696b
                com.apple.android.music.library.LibraryDetailsViewModel.access$onAlbumSubSectionQueryResult(r0, r2, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel", f = "LibraryDetailsViewModel.kt", l = {497}, m = "subscribeAndHandleQueryResult")
    public static final class o extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.library.LibraryDetailsViewModel f43697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f43698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f43699c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43700d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f43701e;

        public o(com.apple.android.music.library.LibraryDetailsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library.LibraryDetailsViewModel.o> r2) {
                r0 = this;
                r0.f43700d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f43699c = r3
                int r3 = r2.f43701e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f43701e = r3
                r3 = 0
                r0 = 0
                com.apple.android.music.library.LibraryDetailsViewModel r1 = r2.f43700d
                java.lang.Object r2 = com.apple.android.music.library.LibraryDetailsViewModel.access$subscribeAndHandleQueryResult(r1, r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel$updateCurrentPlayingItem$1", f = "LibraryDetailsViewModel.kt", l = {1142}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f43704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f43705d;

        public p(com.apple.android.music.library.LibraryDetailsViewModel r1, long r2, java.lang.String r4, kotlin.coroutines.Continuation<? super com.apple.android.music.library.LibraryDetailsViewModel.p> r5) {
                r0 = this;
                r0.f43703b = r1
                r0.f43704c = r2
                r0.f43705d = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.library.LibraryDetailsViewModel$p r0 = new com.apple.android.music.library.LibraryDetailsViewModel$p
                long r2 = r6.f43704c
                java.lang.String r4 = r6.f43705d
                com.apple.android.music.library.LibraryDetailsViewModel r1 = r6.f43703b
                r5 = r8
                r0.<init>(r1, r2, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library.LibraryDetailsViewModel$p r0 = (com.apple.android.music.library.LibraryDetailsViewModel.p) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f43702a
                com.apple.android.music.library.LibraryDetailsViewModel r2 = r6.f43703b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r7)
                goto L29
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                p020ai.r.b(r7)
                boolean r7 = com.apple.android.music.library.LibraryDetailsViewModel.access$isUpdateCurrentPlayingItemStateInProgress(r2)
                if (r7 == 0) goto L29
                r6.f43702a = r3
                java.lang.Object r7 = com.apple.android.music.library.LibraryDetailsViewModel.access$awaitUpdateCurrentPlayingItemStateFinish(r2, r6)
                if (r7 != r0) goto L29
                return r0
            L29:
                long r0 = r2.getCurrentPlaybackPersistentId()
                r4 = 0
                int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r7 != 0) goto L40
                java.lang.String r7 = r2.getCurrentPlaybackId()
                if (r7 == 0) goto L63
                int r7 = r7.length()
                if (r7 != 0) goto L40
                goto L63
            L40:
                f9.b r7 = com.apple.android.music.library.LibraryDetailsViewModel.access$getDataSource$p(r2)
                if (r7 == 0) goto L58
                long r0 = r2.getCurrentPlaybackPersistentId()
                java.lang.String r4 = r2.getCurrentPlaybackId()
                int r7 = r7.p(r0, r4)
                java.lang.Integer r0 = new java.lang.Integer
                r0.<init>(r7)
                goto L59
            L58:
                r0 = 0
            L59:
                if (r0 == 0) goto L63
                int r7 = r0.intValue()
                r0 = 0
                r2.updateAdapterAtPos(r7, r0)
            L63:
                f9.b r7 = com.apple.android.music.library.LibraryDetailsViewModel.access$getDataSource$p(r2)
                if (r7 == 0) goto L6d
                long r0 = r6.f43704c
                r7.f58011H = r0
            L6d:
                f9.b r7 = com.apple.android.music.library.LibraryDetailsViewModel.access$getDataSource$p(r2)
                if (r7 == 0) goto L77
                java.lang.String r6 = r6.f43705d
                r7.f58012L = r6
            L77:
                r2.updateCurrentPlayingItemState(r3)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel$updateCurrentPlayingItemState$1", f = "LibraryDetailsViewModel.kt", l = {1173}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f43708c;

        public q(com.apple.android.music.library.LibraryDetailsViewModel r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.library.LibraryDetailsViewModel.q> r3) {
                r0 = this;
                r0.f43707b = r1
                r0.f43708c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.library.LibraryDetailsViewModel$q r2 = new com.apple.android.music.library.LibraryDetailsViewModel$q
                com.apple.android.music.library.LibraryDetailsViewModel r0 = r1.f43707b
                boolean r1 = r1.f43708c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library.LibraryDetailsViewModel$q r0 = (com.apple.android.music.library.LibraryDetailsViewModel.q) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f43706a
                com.apple.android.music.library.LibraryDetailsViewModel r2 = r5.f43707b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r6)
                goto L29
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                boolean r6 = com.apple.android.music.library.LibraryDetailsViewModel.access$isUpdateCurrentPlayingItemInProgress(r2)
                if (r6 == 0) goto L29
                r5.f43706a = r3
                java.lang.Object r6 = com.apple.android.music.library.LibraryDetailsViewModel.access$awaitUpdateCurrentPlayingItemFinish(r2, r5)
                if (r6 != r0) goto L29
                return r0
            L29:
                f9.b r6 = com.apple.android.music.library.LibraryDetailsViewModel.access$getDataSource$p(r2)
                if (r6 == 0) goto L32
                long r0 = r6.f58011H
                goto L34
            L32:
                r0 = 0
            L34:
                f9.b r6 = com.apple.android.music.library.LibraryDetailsViewModel.access$getDataSource$p(r2)
                r3 = 0
                if (r6 == 0) goto L3e
                java.lang.String r6 = r6.f58012L
                goto L3f
            L3e:
                r6 = r3
            L3f:
                f9.b r4 = com.apple.android.music.library.LibraryDetailsViewModel.access$getDataSource$p(r2)
                if (r4 == 0) goto L4e
                int r6 = r4.p(r0, r6)
                java.lang.Integer r3 = new java.lang.Integer
                r3.<init>(r6)
            L4e:
                com.apple.android.music.library.LibraryDetailsViewModel.access$getTAG$cp()
                f9.b r6 = com.apple.android.music.library.LibraryDetailsViewModel.access$getDataSource$p(r2)
                boolean r5 = r5.f43708c
                if (r6 == 0) goto L5b
                r6.f58013M = r5
            L5b:
                if (r3 == 0) goto L64
                int r6 = r3.intValue()
                r2.updateAdapterAtPos(r6, r5)
            L64:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends Sh.a<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel f43709b;

        public r(com.apple.android.music.library.LibraryDetailsViewModel r1) {
                r0 = this;
                r0.f43709b = r1
                r0.<init>()
                return
        }

        @Override // p522zh.k
        public final void b() {
                r0 = this;
                com.apple.android.music.library.LibraryDetailsViewModel.access$getTAG$cp()
                return
        }

        @Override // p522zh.k
        public final void c(java.lang.Object r2) {
                r1 = this;
                com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r2 = (com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent) r2
                java.lang.String r0 = "updateLibraryEvent"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.library.LibraryDetailsViewModel r1 = r1.f43709b
                r1.onUpdateLibraryEvent(r2)
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.library.LibraryDetailsViewModel.access$getTAG$cp()
                r1.toString()
                return
        }
    }

    static {
            com.apple.android.music.library.LibraryDetailsViewModel$b r0 = new com.apple.android.music.library.LibraryDetailsViewModel$b
            r0.<init>()
            com.apple.android.music.library.LibraryDetailsViewModel.Companion = r0
            return
    }

    public LibraryDetailsViewModel(com.apple.android.music.viewmodel.a r1, com.apple.android.music.viewmodel.a r2, com.apple.android.music.library2.LibraryViewModel r3, com.apple.android.music.viewmodel.c r4) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            Ah.a r1 = new Ah.a
            r1.<init>()
            r0.compositeDisposable = r1
            r1 = -1
            r0.downloadsSvQueryResultVersionNumber = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.fastScrollerVisibleLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.isRefreshingLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.refreshLayoutEnabledLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.errorPageButtonVisible = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.disableArtistDetailPageHeaderLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.playlistsLoaderVisibleLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.errorDescriptionVisible = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.errorTitleLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.errorDescriptionLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.isErrorLayoutVisibleLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.playlistLoaderTextLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.playlistLoaderLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.playlistErrorButtonLabelLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.dismissFragmentLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.artistWithNoContentLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.invalidateOptionMenuLiveData = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.libraryResponse = r1
            r1 = 1
            r0.isArtistFetchable = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.pageResultsLiveData = r1
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r2 = 0
            r1.<init>(r2)
            r0.reportedPlayingTrack = r1
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.library.LibraryDetailsViewModel$l r2 = new com.apple.android.music.library.LibraryDetailsViewModel$l
            r2.<init>(r1)
            r0.loadDataErrorHandler = r2
            com.apple.android.music.library.LibraryDetailsViewModel$m r2 = new com.apple.android.music.library.LibraryDetailsViewModel$m
            r2.<init>(r1)
            r0.updateCurrentPlayingItemErrorHandler = r2
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "art[artists:url]"
            java.lang.String r3 = "c"
            r1.<init>(r2, r3)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "omit[resource]"
            java.lang.String r4 = "autos"
            r2.<init>(r3, r4)
            kotlin.Pair[] r1 = new kotlin.Pair[]{r1, r2}
            java.util.LinkedHashMap r1 = p042bi.H.t(r1)
            r0.artistFetchableParams = r1
            return
    }

    public static final /* synthetic */ java.lang.Object access$awaitUpdateCurrentPlayingItemFinish(com.apple.android.music.library.LibraryDetailsViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.awaitUpdateCurrentPlayingItemFinish(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$awaitUpdateCurrentPlayingItemStateFinish(com.apple.android.music.library.LibraryDetailsViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.awaitUpdateCurrentPlayingItemStateFinish(r1)
            return r0
    }

    public static final /* synthetic */ void access$createDataSourceWithMultipleSubsections(com.apple.android.music.library.LibraryDetailsViewModel r0, java.lang.String r1, long r2, java.lang.String r4, int r5, com.apple.android.medialibrary.results.l... r6) {
            r0.createDataSourceWithMultipleSubsections(r1, r2, r4, r5, r6)
            return
    }

    public static final /* synthetic */ p120f9.b access$getDataSource$p(com.apple.android.music.library.LibraryDetailsViewModel r0) {
            f9.b r0 = r0.dataSource
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchSession access$getSearchSession$p(com.apple.android.music.library.LibraryDetailsViewModel r0) {
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = r0.searchSession
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.library.LibraryDetailsViewModel.a access$getSubSectionAttributes(com.apple.android.music.library.LibraryDetailsViewModel r0) {
            com.apple.android.music.library.LibraryDetailsViewModel$a r0 = r0.getSubSectionAttributes()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.library.LibraryDetailsViewModel.TAG
            return r0
    }

    public static final /* synthetic */ void access$hideProgressLoader(com.apple.android.music.library.LibraryDetailsViewModel r0) {
            r0.hideProgressLoader()
            return
    }

    public static final /* synthetic */ boolean access$isArtistFetchable(com.apple.android.music.library.LibraryDetailsViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiResponse r1) {
            boolean r0 = r0.isArtistFetchable(r1)
            return r0
    }

    public static final /* synthetic */ boolean access$isArtistFetchable$p(com.apple.android.music.library.LibraryDetailsViewModel r0) {
            boolean r0 = r0.isArtistFetchable
            return r0
    }

    public static final /* synthetic */ boolean access$isUpdateCurrentPlayingItemInProgress(com.apple.android.music.library.LibraryDetailsViewModel r0) {
            boolean r0 = r0.isUpdateCurrentPlayingItemInProgress()
            return r0
    }

    public static final /* synthetic */ boolean access$isUpdateCurrentPlayingItemStateInProgress(com.apple.android.music.library.LibraryDetailsViewModel r0) {
            boolean r0 = r0.isUpdateCurrentPlayingItemStateInProgress()
            return r0
    }

    public static final /* synthetic */ void access$onAlbumSubSectionQueryResult(com.apple.android.music.library.LibraryDetailsViewModel r0, com.apple.android.medialibrary.results.l r1, com.apple.android.music.library.LibraryDetailsViewModel.a r2) {
            r0.onAlbumSubSectionQueryResult(r1, r2)
            return
    }

    public static final /* synthetic */ void access$onAlbumSubSectionQueryResult(com.apple.android.music.library.LibraryDetailsViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1, com.apple.android.music.library.LibraryDetailsViewModel.a r2) {
            r0.onAlbumSubSectionQueryResult(r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.Object access$onQueryResult(com.apple.android.music.library.LibraryDetailsViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1, int r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.onQueryResult(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder access$queryCmdForArtistFavoriteStatusDetailPage(com.apple.android.music.library.LibraryDetailsViewModel r0) {
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.queryCmdForArtistFavoriteStatusDetailPage()
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder access$queryCmdForArtistFetchableDetailPage(com.apple.android.music.library.LibraryDetailsViewModel r0) {
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.queryCmdForArtistFetchableDetailPage()
            return r0
    }

    public static final /* synthetic */ void access$setArtistFetchable$p(com.apple.android.music.library.LibraryDetailsViewModel r0, boolean r1) {
            r0.isArtistFetchable = r1
            return
    }

    public static final /* synthetic */ void access$setDetailPageArtist$p(com.apple.android.music.library.LibraryDetailsViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0.detailPageArtist = r1
            return
    }

    public static final /* synthetic */ void access$setLoadInProgress$p(com.apple.android.music.library.LibraryDetailsViewModel r0, boolean r1) {
            r0.isLoadInProgress = r1
            return
    }

    public static final /* synthetic */ void access$setMostRecentlyEditedPlaylist$p(com.apple.android.music.library.LibraryDetailsViewModel r0, com.apple.android.music.model.CollectionItemView r1) {
            r0.mostRecentlyEditedPlaylist = r1
            return
    }

    public static final /* synthetic */ java.lang.Object access$setupDetailPage(com.apple.android.music.library.LibraryDetailsViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.setupDetailPage(r1)
            return r0
    }

    public static final /* synthetic */ boolean access$shouldLoadData(com.apple.android.music.library.LibraryDetailsViewModel r0) {
            boolean r0 = r0.shouldLoadData()
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$subscribeAndHandleQueryResult(com.apple.android.music.library.LibraryDetailsViewModel r0, p522zh.m r1, int r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.subscribeAndHandleQueryResult(r1, r2, r3)
            return r0
    }

    private final java.lang.Object awaitUpdateCurrentPlayingItemFinish(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            Nj.r0 r0 = r0.updateCurrentPlayingItemJob
            if (r0 == 0) goto L10
            java.lang.Object r0 = r0.L(r1)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto Ld
            return r0
        Ld:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L10:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final java.lang.Object awaitUpdateCurrentPlayingItemStateFinish(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            Nj.r0 r0 = r0.updateCurrentPlayingItemStateJob
            if (r0 == 0) goto L10
            java.lang.Object r0 = r0.L(r1)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto Ld
            return r0
        Ld:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L10:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ void b(com.apple.android.music.library.LibraryDetailsViewModel r0, com.apple.android.medialibrary.results.SVMediaError r1) {
            reinitializeLibrary$lambda$9(r0, r1)
            return
    }

    public static /* synthetic */ void c(java.lang.Boolean r0) {
            onStart$lambda$11(r0)
            return
    }

    private final p120f9.b createDataSource(com.apple.android.medialibrary.results.l r12, int r13, java.lang.String r14, long r15, java.lang.String r17) {
            r11 = this;
            r9 = 0
            r11.isHasMixedContentTypes = r9
            r1 = 26
            r10 = 1
            if (r13 == r1) goto L59
            r1 = 27
            if (r13 == r1) goto L59
            switch(r13) {
                case 1: goto L44;
                case 2: goto L2f;
                case 3: goto L44;
                case 4: goto L23;
                case 5: goto L44;
                case 6: goto L12;
                case 7: goto L12;
                case 8: goto L23;
                default: goto Lf;
            }
        Lf:
            r1 = 0
            goto L85
        L12:
            f9.d r1 = new f9.d
            android.content.Context r2 = r11.getContext()
            r5 = 1
            r4 = 0
            r3 = r12
            r7 = r13
            r6 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7)
            goto L85
        L23:
            f9.b r1 = new f9.b
            android.content.Context r2 = r11.getContext()
            java.lang.String r3 = r11.pageTitle
            r1.<init>(r2, r12, r3, r13)
            goto L85
        L2f:
            boolean r1 = r11.isAddMusicToPlaylistMode()
            r1 = r1 ^ r10
            r4 = r1
            f9.d r1 = new f9.d
            android.content.Context r2 = r11.getContext()
            r5 = 0
            r3 = r12
            r7 = r13
            r6 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7)
            goto L85
        L44:
            boolean r1 = r11.isAddMusicToPlaylistMode()
            r4 = r1 ^ 1
            f9.d r1 = new f9.d
            android.content.Context r2 = r11.getContext()
            r5 = 1
            r3 = r12
            r7 = r13
            r6 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7)
            goto L85
        L59:
            f9.f r1 = new f9.f
            android.content.Context r2 = r11.getContext()
            boolean r5 = r11.isAddMusicToPlaylistMode()
            r6 = 0
            r4 = 0
            r3 = r12
            r8 = r13
            r7 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            if (r14 == 0) goto L85
            int r2 = r14.length()
            if (r2 <= 0) goto L85
            java.lang.String r2 = "0"
            boolean r2 = r2.equals(r14)
            if (r2 != 0) goto L85
            r6 = r17
            r1.f58046e0 = r6
            r2 = r15
            r1.f58044c0 = r2
            r1.f58045d0 = r14
        L85:
            com.apple.android.music.library.model.LibraryState r2 = r11.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r2 != r3) goto L8e
            r9 = r10
        L8e:
            r2 = 4
            if (r13 != r2) goto L99
            boolean r2 = r11.isAddMusicToPlaylistMode()
            if (r2 != 0) goto L99
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
        L99:
            boolean r2 = r11.isAddMusicToPlaylistMode()
            if (r2 != 0) goto Lb7
            com.apple.android.music.library.model.LibrarySections r2 = r11.detailTypeSection
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            if (r2 == r3) goto Lb7
            if (r9 != 0) goto Lb7
            if (r1 == 0) goto Lb7
            com.apple.android.music.model.CollectionItemView r0 = r11.mostRecentlyEditedPlaylist
            com.apple.android.medialibrary.results.l r2 = r1.f58023c
            if (r2 == 0) goto Lb7
            int r2 = r2.getItemCount()
            if (r2 <= 0) goto Lb7
            r1.f58030k = r0
        Lb7:
            return r1
    }

    private final p120f9.b createDataSource(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r11, int r12, java.lang.String r13, long r14, java.lang.String r16) {
            r10 = this;
            r1 = 0
            r10.isHasMixedContentTypes = r1
            r2 = 26
            r9 = 0
            if (r12 == r2) goto L87
            r2 = 27
            if (r12 == r2) goto L87
            r2 = 1
            r4 = 0
            switch(r12) {
                case 1: goto L5e;
                case 2: goto L38;
                case 3: goto L5e;
                case 4: goto L27;
                case 5: goto L5e;
                case 6: goto L14;
                case 7: goto L14;
                case 8: goto L27;
                default: goto L11;
            }
        L11:
            r1 = r9
            goto Lb6
        L14:
            f9.d r1 = new f9.d
            android.content.Context r2 = r10.getContext()
            java.util.List r3 = r10.getLibrarySection(r11, r12)
            r5 = 1
            r7 = r12
            r6 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7)
            goto Lb6
        L27:
            f9.b r1 = new f9.b
            android.content.Context r2 = r10.getContext()
            java.util.List r3 = r10.getLibrarySection(r11, r12)
            java.lang.String r4 = r10.pageTitle
            r1.<init>(r12, r2, r4, r3)
            goto Lb6
        L38:
            java.util.List r3 = r10.getLibrarySection(r11, r12)
            boolean r5 = r10.isAddMusicToPlaylistMode()
            if (r5 != 0) goto L50
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            if (r4 == 0) goto L4d
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L4e
        L4d:
            r1 = r2
        L4e:
            r4 = r1 ^ 1
        L50:
            f9.d r1 = new f9.d
            android.content.Context r2 = r10.getContext()
            r5 = 0
            r7 = r12
            r6 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7)
            goto Lb6
        L5e:
            java.util.List r3 = r10.getLibrarySection(r11, r12)
            boolean r5 = r10.isAddMusicToPlaylistMode()
            if (r5 != 0) goto L75
            java.util.Collection r3 = (java.util.Collection) r3
            if (r3 == 0) goto L72
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L73
        L72:
            r1 = r2
        L73:
            r4 = r1 ^ 1
        L75:
            f9.d r1 = new f9.d
            android.content.Context r2 = r10.getContext()
            java.util.List r3 = r10.getLibrarySection(r11, r12)
            r5 = 1
            r7 = r12
            r6 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7)
            goto Lb6
        L87:
            f9.f r1 = new f9.f
            android.content.Context r2 = r10.getContext()
            java.util.List r3 = r10.getLibrarySection(r11, r12)
            boolean r5 = r10.isAddMusicToPlaylistMode()
            r6 = 0
            r4 = 0
            r8 = r12
            r7 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            if (r13 == 0) goto Lb6
            int r2 = r13.length()
            if (r2 <= 0) goto Lb6
            java.lang.String r2 = "0"
            boolean r2 = r2.equals(r13)
            if (r2 != 0) goto Lb6
            r6 = r16
            r1.f58046e0 = r6
            r2 = r14
            r1.f58044c0 = r2
            r1.f58045d0 = r13
        Lb6:
            if (r1 == 0) goto Lba
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r9 = r1.f58025e
        Lba:
            java.util.Collection r9 = (java.util.Collection) r9
            if (r9 == 0) goto Le4
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto Lc5
            goto Le4
        Lc5:
            r2 = 4
            if (r12 != r2) goto Le4
            com.apple.android.music.library.model.LibrarySections r2 = r10.detailTypeSection
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            if (r2 == r3) goto Le4
            boolean r2 = r10.isAddMusicToPlaylistMode()
            if (r2 != 0) goto Le4
            if (r1 == 0) goto Le4
            com.apple.android.music.model.CollectionItemView r2 = r10.mostRecentlyEditedPlaylist
            com.apple.android.medialibrary.results.l r3 = r1.f58023c
            if (r3 == 0) goto Le4
            int r3 = r3.getItemCount()
            if (r3 <= 0) goto Le4
            r1.f58030k = r2
        Le4:
            if (r1 == 0) goto Lef
            com.apple.android.medialibrary.results.l r0 = r10.songsSearchQueryResultsIndices
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r0)
            r1.f58024d = r2
        Lef:
            return r1
    }

    private final void createDataSourceForLinearContent(com.apple.android.medialibrary.results.l r3, java.lang.String r4, long r5, java.lang.String r7, int r8) {
            r2 = this;
            r0 = r8
            r8 = r4
            r4 = r0
            r0 = r5
            r5 = r7
            r6 = r0
            f9.b r4 = r2.createDataSource(r3, r4, r5, r6, r8)
            r2.updateStructureController(r4, r3)
            return
    }

    private final void createDataSourceWithMultipleSubsections(java.lang.String r15, long r16, java.lang.String r18, int r19, com.apple.android.medialibrary.results.l... r20) {
            r14 = this;
            r0 = r18
            r1 = r20
            int r2 = r1.length
            int r2 = r1.length
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 >= r3) goto L25
            f9.f r6 = new f9.f
            android.content.Context r7 = r14.getContext()
            r8 = r1[r5]
            boolean r2 = r14.isAddMusicToPlaylistMode()
            r9 = r2 ^ 1
            java.lang.String r12 = r14.pageTitle
            r10 = 1
            r11 = 1
            r13 = r19
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            r14.isHasMixedContentTypes = r5
            goto L49
        L25:
            f9.c r7 = new f9.c
            android.content.Context r8 = r14.getContext()
            boolean r2 = r14.isAddMusicToPlaylistMode()
            r9 = r2 ^ 1
            java.lang.String r10 = r14.pageTitle
            int r2 = r1.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r1, r2)
            r12 = r2
            com.apple.android.medialibrary.results.l[] r12 = (com.apple.android.medialibrary.results.l[]) r12
            r11 = r19
            r7.<init>(r8, r9, r10, r11, r12)
            boolean r2 = r14.isAddMusicToPlaylistMode()
            r7.f58014Q = r2
            r14.isHasMixedContentTypes = r4
            r6 = r7
        L49:
            if (r0 == 0) goto L66
            int r2 = r0.length()
            if (r2 != 0) goto L52
            goto L66
        L52:
            java.lang.String r2 = "0"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L66
            boolean r2 = r14.isHasConnectivity
            if (r2 == 0) goto L66
            r6.f58046e0 = r15
            r2 = r16
            r6.f58044c0 = r2
            r6.f58045d0 = r0
        L66:
            r15 = r1[r5]
            r14.setupResults(r15)
            r14.invalidateStructureController(r6)
            return
    }

    private final void createDataSourceWithMultipleSubsections(java.lang.String r14, long r15, java.lang.String r17, int r18, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>... r19) {
            r13 = this;
            r0 = r17
            r1 = r19
            int r2 = r1.length
            int r2 = r1.length
            r3 = 2
            r4 = 1
            if (r2 >= r3) goto L25
            f9.f r5 = new f9.f
            android.content.Context r6 = r13.getContext()
            r2 = 0
            r7 = r1[r2]
            boolean r1 = r13.isAddMusicToPlaylistMode()
            r8 = r1 ^ 1
            java.lang.String r11 = r13.pageTitle
            r9 = 1
            r10 = 1
            r12 = r18
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r13.isHasMixedContentTypes = r2
            goto L49
        L25:
            f9.c r6 = new f9.c
            android.content.Context r7 = r13.getContext()
            boolean r2 = r13.isAddMusicToPlaylistMode()
            r8 = r2 ^ 1
            java.lang.String r9 = r13.pageTitle
            int r2 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            r11 = r1
            java.util.List[] r11 = (java.util.List[]) r11
            r10 = r18
            r6.<init>(r7, r8, r9, r10, r11)
            boolean r1 = r13.isAddMusicToPlaylistMode()
            r6.f58014Q = r1
            r13.isHasMixedContentTypes = r4
            r5 = r6
        L49:
            if (r0 == 0) goto L65
            int r1 = r0.length()
            if (r1 != 0) goto L52
            goto L65
        L52:
            java.lang.String r1 = "0"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L65
            boolean r1 = r13.isHasConnectivity
            if (r1 == 0) goto L65
            r5.f58046e0 = r14
            r1 = r15
            r5.f58044c0 = r1
            r5.f58045d0 = r0
        L65:
            r13.invalidateStructureController(r5)
            return
    }

    private final void createSearchSession() {
            r7 = this;
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = r7.searchSession
            if (r0 != 0) goto L19
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r0.getInstance()
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r2 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.LIBRARY
            u3.a r3 = androidx.lifecycle.c0.a(r7)
            r6 = 0
            r4 = 0
            r5 = 4
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.DefaultImpls.createMediaApiSearchSession$default(r1, r2, r3, r4, r5, r6)
            r7.searchSession = r0
        L19:
            return
    }

    private final void customizeErrorForPlaylist() {
            r2 = this;
            boolean r0 = r2.isDownloadedMusicMode
            if (r0 == 0) goto L1d
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r2.errorTitleLiveData
            r1 = 2132018326(0x7f140496, float:1.9674955E38)
            java.lang.String r1 = r2.getString(r1)
            r0.postValue(r1)
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r2.errorDescriptionLiveData
            r1 = 2132018325(0x7f140495, float:1.9674953E38)
            java.lang.String r1 = r2.getString(r1)
            r0.postValue(r1)
            goto L35
        L1d:
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r2.errorTitleLiveData
            r1 = 2132018334(0x7f14049e, float:1.9674972E38)
            java.lang.String r1 = r2.getString(r1)
            r0.postValue(r1)
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r2.errorDescriptionLiveData
            r1 = 2132018333(0x7f14049d, float:1.967497E38)
            java.lang.String r1 = r2.getString(r1)
            r0.postValue(r1)
        L35:
            boolean r0 = r2.isAddMusicToPlaylistMode()
            if (r0 != 0) goto L52
            boolean r0 = r2.isDownloadedMusicMode
            if (r0 != 0) goto L52
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r2.playlistErrorButtonLabelLiveData
            r1 = 2132019076(0x7f140784, float:1.9676477E38)
            java.lang.String r1 = r2.getString(r1)
            r0.postValue(r1)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r2.errorPageButtonVisible
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.postValue(r0)
        L52:
            return
    }

    public static /* synthetic */ void d(com.apple.android.music.library.LibraryDetailsViewModel r0, java.lang.Throwable r1) {
            reinitializeLibrary$lambda$10(r0, r1)
            return
    }

    private final void enableDisableFastScroller(boolean r2) {
            r1 = this;
            boolean r0 = r1.turnOffFastScroller
            if (r0 == 0) goto L8
            r2 = 0
            r1.isFastScrollerEnabled = r2
            return
        L8:
            r1.isFastScrollerEnabled = r2
            return
    }

    private final com.apple.android.music.library.model.LibraryState getCurrentLibraryState() {
            r0 = this;
            com.apple.android.music.library2.LibraryViewModel r0 = r0.libraryViewModel
            if (r0 == 0) goto L9
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            return r0
        L9:
            r0 = 0
            return r0
    }

    private final java.lang.String getFilterOnSearchWithNoResultsErrorDescription() {
            r2 = this;
            com.apple.android.music.library.model.LibrarySections r0 = r2.detailTypeSection
            if (r0 != 0) goto L6
            r0 = -1
            goto Le
        L6:
            int[] r1 = com.apple.android.music.library.LibraryDetailsViewModel.c.f43669a
            int r0 = r0.ordinal()
            r0 = r1[r0]
        Le:
            switch(r0) {
                case 1: goto L3c;
                case 2: goto L3c;
                case 3: goto L34;
                case 4: goto L2c;
                case 5: goto L24;
                case 6: goto L1c;
                case 7: goto L11;
                case 8: goto L14;
                default: goto L11;
            }
        L11:
            java.lang.String r2 = ""
            return r2
        L14:
            r0 = 2132018705(0x7f140611, float:1.9675724E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L1c:
            r0 = 2132018706(0x7f140612, float:1.9675726E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L24:
            r0 = 2132018717(0x7f14061d, float:1.9675749E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L2c:
            r0 = 2132018704(0x7f140610, float:1.9675722E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L34:
            r0 = 2132018703(0x7f14060f, float:1.967572E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L3c:
            r0 = 2132018707(0x7f140613, float:1.9675728E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
    }

    private final int getItemCount(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r2, int r3) {
            r1 = this;
            if (r2 != 0) goto L4
            r1 = 0
            return r1
        L4:
            r0 = 26
            if (r3 == r0) goto Lcf
            r0 = 27
            if (r3 == r0) goto Lb9
            r0 = 46
            if (r3 == r0) goto La3
            switch(r3) {
                case 1: goto L8d;
                case 2: goto L71;
                case 3: goto L5a;
                case 4: goto La3;
                case 5: goto L5a;
                case 6: goto L43;
                case 7: goto L2c;
                case 8: goto L15;
                default: goto L13;
            }
        L13:
            goto Le4
        L15:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r2.getResults()
            if (r1 == 0) goto Le4
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getGenre()
            if (r1 == 0) goto Le4
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto Le4
            r1.size()
            goto Le4
        L2c:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r2.getResults()
            if (r1 == 0) goto Le4
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getComposer()
            if (r1 == 0) goto Le4
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto Le4
            r1.size()
            goto Le4
        L43:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r2.getResults()
            if (r1 == 0) goto Le4
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getArtist()
            if (r1 == 0) goto Le4
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto Le4
            r1.size()
            goto Le4
        L5a:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r2.getResults()
            if (r1 == 0) goto Le4
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getAlbum()
            if (r1 == 0) goto Le4
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto Le4
            r1.size()
            goto Le4
        L71:
            boolean r1 = r1.isAddMusicToPlaylistMode()
            if (r1 == 0) goto Le4
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r2.getResults()
            if (r1 == 0) goto Le4
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getMusic_video()
            if (r1 == 0) goto Le4
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto Le4
            r1.size()
            goto Le4
        L8d:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r2.getResults()
            if (r1 == 0) goto Le4
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getSong()
            if (r1 == 0) goto Le4
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto Le4
            r1.size()
            goto Le4
        La3:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r2.getResults()
            if (r1 == 0) goto Le4
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getPlaylist()
            if (r1 == 0) goto Le4
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto Le4
            r1.size()
            goto Le4
        Lb9:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r2.getResults()
            if (r1 == 0) goto Le4
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getEpisode()
            if (r1 == 0) goto Le4
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto Le4
            r1.size()
            goto Le4
        Lcf:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r2.getResults()
            if (r1 == 0) goto Le4
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getSeasons()
            if (r1 == 0) goto Le4
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto Le4
            r1.size()
        Le4:
            r1 = 40
            return r1
    }

    private final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getLibrarySection(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r3, int r4) {
            r2 = this;
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            r1 = 27
            if (r4 == r1) goto Lcb
            r1 = 46
            if (r4 == r1) goto Lb9
            switch(r4) {
                case 1: goto La7;
                case 2: goto L95;
                case 3: goto L58;
                case 4: goto Lb9;
                case 5: goto L46;
                case 6: goto L34;
                case 7: goto L22;
                case 8: goto L10;
                default: goto Lf;
            }
        Lf:
            return r0
        L10:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r3.getResults()
            if (r2 == 0) goto L21
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getGenre()
            if (r2 == 0) goto L21
            java.util.List r2 = r2.getData()
            return r2
        L21:
            return r0
        L22:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r3.getResults()
            if (r2 == 0) goto L33
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getComposer()
            if (r2 == 0) goto L33
            java.util.List r2 = r2.getData()
            return r2
        L33:
            return r0
        L34:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r3.getResults()
            if (r2 == 0) goto L45
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getArtist()
            if (r2 == 0) goto L45
            java.util.List r2 = r2.getData()
            return r2
        L45:
            return r0
        L46:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r3.getResults()
            if (r2 == 0) goto L57
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getAlbum()
            if (r2 == 0) goto L57
            java.util.List r2 = r2.getData()
            return r2
        L57:
            return r0
        L58:
            boolean r2 = r2.isShowAlbumsListForContentType
            if (r2 == 0) goto L83
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r3.getResults()
            if (r2 == 0) goto L6d
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getAlbum()
            if (r2 == 0) goto L6d
            java.util.List r2 = r2.getData()
            goto L6e
        L6d:
            r2 = r0
        L6e:
            if (r2 != 0) goto L82
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r3.getResults()
            if (r2 == 0) goto L81
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getMusic_video()
            if (r2 == 0) goto L81
            java.util.List r2 = r2.getData()
            return r2
        L81:
            return r0
        L82:
            return r2
        L83:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r3.getResults()
            if (r2 == 0) goto L94
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getAlbum()
            if (r2 == 0) goto L94
            java.util.List r2 = r2.getData()
            return r2
        L94:
            return r0
        L95:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r3.getResults()
            if (r2 == 0) goto La6
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getMusic_video()
            if (r2 == 0) goto La6
            java.util.List r2 = r2.getData()
            return r2
        La6:
            return r0
        La7:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r3.getResults()
            if (r2 == 0) goto Lb8
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getSong()
            if (r2 == 0) goto Lb8
            java.util.List r2 = r2.getData()
            return r2
        Lb8:
            return r0
        Lb9:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r3.getResults()
            if (r2 == 0) goto Lca
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getPlaylist()
            if (r2 == 0) goto Lca
            java.util.List r2 = r2.getData()
            return r2
        Lca:
            return r0
        Lcb:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r3.getResults()
            if (r2 == 0) goto Ldc
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getEpisode()
            if (r2 == 0) goto Ldc
            java.util.List r2 = r2.getData()
            return r2
        Ldc:
            return r0
    }

    public static /* synthetic */ void getPlaybackFilterContentType$annotations() {
            return
    }

    private final p522zh.m<com.apple.android.medialibrary.results.SVMediaError> getReinitializeInstanceSingle() {
            r2 = this;
            java.lang.String r2 = com.apple.android.music.library.LibraryDetailsViewModel.TAG
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            java.util.Objects.toString(r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L1c
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r2 = r0.c0(r2)
            return r2
        L1c:
            java.lang.Throwable r0 = new java.lang.Throwable
            java.lang.String r1 = " : reinitializeInstanceSingle: MediaLibrary is null"
            java.lang.String r2 = A.c.d(r2, r1)
            r0.<init>(r2)
            Mh.h r2 = p522zh.m.e(r0)
            return r2
    }

    private final N6.g.a getSearchDownloadState(N6.g r1) {
            r0 = this;
            boolean r0 = r1 instanceof N6.a
            if (r0 == 0) goto Lc
            N6.a r1 = (N6.a) r1
            N6.g$a r0 = r1.f13133r
            kotlin.jvm.internal.l.d(r0)
            return r0
        Lc:
            if (r1 == 0) goto L16
            N6.g$a r0 = r1.getDownloadState()
            if (r0 != 0) goto L15
            goto L16
        L15:
            return r0
        L16:
            N6.g$a r0 = N6.g.a.None
            return r0
    }

    private final N6.g getSearchMediaParams() {
            r2 = this;
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            N6.g$c r1 = N6.g.c.MediaTypeMovie
            r0.b(r1)
            N6.g$c r1 = N6.g.c.MediaTypeTVShow
            r0.b(r1)
            N6.g$c r1 = N6.g.c.MediaTypeMusicVideo
            r0.b(r1)
            com.apple.android.music.library.model.LibrarySections r2 = r2.detailTypeSection
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.SONGS
            if (r2 != r1) goto L21
            N6.l r2 = com.apple.android.music.library.model.LibraryQueryHelper.getLibrarySectionSortDescriptor(r1)
            r0.f13176a = r2
            goto L2e
        L21:
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.COMPILATIONS
            if (r2 != r1) goto L2e
            N6.f$b r2 = N6.f.b.CollectionTypeCompilation
            java.lang.String r1 = "collectionType"
            kotlin.jvm.internal.l.g(r2, r1)
            r0.f13157o = r2
        L2e:
            N6.f r2 = new N6.f
            r2.<init>(r0)
            return r2
    }

    private final java.lang.String getSearchWordFilter() {
            r0 = this;
            java.lang.String r0 = r0.searchWordFilter
            return r0
    }

    private final com.apple.android.music.library.LibraryDetailsViewModel.a getSubSectionAttributes() {
            r3 = this;
            int r0 = r3.sectionToDetail
            r1 = 6
            if (r0 == r1) goto L3e
            r1 = 7
            if (r0 == r1) goto L38
            r1 = 8
            if (r0 == r1) goto L32
            r1 = 26
            if (r0 == r1) goto L24
            r1 = 33
            if (r0 == r1) goto L16
            r3 = 0
            return r3
        L16:
            com.apple.android.music.library.LibraryDetailsViewModel$a r0 = new com.apple.android.music.library.LibraryDetailsViewModel$a
            r0.<init>()
            long r1 = r3.pidToDetail
            r0.f43667a = r1
            java.lang.String r3 = r3.librarySearchAdamId
            r0.f43668b = r3
            return r0
        L24:
            com.apple.android.music.library.LibraryDetailsViewModel$a r0 = new com.apple.android.music.library.LibraryDetailsViewModel$a
            r0.<init>()
            long r1 = r3.pidToDetail
            r0.f43667a = r1
            java.lang.String r3 = r3.librarySearchAdamId
            r0.f43668b = r3
            return r0
        L32:
            com.apple.android.music.library.LibraryDetailsViewModel$a r3 = new com.apple.android.music.library.LibraryDetailsViewModel$a
            r3.<init>()
            return r3
        L38:
            com.apple.android.music.library.LibraryDetailsViewModel$a r3 = new com.apple.android.music.library.LibraryDetailsViewModel$a
            r3.<init>()
            return r3
        L3e:
            com.apple.android.music.library.LibraryDetailsViewModel$a r0 = new com.apple.android.music.library.LibraryDetailsViewModel$a
            r0.<init>()
            long r1 = r3.pidToDetail
            r0.f43667a = r1
            java.lang.String r3 = r3.librarySearchAdamId
            r0.f43668b = r3
            return r0
    }

    private final Sh.a<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> getUpdateLibraryObserver() {
            r1 = this;
            com.apple.android.music.library.LibraryDetailsViewModel$r r0 = new com.apple.android.music.library.LibraryDetailsViewModel$r
            r0.<init>(r1)
            Ah.a r1 = r1.compositeDisposable
            r1.c(r0)
            return r0
    }

    private final void hideProgressLoader() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.playlistsLoaderVisibleLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.postValue(r0)
            return
    }

    private final void invalidateStructureController(p120f9.b r5) {
            r4 = this;
            r4.updateDataSourceCurrentPlayingItem(r5)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<f9.b>> r0 = r4.libraryResponse
            java.lang.Object r0 = r0.getValue()
            r1 = 0
            if (r0 == 0) goto L33
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<f9.b>> r0 = r4.libraryResponse
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            if (r0 == 0) goto L1b
            T r0 = r0.f40704c
            f9.b r0 = (p120f9.b) r0
            goto L1c
        L1b:
            r0 = r1
        L1c:
            if (r0 == r5) goto L35
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<f9.b>> r0 = r4.libraryResponse
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            if (r0 == 0) goto L2d
            T r0 = r0.f40704c
            f9.b r0 = (p120f9.b) r0
            goto L2e
        L2d:
            r0 = r1
        L2e:
            r4.previousDataSource = r0
            r4.dataSource = r5
            goto L35
        L33:
            r4.dataSource = r5
        L35:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<f9.b>> r0 = r4.libraryResponse
            com.apple.android.music.common.T0 r2 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r3 = com.apple.android.music.common.U0.SUCCESS
            r2.<init>(r3, r5, r1)
            r0.postValue(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r4 = r4.artistWithNoContentLiveData
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.postValue(r5)
            return
    }

    private final boolean isArtistFetchable(com.apple.android.music.mediaapi.repository.MediaApiResponse r3) {
            r2 = this;
            r2 = 0
            if (r3 == 0) goto L21
            com.apple.android.music.mediaapi.models.Error[] r0 = r3.getErrors()
            if (r0 == 0) goto L21
            java.lang.Object r0 = p042bi.n.S(r0)
            com.apple.android.music.mediaapi.models.Error r0 = (com.apple.android.music.mediaapi.models.Error) r0
            if (r0 == 0) goto L21
            java.lang.Integer r0 = r0.getStatus()
            if (r0 != 0) goto L18
            goto L21
        L18:
            int r0 = r0.intValue()
            r1 = 404(0x194, float:5.66E-43)
            if (r0 != r1) goto L21
            return r2
        L21:
            if (r3 == 0) goto L30
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r3.getData()
            if (r0 == 0) goto L30
            java.lang.Object r0 = p042bi.n.S(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            goto L31
        L30:
            r0 = 0
        L31:
            if (r0 == 0) goto L36
            r0.getTitle()
        L36:
            if (r0 == 0) goto L3b
            r0.getId()
        L3b:
            if (r3 == 0) goto L4e
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getData()
            if (r3 == 0) goto L4e
            int r3 = r3.length
            r0 = 1
            if (r3 != 0) goto L49
            r3 = r0
            goto L4a
        L49:
            r3 = r2
        L4a:
            r3 = r3 ^ r0
            if (r3 != r0) goto L4e
            return r0
        L4e:
            return r2
    }

    private final void isLibraryArtistFetchable() {
            r4 = this;
            java.lang.String r0 = r4.pageTitle
            java.lang.String r1 = "Various Artists"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto Lb
            return
        Lb:
            Nj.r0 r0 = r4.isArtistFetchableJob
            r1 = 0
            if (r0 == 0) goto L1e
            boolean r0 = r0.isActive()
            r2 = 1
            if (r0 != r2) goto L1e
            Nj.r0 r0 = r4.isArtistFetchableJob
            if (r0 == 0) goto L1e
            r0.a(r1)
        L1e:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.library.LibraryDetailsViewModel$e r2 = new com.apple.android.music.library.LibraryDetailsViewModel$e
            r2.<init>(r4, r1)
            r3 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r1, r1, r2, r3)
            r4.isArtistFetchableJob = r0
            return
    }

    private final boolean isLibraryDownloadedMusicMode() {
            r0 = this;
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r0 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r0)
            boolean r0 = r0.isDownloadMode()
            return r0
    }

    private final boolean isUpdateCurrentPlayingItemInProgress() {
            r2 = this;
            Nj.r0 r2 = r2.updateCurrentPlayingItemJob
            r0 = 0
            if (r2 == 0) goto Ld
            boolean r2 = r2.isActive()
            r1 = 1
            if (r2 != r1) goto Ld
            return r1
        Ld:
            return r0
    }

    private final boolean isUpdateCurrentPlayingItemStateInProgress() {
            r2 = this;
            Nj.r0 r2 = r2.updateCurrentPlayingItemStateJob
            r0 = 0
            if (r2 == 0) goto Ld
            boolean r2 = r2.isActive()
            r1 = 1
            if (r2 != r1) goto Ld
            return r1
        Ld:
            return r0
    }

    private final void onAlbumSubSectionQueryResult(com.apple.android.medialibrary.results.l r14, com.apple.android.music.library.LibraryDetailsViewModel.a r15) {
            r13 = this;
            r0 = 0
            r13.isLoadInProgress = r0
            r1 = 1
            if (r14 == 0) goto Lf
            int r2 = r14.getItemCount()
            if (r2 != 0) goto Ld
            goto Lf
        Ld:
            r2 = r0
            goto L10
        Lf:
            r2 = r1
        L10:
            long r3 = r15.f43667a
            r3 = 26
            r4 = 6
            if (r2 == 0) goto L35
            if (r14 == 0) goto L1c
            r14.release()
        L1c:
            int r5 = r13.sectionToDetail
            if (r5 == r4) goto L23
            if (r5 == r3) goto L23
            return
        L23:
            r13.isArtistDetailPage()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r5 = r13.isErrorLayoutVisibleLiveData
            boolean r6 = r13.isArtistDetailPage()
            r1 = r1 ^ r6
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r5.postValue(r1)
            goto L3c
        L35:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r13.isErrorLayoutVisibleLiveData
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r1.postValue(r5)
        L3c:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r13.fastScrollerVisibleLiveData
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r1.postValue(r5)
            int r11 = r13.sectionToDetail
            if (r11 == r4) goto L95
            r1 = 8
            if (r11 == r1) goto L7c
            if (r11 == r3) goto L6e
            r0 = 33
            if (r11 == r0) goto L60
            java.lang.String r7 = r13.pageTitle
            long r8 = r15.f43667a
            java.lang.String r10 = r15.f43668b
            com.apple.android.medialibrary.results.l[] r12 = new com.apple.android.medialibrary.results.l[]{r14}
            r6 = r13
            r6.createDataSourceWithMultipleSubsections(r7, r8, r10, r11, r12)
            return
        L60:
            r0 = r13
            java.lang.String r2 = r0.seeMoreTitle
            long r3 = r15.f43667a
            java.lang.String r5 = r15.f43668b
            r6 = 26
            r1 = r14
            r0.createDataSourceForLinearContent(r1, r2, r3, r5, r6)
            return
        L6e:
            r0 = r13
            r1 = r14
            java.lang.String r2 = r0.seeMoreTitle
            long r3 = r15.f43667a
            java.lang.String r5 = r15.f43668b
            r6 = 27
            r0.createDataSourceForLinearContent(r1, r2, r3, r5, r6)
            return
        L7c:
            r6 = r13
            r1 = r14
            java.lang.String r7 = r6.pageTitle
            long r8 = r15.f43667a
            java.lang.String r10 = r15.f43668b
            com.apple.android.medialibrary.results.l[] r12 = new com.apple.android.medialibrary.results.l[]{r1}
            r6.createDataSourceWithMultipleSubsections(r7, r8, r10, r11, r12)
            if (r1 == 0) goto L91
            int r0 = r1.getItemCount()
        L91:
            r6.setupIndexListView(r0)
            return
        L95:
            r6 = r13
            r1 = r14
            r6.showCombinedResultForArtist(r1, r15, r2)
            return
    }

    private final void onAlbumSubSectionQueryResult(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r13, com.apple.android.music.library.LibraryDetailsViewModel.a r14) {
            r12 = this;
            r3 = 1
            r7 = 0
            int r4 = r12.pageContentType
            java.util.List r8 = r12.getLibrarySection(r13, r4)
            if (r8 == 0) goto Ld
            r8.size()
        Ld:
            java.util.Objects.toString(r8)
            r12.isLoadInProgress = r7
            r4 = 0
            if (r13 == 0) goto L26
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = r13.getResults()
            if (r5 == 0) goto L26
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r5.getMusic_video()
            if (r5 == 0) goto L26
            java.util.List r5 = r5.getData()
            goto L27
        L26:
            r5 = r4
        L27:
            if (r13 == 0) goto L39
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r13.getResults()
            if (r1 == 0) goto L39
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getAlbum()
            if (r1 == 0) goto L39
            java.util.List r4 = r1.getData()
        L39:
            int r1 = r12.sectionToDetail
            r6 = 6
            if (r1 != r6) goto L59
            r1 = r5
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L49
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L55
        L49:
            r1 = r4
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L57
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L55
            goto L57
        L55:
            r9 = r7
            goto L65
        L57:
            r9 = r3
            goto L65
        L59:
            r1 = r8
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L57
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L55
            goto L57
        L65:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r12.isErrorLayoutVisibleLiveData
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r1.postValue(r10)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r12.fastScrollerVisibleLiveData
            r1.postValue(r10)
            r1 = r5
            int r5 = r12.sectionToDetail
            if (r5 == r6) goto La7
            r1 = 8
            if (r5 == r1) goto L8c
            if (r14 == 0) goto Ldd
            long r10 = r14.f43667a
            java.lang.String r1 = r12.pageTitle
            java.lang.String r4 = r14.f43668b
            java.util.List[] r6 = new java.util.List[r3]
            r6[r7] = r8
            r0 = r12
            r2 = r10
            r0.createDataSourceWithMultipleSubsections(r1, r2, r4, r5, r6)
            goto Ldd
        L8c:
            if (r14 == 0) goto L9d
            long r10 = r14.f43667a
            java.lang.String r1 = r12.pageTitle
            java.lang.String r4 = r14.f43668b
            java.util.List[] r6 = new java.util.List[r3]
            r6[r7] = r8
            r0 = r12
            r2 = r10
            r0.createDataSourceWithMultipleSubsections(r1, r2, r4, r5, r6)
        L9d:
            if (r8 == 0) goto La3
            int r7 = r8.size()
        La3:
            r12.setupIndexListView(r7)
            goto Ldd
        La7:
            if (r14 == 0) goto Ldd
            long r5 = r14.f43667a
            r8 = r4
            java.util.Collection r8 = (java.util.Collection) r8
            if (r8 == 0) goto Lcb
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto Lb9
            r4 = r1
            r10 = r5
            goto Lcd
        Lb9:
            java.lang.String r1 = r12.pageTitle
            r8 = r4
            java.lang.String r4 = r14.f43668b
            r10 = r5
            int r5 = r12.sectionToDetail
            java.util.List[] r6 = new java.util.List[r3]
            r6[r7] = r8
            r0 = r12
            r2 = r10
            r0.createDataSourceWithMultipleSubsections(r1, r2, r4, r5, r6)
            goto Ldd
        Lcb:
            r10 = r5
            r4 = r1
        Lcd:
            java.lang.String r1 = r12.pageTitle
            java.lang.String r2 = r14.f43668b
            int r5 = r12.sectionToDetail
            java.util.List[] r6 = new java.util.List[r3]
            r6[r7] = r4
            r0 = r12
            r4 = r2
            r2 = r10
            r0.createDataSourceWithMultipleSubsections(r1, r2, r4, r5, r6)
        Ldd:
            if (r9 == 0) goto Le3
            r1 = 3
            r12.showError(r1)
        Le3:
            return
    }

    private final java.lang.Object onQueryResult(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r14, int r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
            r13 = this;
            r1 = r16
            boolean r2 = r1 instanceof com.apple.android.music.library.LibraryDetailsViewModel.g
            if (r2 == 0) goto L16
            r2 = r1
            com.apple.android.music.library.LibraryDetailsViewModel$g r2 = (com.apple.android.music.library.LibraryDetailsViewModel.g) r2
            int r3 = r2.f43681d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.f43681d = r3
        L14:
            r9 = r2
            goto L1c
        L16:
            com.apple.android.music.library.LibraryDetailsViewModel$g r2 = new com.apple.android.music.library.LibraryDetailsViewModel$g
            r2.<init>(r13, r1)
            goto L14
        L1c:
            java.lang.Object r1 = r9.f43679b
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r9.f43681d
            r11 = 0
            r12 = 1
            if (r2 == 0) goto L36
            if (r2 != r12) goto L2e
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r9.f43678a
            p020ai.r.b(r1)
            goto L87
        L2e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L36:
            p020ai.r.b(r1)
            boolean r1 = r13.shouldTurnOffFastScroller(r15)
            r13.turnOffFastScroller = r1
            r4 = 0
            r6 = 0
            r3 = 0
            r7 = 28
            r8 = 0
            r0 = r13
            r1 = r14
            r2 = r15
            updateStructureController$default(r0, r1, r2, r3, r4, r6, r7, r8)
            f9.b r1 = r13.dataSource
            if (r1 == 0) goto L5d
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f58025e
            if (r1 == 0) goto L5d
            int r1 = r1.size()
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r1)
        L5d:
            boolean r1 = r13.isTopLibrarySection()
            if (r1 == 0) goto L99
            f9.b r1 = r13.dataSource
            if (r1 == 0) goto L6a
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f58025e
            goto L6b
        L6a:
            r1 = 0
        L6b:
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L75
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L99
        L75:
            com.apple.android.music.library.model.LibrarySections r1 = r13.detailTypeSection
            if (r1 == 0) goto L91
            ja.Y r2 = p202ja.Y.f60604a
            r9.f43678a = r13
            r9.f43681d = r12
            java.lang.Object r1 = r2.m(r1, r9)
            if (r1 != r10) goto L86
            return r10
        L86:
            r0 = r13
        L87:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != r12) goto L92
            r11 = r12
            goto L92
        L91:
            r0 = r13
        L92:
            if (r11 == 0) goto L9a
            r1 = 6
            r0.showError(r1)
            goto La1
        L99:
            r0 = r13
        L9a:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.isErrorLayoutVisibleLiveData
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.postValue(r1)
        La1:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final void onQueryResult(com.apple.android.medialibrary.results.l r11, int r12) {
            r10 = this;
            r0 = 0
            r10.isLoadInProgress = r0
            boolean r1 = r10.shouldTurnOffFastScroller(r12)
            r10.turnOffFastScroller = r1
            if (r11 == 0) goto Lf
            int r0 = r11.getItemCount()
        Lf:
            r10.setupIndexListView(r0)
            r8 = 28
            r9 = 0
            r4 = 0
            r5 = 0
            r7 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            updateStructureController$default(r1, r2, r3, r4, r5, r7, r8, r9)
            if (r2 == 0) goto L28
            int r10 = r2.getItemCount()
            if (r10 != 0) goto L28
            return
        L28:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r10 = r1.isErrorLayoutVisibleLiveData
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r10.postValue(r11)
            return
    }

    private static final void onStart$lambda$11(java.lang.Boolean r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    private final void queryArtistForFavoriteStatusById() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.library.LibraryDetailsViewModel$h r1 = new com.apple.android.music.library.LibraryDetailsViewModel$h
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    private final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder queryCmdForArtistFavoriteStatusDetailPage() {
            r3 = this;
            com.apple.android.music.mediaapi.models.Artist r0 = new com.apple.android.music.mediaapi.models.Artist
            r0.<init>()
            java.lang.String r1 = r3.librarySearchAdamId
            r0.setId(r1)
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r1 = r1.getType()
            r0.setType(r1)
            long r1 = r3.pidToDetail
            r0.setPersistentId(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r3 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r3.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r3 = r3.forEntity(r0)
            N6.b$a r0 = new N6.b$a
            r0.<init>()
            N6.b r1 = new N6.b
            r1.<init>(r0)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r3.withMediaLibraryQueryParams(r1)
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1}
            java.util.LinkedHashSet r1 = p042bi.L.q(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.withSources(r1)
            r1 = 1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.withQueryOnlyEntityMetadata(r1)
            r0.withQueryResults(r1)
            return r3
    }

    private final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder queryCmdForArtistFetchableDetailPage() {
            r3 = this;
            com.apple.android.music.mediaapi.models.Artist r0 = new com.apple.android.music.mediaapi.models.Artist
            r0.<init>()
            java.lang.String r1 = r3.librarySearchAdamId
            r0.setId(r1)
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r1 = r1.getType()
            r0.setType(r1)
            long r1 = r3.pidToDetail
            r0.setPersistentId(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r1.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r1.forEntity(r0)
            N6.b$a r1 = new N6.b$a
            r1.<init>()
            N6.b r2 = new N6.b
            r2.<init>(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r0.withMediaLibraryQueryParams(r2)
            java.util.Map<java.lang.String, java.lang.String> r3 = r3.artistFetchableParams
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r3 = r1.withUrlQueryParams(r3)
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1}
            java.util.LinkedHashSet r1 = p042bi.L.q(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r3 = r3.withSources(r1)
            r1 = 0
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r3 = r3.ignoreCache(r1)
            r3.withQueryResults(r1)
            return r0
    }

    private final void registerLibrarySectionSearchResultsListener() {
            r4 = this;
            Nj.r0 r0 = r4.librarySectionSearchResultsJob
            r1 = 0
            if (r0 == 0) goto L13
            boolean r0 = r0.isActive()
            r2 = 1
            if (r0 != r2) goto L13
            Nj.r0 r0 = r4.librarySectionSearchResultsJob
            if (r0 == 0) goto L13
            r0.a(r1)
        L13:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.library.LibraryDetailsViewModel$i r2 = new com.apple.android.music.library.LibraryDetailsViewModel$i
            r2.<init>(r4, r1)
            r3 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r1, r1, r2, r3)
            r4.librarySectionSearchResultsJob = r0
            return
    }

    private static final void reinitializeLibrary$lambda$10(com.apple.android.music.library.LibraryDetailsViewModel r0, java.lang.Throwable r1) {
            r0.hideProgressLoader()
            r1 = 4
            r0.showError(r1)
            return
    }

    private static final void reinitializeLibrary$lambda$9(com.apple.android.music.library.LibraryDetailsViewModel r2, com.apple.android.medialibrary.results.SVMediaError r3) {
            java.lang.String r0 = "initializeError"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.hideProgressLoader()
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r3.code()
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r0 == r1) goto L3b
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r3.code()
            java.util.Objects.toString(r3)
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            r0 = 0
            if (r3 == 0) goto L24
            r1 = r3
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r1.f37779h
            goto L25
        L24:
            r1 = r0
        L25:
            if (r3 == 0) goto L2b
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            com.apple.android.medialibrary.results.h r0 = r3.f37792v
        L2b:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r1 != r3) goto L3b
            if (r0 == 0) goto L3b
            com.apple.android.medialibrary.results.h$a r3 = com.apple.android.medialibrary.results.h.a.InitialLoadContainersFailed
            com.apple.android.medialibrary.results.h$a r0 = r0.f37822a
            if (r0 != r3) goto L3b
            r3 = 4
            r2.showError(r3)
        L3b:
            return
    }

    private final void setupAlbumsDetailsPageForType() {
            r4 = this;
            int r0 = r4.sectionToDetail
            r1 = 6
            r2 = 3
            r3 = 0
            if (r0 == r1) goto L7d
            r1 = 7
            if (r0 == r1) goto L68
            r1 = 8
            if (r0 == r1) goto L53
            r1 = 26
            if (r0 == r1) goto L34
            r2 = 33
            if (r0 == r2) goto L17
            return
        L17:
            r4.pageContentType = r1
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r4.queryHelper
            if (r0 == 0) goto L23
            long r1 = r4.pidToDetail
            zh.m r3 = r0.getShowSeasons(r1)
        L23:
            com.apple.android.music.library.LibraryDetailsViewModel$a r0 = new com.apple.android.music.library.LibraryDetailsViewModel$a
            r0.<init>()
            long r1 = r4.pidToDetail
            r0.f43667a = r1
            java.lang.String r1 = r4.librarySearchAdamId
            r0.f43668b = r1
            r4.subscribeAndHandleAlbumSubsectionQueryResult(r3, r0)
            return
        L34:
            r0 = 27
            r4.pageContentType = r0
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r4.queryHelper
            if (r0 == 0) goto L42
            long r1 = r4.pidToDetail
            zh.m r3 = r0.getSeasonEpisodes(r1)
        L42:
            com.apple.android.music.library.LibraryDetailsViewModel$a r0 = new com.apple.android.music.library.LibraryDetailsViewModel$a
            r0.<init>()
            long r1 = r4.pidToDetail
            r0.f43667a = r1
            java.lang.String r1 = r4.librarySearchAdamId
            r0.f43668b = r1
            r4.subscribeAndHandleAlbumSubsectionQueryResult(r3, r0)
            return
        L53:
            r4.pageContentType = r2
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r4.queryHelper
            if (r0 == 0) goto L5f
            long r1 = r4.pidToDetail
            zh.m r3 = r0.getGenreAlbums(r1)
        L5f:
            com.apple.android.music.library.LibraryDetailsViewModel$a r0 = new com.apple.android.music.library.LibraryDetailsViewModel$a
            r0.<init>()
            r4.subscribeAndHandleAlbumSubsectionQueryResult(r3, r0)
            return
        L68:
            r4.pageContentType = r2
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r4.queryHelper
            if (r0 == 0) goto L74
            long r1 = r4.pidToDetail
            zh.m r3 = r0.getComposerAlbums(r1)
        L74:
            com.apple.android.music.library.LibraryDetailsViewModel$a r0 = new com.apple.android.music.library.LibraryDetailsViewModel$a
            r0.<init>()
            r4.subscribeAndHandleAlbumSubsectionQueryResult(r3, r0)
            return
        L7d:
            r4.pageContentType = r2
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r4.queryHelper
            if (r0 == 0) goto L89
            long r1 = r4.pidToDetail
            zh.m r3 = r0.getArtistAlbums(r1)
        L89:
            com.apple.android.music.library.LibraryDetailsViewModel$a r0 = new com.apple.android.music.library.LibraryDetailsViewModel$a
            r0.<init>()
            long r1 = r4.pidToDetail
            r0.f43667a = r1
            java.lang.String r1 = r4.librarySearchAdamId
            r0.f43668b = r1
            r4.subscribeAndHandleAlbumSubsectionQueryResult(r3, r0)
            return
    }

    private final void setupAlbumsDetailsPageForTypeWithSearchFilter() {
            r6 = this;
            int r0 = r6.sectionToDetail
            r1 = 6
            r2 = 3
            r3 = 0
            if (r0 == r1) goto L6e
            r1 = 7
            if (r0 == r1) goto L58
            r1 = 8
            if (r0 == r1) goto L42
            r1 = 26
            if (r0 == r1) goto L2a
            r2 = 33
            if (r0 == r2) goto L18
            r2 = r3
            goto L7f
        L18:
            r6.pageContentType = r1
            long r0 = r6.pidToDetail
            M6.d r0 = F9.o.h(r2, r0)
            com.apple.android.music.library.model.LibraryQueryHelper r1 = r6.queryHelper
            if (r1 == 0) goto L28
            N6.g r3 = r1.getShowSeasonsParams()
        L28:
            r2 = r0
            goto L7f
        L2a:
            r0 = 27
            r6.pageContentType = r0
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            M6.d$b r1 = M6.d.b.ID_TYPE_PID
            long r4 = r6.pidToDetail
            M6.d r2 = new M6.d
            r2.<init>(r0, r1, r4)
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r6.queryHelper
            if (r0 == 0) goto L7f
            N6.g r3 = r0.getSeasonEpisodesParams()
            goto L7f
        L42:
            r6.pageContentType = r2
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeGenre
            M6.d$b r1 = M6.d.b.ID_TYPE_PID
            long r4 = r6.pidToDetail
            M6.d r2 = new M6.d
            r2.<init>(r0, r1, r4)
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r6.queryHelper
            if (r0 == 0) goto L7f
            N6.g r3 = r0.getGenreAlbumsParams()
            goto L7f
        L58:
            r6.pageContentType = r2
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeComposer
            M6.d$b r1 = M6.d.b.ID_TYPE_PID
            long r4 = r6.pidToDetail
            M6.d r2 = new M6.d
            r2.<init>(r0, r1, r4)
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r6.queryHelper
            if (r0 == 0) goto L7f
            N6.g r3 = r0.getComposerAlbumsParams()
            goto L7f
        L6e:
            r6.pageContentType = r2
            long r4 = r6.pidToDetail
            M6.d r0 = F9.o.h(r1, r4)
            com.apple.android.music.library.model.LibraryQueryHelper r1 = r6.queryHelper
            if (r1 == 0) goto L28
            N6.g r3 = r1.getArtistAlbumsParams()
            goto L28
        L7f:
            java.util.Objects.toString(r3)
            java.util.Objects.toString(r2)
            if (r3 == 0) goto La2
            N6.g r0 = r6.getSearchMediaParams()
            N6.g$a r1 = r6.getSearchDownloadState(r3)
            r0.b(r1)
            r0.h(r2)
            java.lang.String r1 = r6.searchWordFilter
            if (r1 == 0) goto La2
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r6 = r6.searchSession
            if (r6 == 0) goto La2
            com.apple.android.medialibrary.library.MediaLibrary$e r2 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            r6.searchLibrary(r1, r0, r2)
        La2:
            return
    }

    private final int setupDetailPage(com.apple.android.music.library.model.LibrarySections r1) {
            r0 = this;
            int[] r0 = com.apple.android.music.library.LibraryDetailsViewModel.c.f43669a
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 4
            switch(r0) {
                case 1: goto L1d;
                case 2: goto L1d;
                case 3: goto L1b;
                case 4: goto L19;
                case 5: goto L17;
                case 6: goto L15;
                case 7: goto L12;
                case 8: goto L10;
                case 9: goto Le;
                default: goto Lc;
            }
        Lc:
            r0 = 0
            return r0
        Le:
            r0 = 7
            return r0
        L10:
            r0 = 5
            return r0
        L12:
            r0 = 8
            return r0
        L15:
            r0 = 2
            return r0
        L17:
            r0 = 1
            return r0
        L19:
            r0 = 6
            return r0
        L1b:
            r0 = 3
            return r0
        L1d:
            return r1
    }

    private final java.lang.Object setupDetailPage(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r9 = this;
            java.lang.String r0 = r9.getSearchWordFilter()
            r1 = 0
            if (r0 == 0) goto L10
            java.lang.CharSequence r0 = Gj.A.k0(r0)
            java.lang.String r0 = r0.toString()
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 == 0) goto L20
            boolean r0 = Gj.A.Q(r0)
            if (r0 == 0) goto L1a
            goto L20
        L1a:
            r9.setupDetailPageWithSearchFilter()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L20:
            java.lang.String r0 = com.apple.android.music.library.LibraryDetailsViewModel.TAG
            com.apple.android.music.library.model.LibrarySections r2 = r9.detailTypeSection
            r9.isAddMusicToPlaylistMode()
            java.util.Objects.toString(r2)
            boolean r2 = r9.isShowAlbumsListForContentType
            if (r2 == 0) goto L32
            r9.setupAlbumsDetailsPageForType()
            goto L5c
        L32:
            com.apple.android.music.library.model.LibrarySections r2 = r9.detailTypeSection
            if (r2 != 0) goto L38
            r2 = -1
            goto L40
        L38:
            int[] r3 = com.apple.android.music.library.LibraryDetailsViewModel.c.f43669a
            int r2 = r2.ordinal()
            r2 = r3[r2]
        L40:
            r3 = 1
            r4 = 4
            switch(r2) {
                case 1: goto L14b;
                case 2: goto L100;
                case 3: goto Le9;
                case 4: goto Ld2;
                case 5: goto Lbc;
                case 6: goto La5;
                case 7: goto L8d;
                case 8: goto L76;
                case 9: goto L5f;
                default: goto L45;
            }
        L45:
            com.apple.android.music.library.model.LibrarySections r9 = r9.detailTypeSection
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r1 = "setupDetailPage: err not implemented "
            r10.<init>(r1)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            int r9 = android.util.Log.e(r0, r9)
            Nj.K.c(r9)
        L5c:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L5f:
            r0 = 7
            r9.pageContentType = r0
            com.apple.android.music.library.model.LibraryQueryHelper r2 = r9.queryHelper
            if (r2 == 0) goto L6a
            zh.m r1 = r2.getLibraryComposers()
        L6a:
            java.lang.Object r9 = r9.subscribeAndHandleQueryResult(r1, r0, r10)
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            if (r9 != r10) goto L73
            return r9
        L73:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L76:
            r0 = 5
            r9.pageContentType = r0
            com.apple.android.music.library.model.LibraryQueryHelper r2 = r9.queryHelper
            if (r2 == 0) goto L81
            zh.m r1 = r2.getLibraryCompilations()
        L81:
            java.lang.Object r9 = r9.subscribeAndHandleQueryResult(r1, r0, r10)
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            if (r9 != r10) goto L8a
            return r9
        L8a:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L8d:
            r0 = 8
            r9.pageContentType = r0
            com.apple.android.music.library.model.LibraryQueryHelper r2 = r9.queryHelper
            if (r2 == 0) goto L99
            zh.m r1 = r2.getLibraryGenres()
        L99:
            java.lang.Object r9 = r9.subscribeAndHandleQueryResult(r1, r0, r10)
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            if (r9 != r10) goto La2
            return r9
        La2:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        La5:
            r0 = 2
            r9.pageContentType = r0
            com.apple.android.music.library.model.LibraryQueryHelper r2 = r9.queryHelper
            if (r2 == 0) goto Lb0
            zh.m r1 = r2.getLibraryMusicVideos()
        Lb0:
            java.lang.Object r9 = r9.subscribeAndHandleQueryResult(r1, r0, r10)
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            if (r9 != r10) goto Lb9
            return r9
        Lb9:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lbc:
            r9.pageContentType = r3
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r9.queryHelper
            if (r0 == 0) goto Lc6
            zh.m r1 = r0.getLibrarySongs()
        Lc6:
            java.lang.Object r9 = r9.subscribeAndHandleQueryResult(r1, r3, r10)
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            if (r9 != r10) goto Lcf
            return r9
        Lcf:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Ld2:
            r0 = 6
            r9.pageContentType = r0
            com.apple.android.music.library.model.LibraryQueryHelper r2 = r9.queryHelper
            if (r2 == 0) goto Ldd
            zh.m r1 = r2.getLibraryArtists()
        Ldd:
            java.lang.Object r9 = r9.subscribeAndHandleQueryResult(r1, r0, r10)
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            if (r9 != r10) goto Le6
            return r9
        Le6:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Le9:
            r0 = 3
            r9.pageContentType = r0
            com.apple.android.music.library.model.LibraryQueryHelper r2 = r9.queryHelper
            if (r2 == 0) goto Lf4
            zh.m r1 = r2.getLibraryAlbums()
        Lf4:
            java.lang.Object r9 = r9.subscribeAndHandleQueryResult(r1, r0, r10)
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            if (r9 != r10) goto Lfd
            return r9
        Lfd:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L100:
            r9.pageContentType = r4
            boolean r0 = r9.isAddItemToPlaylistMode
            if (r0 == 0) goto L12d
            long r5 = r9.parentPidForNewPlaylists
            com.apple.android.music.library.model.LibraryQueryHelper r0 = new com.apple.android.music.library.model.LibraryQueryHelper
            r2 = 0
            r0.<init>(r2)
            r9.queryHelper = r0
            long r7 = r9.parentPidForNewPlaylists
            zh.m r2 = r0.getLibraryRecentPlaylists(r7, r3)
            if (r2 == 0) goto L121
            com.apple.android.music.library.LibraryDetailsViewModel$j r1 = new com.apple.android.music.library.LibraryDetailsViewModel$j
            r1.<init>(r9, r0, r5)
            Mh.i r1 = r2.f(r1)
        L121:
            java.lang.Object r9 = r9.subscribeAndHandleQueryResult(r1, r4, r10)
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            if (r9 != r10) goto L12a
            return r9
        L12a:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L12d:
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r9.queryHelper
            if (r0 == 0) goto L13f
            long r2 = r9.parentPidForNewPlaylists
            java.util.List r1 = Bd.c.l(r1)
            boolean r5 = r9.isAddMusicToPlaylistMode()
            zh.m r1 = r0.getLibraryPlaylists(r2, r1, r5)
        L13f:
            java.lang.Object r9 = r9.subscribeAndHandleQueryResult(r1, r4, r10)
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            if (r9 != r10) goto L148
            return r9
        L148:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L14b:
            r9.pageContentType = r4
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r9.queryHelper
            if (r0 == 0) goto L157
            long r2 = r9.parentPidForNewPlaylists
            zh.m r1 = r0.getLibraryMadeForYou(r2, r1)
        L157:
            java.lang.Object r9 = r9.subscribeAndHandleQueryResult(r1, r4, r10)
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            if (r9 != r10) goto L160
            return r9
        L160:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }

    private final void setupDetailPageWithSearchFilter() {
            r6 = this;
            boolean r0 = r6.isShowAlbumsListForContentType
            if (r0 == 0) goto L8
            r6.setupAlbumsDetailsPageForTypeWithSearchFilter()
            return
        L8:
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown
            com.apple.android.music.library.model.LibrarySections r1 = r6.detailTypeSection
            r2 = -1
            if (r1 != 0) goto L11
            r1 = r2
            goto L19
        L11:
            int[] r3 = com.apple.android.music.library.LibraryDetailsViewModel.c.f43669a
            int r1 = r1.ordinal()
            r1 = r3[r1]
        L19:
            r3 = 0
            switch(r1) {
                case 1: goto L9d;
                case 2: goto L73;
                case 3: goto L68;
                case 4: goto L5d;
                case 5: goto L52;
                case 6: goto L47;
                case 7: goto L3c;
                case 8: goto L30;
                case 9: goto L24;
                default: goto L1d;
            }
        L1d:
            com.apple.android.music.library.model.LibrarySections r1 = r6.detailTypeSection
            java.util.Objects.toString(r1)
            goto La9
        L24:
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r6.queryHelper
            if (r0 == 0) goto L2c
            N6.g r3 = r0.getLibraryComposersParams()
        L2c:
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeComposer
            goto La9
        L30:
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r6.queryHelper
            if (r0 == 0) goto L38
            N6.g r3 = r0.getLibraryCompilationsParams()
        L38:
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            goto La9
        L3c:
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r6.queryHelper
            if (r0 == 0) goto L44
            N6.g r3 = r0.getLibraryGenresParams()
        L44:
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeGenre
            goto La9
        L47:
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r6.queryHelper
            if (r0 == 0) goto L4f
            N6.g r3 = r0.getLibraryMusicVideosParams()
        L4f:
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            goto La9
        L52:
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r6.queryHelper
            if (r0 == 0) goto L5a
            N6.g r3 = r0.getLibrarySongsParams()
        L5a:
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            goto La9
        L5d:
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r6.queryHelper
            if (r0 == 0) goto L65
            N6.g r3 = r0.getLibraryArtistsParams()
        L65:
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist
            goto La9
        L68:
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r6.queryHelper
            if (r0 == 0) goto L70
            N6.g r3 = r0.getLibraryAlbumsParams()
        L70:
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            goto La9
        L73:
            boolean r0 = r6.isAddItemToPlaylistMode
            if (r0 == 0) goto L88
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r6.queryHelper
            if (r0 == 0) goto L9a
            long r3 = r6.parentPidForNewPlaylists
            N6.i$b r1 = N6.i.b.USER_CREATED_PLAYLISTS
            java.util.List r1 = Bd.c.l(r1)
            N6.g r3 = r0.getLibraryPlaylistsParams(r3, r1)
            goto L9a
        L88:
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r6.queryHelper
            if (r0 == 0) goto L9a
            long r4 = r6.parentPidForNewPlaylists
            java.util.List r1 = Bd.c.l(r3)
            boolean r3 = r6.isAddMusicToPlaylistMode()
            N6.g r3 = r0.getLibraryPlaylistsParams(r4, r1, r3)
        L9a:
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            goto La9
        L9d:
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r6.queryHelper
            if (r0 == 0) goto La7
            long r4 = r6.parentPidForNewPlaylists
            N6.g r3 = r0.getLibraryMadeForYouParams(r4, r3)
        La7:
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
        La9:
            if (r3 == 0) goto Le0
            N6.g r1 = r6.getSearchMediaParams()
            com.apple.android.music.library.model.LibrarySections r4 = r6.detailTypeSection
            if (r4 != 0) goto Lb4
            goto Lbc
        Lb4:
            int[] r2 = com.apple.android.music.library.LibraryDetailsViewModel.c.f43669a
            int r4 = r4.ordinal()
            r2 = r2[r4]
        Lbc:
            r4 = 1
            if (r2 == r4) goto Lc6
            r4 = 2
            if (r2 == r4) goto Lc6
            r4 = 6
            if (r2 == r4) goto Lc6
            goto Lc7
        Lc6:
            r1 = r3
        Lc7:
            N6.g$a r2 = r6.getSearchDownloadState(r3)
            r1.b(r2)
            boolean r2 = r3.e()
            r1.c(r2)
            java.lang.String r2 = r6.searchWordFilter
            if (r2 == 0) goto Le0
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r6 = r6.searchSession
            if (r6 == 0) goto Le0
            r6.searchLibrary(r2, r1, r0)
        Le0:
            return
    }

    private final void setupIndexListView(int r2) {
            r1 = this;
            r0 = 50
            if (r2 < r0) goto L9
            r2 = 1
            r1.enableDisableFastScroller(r2)
            return
        L9:
            r2 = 0
            r1.enableDisableFastScroller(r2)
            return
    }

    private final void setupResults(com.apple.android.medialibrary.results.l r1) {
            r0 = this;
            if (r1 == 0) goto La
            com.apple.android.music.medialibrary.a r0 = new com.apple.android.music.medialibrary.a
            r0.<init>()
            r1.addObserver(r0)
        La:
            return
    }

    private final boolean shouldLoadData() {
            r6 = this;
            java.lang.String r0 = r6.searchWordFilter
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Lc
            boolean r0 = Gj.A.Q(r0)
            if (r0 == 0) goto L10
        Lc:
            boolean r0 = r6.forceReloadData
            if (r0 == 0) goto L13
        L10:
            r6.forceReloadData = r2
            return r1
        L13:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r3 = -1
            if (r0 == 0) goto L22
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            long r4 = r0.q0()
            int r0 = (int) r4
            goto L23
        L22:
            r0 = r3
        L23:
            if (r0 != r3) goto L26
            goto L41
        L26:
            int r3 = r6.svQueryResultVersionNumber
            if (r3 == 0) goto L2e
            if (r3 == r0) goto L2e
            r0 = r1
            goto L2f
        L2e:
            r0 = r2
        L2f:
            if (r3 != 0) goto L33
            r3 = r1
            goto L34
        L33:
            r3 = r2
        L34:
            boolean r4 = r6.isLoadInProgress
            if (r4 != 0) goto L41
            if (r3 != 0) goto L3c
            if (r0 == 0) goto L41
        L3c:
            com.apple.android.music.library.model.LibrarySections r6 = r6.detailTypeSection
            if (r6 == 0) goto L41
            return r1
        L41:
            return r2
    }

    private final boolean shouldTurnOffFastScroller(int r1) {
            r0 = this;
            r0 = 2
            if (r1 == r0) goto L10
            r0 = 4
            if (r1 == r0) goto L10
            r0 = 8
            if (r1 == r0) goto L10
            r0 = 26
            if (r1 == r0) goto L10
            r0 = 0
            return r0
        L10:
            r0 = 1
            return r0
    }

    private final void showCombinedResultForArtist(com.apple.android.medialibrary.results.l r6, com.apple.android.music.library.LibraryDetailsViewModel.a r7, boolean r8) {
            r5 = this;
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r5.queryHelper
            r1 = 0
            if (r0 == 0) goto Ld
            long r2 = r7.f43667a
            r4 = 1
            zh.m r0 = r0.getMusicVideosForArtist(r2, r4)
            goto Le
        Ld:
            r0 = r1
        Le:
            if (r0 == 0) goto L2a
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            com.apple.android.music.library.LibraryDetailsViewModel$k r1 = new com.apple.android.music.library.LibraryDetailsViewModel$k
            r1.<init>(r5, r8, r7, r6)
            com.apple.android.music.common.D0 r6 = new com.apple.android.music.common.D0
            r6.<init>()
            com.apple.android.music.common.D0$a r6 = r6.a()
            Hh.f r1 = r0.j(r1, r6)
        L2a:
            if (r1 == 0) goto L31
            Ah.a r5 = r5.compositeDisposable
            r5.c(r1)
        L31:
            return
    }

    private final void showContent() {
            r2 = this;
            boolean r0 = r2.isDownloadedMusicMode
            if (r0 != 0) goto Lb
            boolean r1 = r2.isHasConnectivity
            if (r1 != 0) goto L9
            goto Lb
        L9:
            r1 = 0
            goto Lc
        Lb:
            r1 = 1
        Lc:
            r2.isDisableNonOfflineContent = r1
            com.apple.android.music.library.model.LibraryQueryHelper r1 = new com.apple.android.music.library.model.LibraryQueryHelper
            r1.<init>(r0)
            r2.queryHelper = r1
            com.apple.android.music.library.model.LibraryState r0 = r2.getCurrentLibraryState()
            r1.setCurrentLibraryState(r0)
            r2.loadData()
            r2.setRefreshLayoutState()
            return
    }

    private final void showProgressLoader(java.lang.String r3) {
            r2 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r2.playlistLoaderLiveData
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.postValue(r1)
            androidx.lifecycle.MutableLiveData<java.lang.String> r2 = r2.playlistLoaderTextLiveData
            r2.postValue(r3)
            return
    }

    private final void subscribeAndHandleAlbumSubsectionQueryResult(p522zh.m<com.apple.android.medialibrary.results.l> r3, com.apple.android.music.library.LibraryDetailsViewModel.a r4) {
            r2 = this;
            if (r3 == 0) goto L24
            zh.l r0 = p502yh.a.a()
            Mh.m r3 = r3.i(r0)
            com.apple.android.music.common.D0 r0 = new com.apple.android.music.common.D0
            r0.<init>()
            com.apple.android.music.common.D0$a r0 = r0.a()
            Mh.e r1 = new Mh.e
            r1.<init>(r3, r0)
            com.apple.android.music.library.LibraryDetailsViewModel$n r3 = new com.apple.android.music.library.LibraryDetailsViewModel$n
            r3.<init>(r2, r4)
            Fh.a$j r4 = Fh.a.f4432e
            Hh.f r3 = r1.j(r3, r4)
            goto L25
        L24:
            r3 = 0
        L25:
            if (r3 == 0) goto L2c
            Ah.a r2 = r2.compositeDisposable
            r2.c(r3)
        L2c:
            return
    }

    private final java.lang.Object subscribeAndHandleQueryResult(p522zh.m<com.apple.android.medialibrary.results.l> r5, int r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.library.LibraryDetailsViewModel.o
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.library.LibraryDetailsViewModel$o r0 = (com.apple.android.music.library.LibraryDetailsViewModel.o) r0
            int r1 = r0.f43701e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f43701e = r1
            goto L18
        L13:
            com.apple.android.music.library.LibraryDetailsViewModel$o r0 = new com.apple.android.music.library.LibraryDetailsViewModel$o
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f43699c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f43701e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            int r6 = r0.f43698b
            com.apple.android.music.library.LibraryDetailsViewModel r4 = r0.f43697a
            p020ai.r.b(r7)
            goto L45
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r7)
            if (r5 == 0) goto L4d
            r0.f43697a = r4
            r0.f43698b = r6
            r0.f43701e = r3
            java.lang.Object r7 = com.apple.android.music.utils.P0.a(r5, r0)
            if (r7 != r1) goto L45
            return r1
        L45:
            com.apple.android.medialibrary.results.l r7 = (com.apple.android.medialibrary.results.l) r7
            r7.getItemCount()
            r4.onQueryResult(r7, r6)
        L4d:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    private final void updateDataSourceCurrentPlayingItem(p120f9.b r4) {
            r3 = this;
            java.util.concurrent.atomic.AtomicReference<kotlin.Pair<java.lang.Long, java.lang.String>> r0 = r3.reportedPlayingTrack
            java.lang.Object r0 = r0.get()
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 != 0) goto L1c
            long r0 = r3.getCurrentPlaybackPersistentId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = r3.getCurrentPlaybackId()
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r1)
            r0 = r2
        L1c:
            java.lang.Object r1 = r0.component1()
            java.lang.Number r1 = (java.lang.Number) r1
            long r1 = r1.longValue()
            java.lang.Object r0 = r0.component2()
            java.lang.String r0 = (java.lang.String) r0
            if (r4 == 0) goto L30
            r4.f58011H = r1
        L30:
            if (r4 == 0) goto L34
            r4.f58012L = r0
        L34:
            if (r4 == 0) goto L47
            int r0 = r3.getCurrentPlaybackState()
            r1 = 1
            if (r0 == r1) goto L45
            int r3 = r3.getCurrentPlaybackState()
            if (r3 != 0) goto L44
            goto L45
        L44:
            r1 = 0
        L45:
            r4.f58013M = r1
        L47:
            return
    }

    private final void updateStructureController(com.apple.android.medialibrary.results.l r1, int r2, java.lang.String r3, long r4, java.lang.String r6) {
            r0 = this;
            f9.b r2 = r0.createDataSource(r1, r2, r3, r4, r6)
            r0.updateStructureController(r2, r1)
            r2 = 0
            if (r1 == 0) goto Lf
            int r3 = r1.l()
            goto L10
        Lf:
            r3 = r2
        L10:
            r0.svQueryResultVersionNumber = r3
            if (r1 == 0) goto L18
            int r2 = r1.k()
        L18:
            r0.downloadsSvQueryResultVersionNumber = r2
            return
    }

    private final void updateStructureController(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1, int r2, java.lang.String r3, long r4, java.lang.String r6) {
            r0 = this;
            f9.b r2 = r0.createDataSource(r1, r2, r3, r4, r6)
            r0.updateStructureController(r2, r1)
            return
    }

    private final void updateStructureController(p120f9.b r1, com.apple.android.medialibrary.results.l r2) {
            r0 = this;
            r0.setupResults(r2)
            r2 = 0
            r0.isLoadInProgress = r2
            r0.invalidateStructureController(r1)
            return
    }

    private final void updateStructureController(p120f9.b r1, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r2) {
            r0 = this;
            r2 = 0
            r0.isLoadInProgress = r2
            r0.invalidateStructureController(r1)
            return
    }

    public static /* synthetic */ void updateStructureController$default(com.apple.android.music.library.LibraryDetailsViewModel r1, com.apple.android.medialibrary.results.l r2, int r3, java.lang.String r4, long r5, java.lang.String r7, int r8, java.lang.Object r9) {
            r9 = r8 & 4
            r0 = 0
            if (r9 == 0) goto L6
            r4 = r0
        L6:
            r9 = r8 & 8
            if (r9 == 0) goto Lc
            r5 = 0
        Lc:
            r8 = r8 & 16
            if (r8 == 0) goto L11
            r7 = r0
        L11:
            r1.updateStructureController(r2, r3, r4, r5, r7)
            return
    }

    public static /* synthetic */ void updateStructureController$default(com.apple.android.music.library.LibraryDetailsViewModel r1, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r2, int r3, java.lang.String r4, long r5, java.lang.String r7, int r8, java.lang.Object r9) {
            r9 = r8 & 4
            r0 = 0
            if (r9 == 0) goto L6
            r4 = r0
        L6:
            r9 = r8 & 8
            if (r9 == 0) goto Lc
            r5 = 0
        Lc:
            r8 = r8 & 16
            if (r8 == 0) goto L11
            r7 = r0
        L11:
            r1.updateStructureController(r2, r3, r4, r5, r7)
            return
    }

    public final void favoriteArtist() {
            r4 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r4.detailPageArtist
            r1 = 0
            if (r0 == 0) goto L9
            com.apple.android.music.model.CollectionItemView r1 = r0.toCollectionItemView(r1)
        L9:
            if (r1 == 0) goto L26
            com.apple.android.music.model.BaseContentItem r1 = (com.apple.android.music.model.BaseContentItem) r1
            r0 = 2
            com.apple.android.medialibrary.library.MediaLibrary$f r2 = com.apple.android.medialibrary.library.MediaLibrary.f.a(r0)
            r3 = 1
            F9.o.v(r1, r2, r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r4.detailPageArtist
            if (r1 == 0) goto L23
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            if (r1 == 0) goto L23
            r1.setLikeState(r0)
        L23:
            r4.invalidateOptionsMenu()
        L26:
            return
    }

    public final int getAdapterPosition() {
            r0 = this;
            int r0 = r0.adapterPosition
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getArtistWithNoContentLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.artistWithNoContentLiveData
            return r0
    }

    public final int getArtworkBgColor() {
            r0 = this;
            int r0 = r0.artworkBgColor
            return r0
    }

    public final java.lang.String getArtworkUrl() {
            r0 = this;
            java.lang.String r0 = r0.artworkUrl
            return r0
    }

    public final android.content.Context getContext() {
            r0 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getDetailPageArtist() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.detailPageArtist
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getDisableArtistDetailPageHeaderLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.disableArtistDetailPageHeaderLiveData
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getDismissFragmentLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.dismissFragmentLiveData
            return r0
    }

    public final int getDownloadsSvQueryResultVersionNumber() {
            r0 = this;
            int r0 = r0.downloadsSvQueryResultVersionNumber
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.String> getErrorDescriptionLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.errorDescriptionLiveData
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getErrorPageButtonVisible() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.errorPageButtonVisible
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.String> getErrorTitleLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.errorTitleLiveData
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getFastScrollerVisibleLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.fastScrollerVisibleLiveData
            return r0
    }

    public final F9.a getFilterByEntity() {
            r0 = this;
            F9.a r0 = r0.filterByEntity
            return r0
    }

    public final boolean getForceReloadData() {
            r0 = this;
            boolean r0 = r0.forceReloadData
            return r0
    }

    public final int getIndex(long r2) {
            r1 = this;
            com.apple.android.medialibrary.results.l r1 = r1.songsSearchQueryResultsIndices
            r0 = -1
            if (r1 == 0) goto Lc
            if (r1 == 0) goto Lc
            int r1 = r1.c(r2)
            return r1
        Lc:
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Integer> getInvalidateOptionMenuLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.invalidateOptionMenuLiveData
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<p120f9.b>> getLibraryResponse() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<f9.b>> r0 = r0.libraryResponse
            return r0
    }

    public final java.lang.String getLibrarySearchAdamId() {
            r0 = this;
            java.lang.String r0 = r0.librarySearchAdamId
            return r0
    }

    public final int getPageContentType() {
            r0 = this;
            int r0 = r0.pageContentType
            return r0
    }

    public final java.lang.String getPageTitle() {
            r0 = this;
            java.lang.String r0 = r0.pageTitle
            return r0
    }

    public final N6.g getParams() {
            r3 = this;
            com.apple.android.music.library.model.LibraryQueryHelper r0 = new com.apple.android.music.library.model.LibraryQueryHelper
            r1 = 0
            r0.<init>(r1)
            r3.queryHelper = r0
            N6.i$a r0 = new N6.i$a
            r0.<init>()
            com.apple.android.music.library.model.LibraryQueryHelper r2 = r3.queryHelper
            if (r2 == 0) goto L14
            r2.setOfflineFilterParam(r0)
        L14:
            boolean r2 = r3.isDownloadedMusicMode
            if (r2 == 0) goto L1a
            r0.f13181f = r1
        L1a:
            long r1 = r3.parentPidForNewPlaylists
            r0.f13194m = r1
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            N6.l r3 = com.apple.android.music.library.model.LibraryQueryHelper.getLibrarySectionSortDescriptor(r3)
            r0.f13176a = r3
            N6.g r3 = r0.a()
            return r3
    }

    public final long getParentPidForNewPlaylists() {
            r2 = this;
            long r0 = r2.parentPidForNewPlaylists
            return r0
    }

    public final long getPidToDetail() {
            r2 = this;
            long r0 = r2.pidToDetail
            return r0
    }

    public final int getPlaybackFilterContentType() {
            r0 = this;
            int r0 = r0.playbackFilterContentType
            return r0
    }

    public final long getPlaybackFilterId() {
            r2 = this;
            long r0 = r2.playbackFilterId
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.String> getPlaylistErrorButtonLabelLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.playlistErrorButtonLabelLiveData
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getPlaylistLoaderLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.playlistLoaderLiveData
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.String> getPlaylistLoaderTextLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.playlistLoaderTextLiveData
            return r0
    }

    public final int getPlaylistTrackCount() {
            r0 = this;
            int r0 = r0.playlistTrackCount
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getPlaylistsLoaderVisibleLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.playlistsLoaderVisibleLiveData
            return r0
    }

    public final p120f9.b getPreviousDataSource() {
            r0 = this;
            f9.b r0 = r0.previousDataSource
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getRefreshLayoutEnabledLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.refreshLayoutEnabledLiveData
            return r0
    }

    public final android.content.res.Resources getResources() {
            r1 = this;
            android.content.Context r1 = r1.getContext()
            android.content.res.Resources r1 = r1.getResources()
            java.lang.String r0 = "getResources(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel.d>> getSearchResultsPageLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel$d>> r0 = r0.pageResultsLiveData
            return r0
    }

    public final java.lang.String getSearchViewContentDescription() {
            r2 = this;
            int r0 = r2.pageContentType
            r1 = 46
            if (r0 == r1) goto L51
            switch(r0) {
                case 1: goto L49;
                case 2: goto L41;
                case 3: goto L39;
                case 4: goto L31;
                case 5: goto L29;
                case 6: goto L21;
                case 7: goto L19;
                case 8: goto L11;
                default: goto L9;
            }
        L9:
            r0 = 2132019406(0x7f1408ce, float:1.9677146E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L11:
            r0 = 2132018712(0x7f140618, float:1.9675738E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L19:
            r0 = 2132018711(0x7f140617, float:1.9675736E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L21:
            r0 = 2132018709(0x7f140615, float:1.9675732E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L29:
            r0 = 2132018710(0x7f140616, float:1.9675734E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L31:
            r0 = 2132018715(0x7f14061b, float:1.9675744E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L39:
            r0 = 2132018708(0x7f140614, float:1.967573E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L41:
            r0 = 2132018714(0x7f14061a, float:1.9675742E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L49:
            r0 = 2132018716(0x7f14061c, float:1.9675747E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L51:
            r0 = 2132018713(0x7f140619, float:1.967574E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
    }

    public final java.lang.String getSearchViewQueryHint() {
            r2 = this;
            int r0 = r2.pageContentType
            r1 = 46
            if (r0 == r1) goto L51
            switch(r0) {
                case 1: goto L49;
                case 2: goto L41;
                case 3: goto L39;
                case 4: goto L31;
                case 5: goto L29;
                case 6: goto L21;
                case 7: goto L19;
                case 8: goto L11;
                default: goto L9;
            }
        L9:
            r0 = 2132019406(0x7f1408ce, float:1.9677146E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L11:
            r0 = 2132018712(0x7f140618, float:1.9675738E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L19:
            r0 = 2132018711(0x7f140617, float:1.9675736E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L21:
            r0 = 2132018709(0x7f140615, float:1.9675732E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L29:
            r0 = 2132018710(0x7f140616, float:1.9675734E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L31:
            r0 = 2132018715(0x7f14061b, float:1.9675744E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L39:
            r0 = 2132018708(0x7f140614, float:1.967573E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L41:
            r0 = 2132018714(0x7f14061a, float:1.9675742E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L49:
            r0 = 2132018716(0x7f14061c, float:1.9675747E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L51:
            r0 = 2132018713(0x7f140619, float:1.967574E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
    }

    public final com.apple.android.music.model.CollectionItemView getSeeMoreCollectionItemView() {
            r2 = this;
            com.apple.android.music.model.CollectionItemView r0 = r2.seeMoreCollectionItemView
            if (r0 != 0) goto Ld
            java.lang.String r0 = r2.seeMoreTitle
            com.apple.android.music.library.LibraryDetailsViewModel$d r1 = new com.apple.android.music.library.LibraryDetailsViewModel$d
            r1.<init>(r2, r0)
            r2.seeMoreCollectionItemView = r1
        Ld:
            com.apple.android.music.model.CollectionItemView r2 = r2.seeMoreCollectionItemView
            return r2
    }

    public final java.lang.String getString(int r1) {
            r0 = this;
            android.content.Context r0 = r0.getContext()
            java.lang.String r0 = r0.getString(r1)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }

    public final java.lang.String getString(int r2, java.lang.Object... r3) {
            r1 = this;
            java.lang.String r0 = "args"
            kotlin.jvm.internal.l.g(r3, r0)
            android.content.Context r1 = r1.getContext()
            int r0 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r0)
            java.lang.String r1 = r1.getString(r2, r3)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }

    public final int getSvQueryResultVersionNumber() {
            r0 = this;
            int r0 = r0.svQueryResultVersionNumber
            return r0
    }

    public final void init(android.os.Bundle r9) {
            r8 = this;
            java.lang.String r0 = "args"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "intent_key_is_playlist_folder"
            r1 = 0
            boolean r0 = r9.getBoolean(r0, r1)
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.ALBUMS
            int r3 = r2.getPosition()
            java.lang.String r4 = "intent_key_library_detail_pagetype_position"
            int r3 = r9.getInt(r4, r3)
            gc.d r4 = p144gc.d.d()
            android.content.Context r5 = r8.getContext()
            r4.getClass()
            boolean r4 = p144gc.d.f(r5)
            r8.isHasConnectivity = r4
            boolean r4 = r8.isLibraryDownloadedMusicMode()
            if (r4 == 0) goto L39
            java.lang.String r4 = "intent_key_ignore_downloadd_mode"
            boolean r4 = r9.getBoolean(r4, r1)
            if (r4 != 0) goto L39
            r4 = 1
            goto L3a
        L39:
            r4 = r1
        L3a:
            r8.isDownloadedMusicMode = r4
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.getItemAtPosition(r3)
            r8.setDetailTypeSection(r3)
            kotlin.jvm.internal.l.d(r3)
            int r3 = r8.setupDetailPage(r3)
            r8.pageContentType = r3
            java.lang.String r3 = "intent_key_show_albums_for_type"
            int r4 = r9.getInt(r3, r1)
            r8.sectionToDetail = r4
            r5 = 33
            if (r4 == r5) goto L6e
            switch(r4) {
                case 2: goto L6b;
                case 3: goto L5b;
                case 4: goto L68;
                case 5: goto L65;
                case 6: goto L62;
                case 7: goto L5f;
                case 8: goto L5c;
                default: goto L5b;
            }
        L5b:
            goto L70
        L5c:
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.GENRES
            goto L70
        L5f:
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.COMPOSERS
            goto L70
        L62:
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            goto L70
        L65:
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.COMPILATIONS
            goto L70
        L68:
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            goto L70
        L6b:
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS
            goto L70
        L6e:
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.SHOWS
        L70:
            r8.librarySectionToShowAlbumSubSection = r2
            java.lang.String r2 = "intent_key_show_albums"
            boolean r2 = r9.getBoolean(r2, r1)
            r8.isShowAlbumsListForContentType = r2
            java.lang.String r2 = "intent_key_add_item_to_playlist"
            boolean r2 = r9.containsKey(r2)
            r8.isAddItemToPlaylistMode = r2
            java.lang.String r2 = "intent_key_library_detail_title"
            java.lang.String r2 = r9.getString(r2)
            r8.pageTitle = r2
            java.lang.String r2 = "intent_key_library_see_more_title"
            java.lang.String r2 = r9.getString(r2)
            r8.seeMoreTitle = r2
            java.lang.String r2 = "intent_key_new_playlist_parent_pid"
            r4 = 0
            long r6 = r9.getLong(r2, r4)
            r8.parentPidForNewPlaylists = r6
            java.lang.String r2 = "medialibrary_pid"
            if (r0 == 0) goto La6
            long r6 = r9.getLong(r2, r4)
            r8.parentPidForNewPlaylists = r6
        La6:
            java.lang.String r0 = "adamId"
            java.lang.String r0 = r9.getString(r0)
            r8.librarySearchAdamId = r0
            java.lang.String r0 = "num"
            int r6 = r8.adapterPosition
            int r0 = r9.getInt(r0, r6)
            r8.adapterPosition = r0
            long r6 = r9.getLong(r2, r4)
            r8.pidToDetail = r6
            int r0 = r9.getInt(r3, r1)
            r8.playbackFilterContentType = r0
            long r2 = r9.getLong(r2, r4)
            r8.playbackFilterId = r2
            java.lang.String r0 = "intent_key_filter_by_entity"
            android.os.Parcelable r0 = r9.getParcelable(r0)
            F9.a r0 = (F9.a) r0
            r8.filterByEntity = r0
            java.lang.String r0 = "intent_key_playlist_track_count"
            int r0 = r9.getInt(r0, r1)
            r8.playlistTrackCount = r0
            java.lang.String r0 = "artwork_url"
            java.lang.String r0 = r9.getString(r0)
            r8.artworkUrl = r0
            java.lang.String r0 = "artwork_background_color"
            int r9 = r9.getInt(r0)
            r8.artworkBgColor = r9
            r8.createSearchSession()
            r8.registerLibrarySectionSearchResultsListener()
            return
    }

    public final void invalidateOptionsMenu() {
            r4 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r4 = r4.invalidateOptionMenuLiveData
            java.lang.Object r0 = r4.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r1 = 1
            if (r0 == 0) goto L1d
            int r0 = r0.intValue()
            int r0 = r0 + r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r0 = r0 % r1
            r2 = r0 ^ r1
            int r3 = -r0
            r3 = r3 | r0
            r2 = r2 & r3
            int r2 = r2 >> 31
            r1 = r1 & r2
            int r1 = r1 + r0
        L1d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r4, r0)
            return
    }

    public final boolean isAddItemToPlaylistMode() {
            r0 = this;
            boolean r0 = r0.isAddItemToPlaylistMode
            return r0
    }

    public final boolean isAddMusicToPlaylistMode() {
            r0 = this;
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r0 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r0)
            boolean r0 = r0.isAddMusicMode()
            return r0
    }

    public final boolean isDisableNonOfflineContent() {
            r0 = this;
            boolean r0 = r0.isDisableNonOfflineContent
            return r0
    }

    public final boolean isDownloadedMusicMode() {
            r0 = this;
            boolean r0 = r0.isDownloadedMusicMode
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> isErrorLayoutVisibleLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.isErrorLayoutVisibleLiveData
            return r0
    }

    public final boolean isFastScrollerEnabled() {
            r0 = this;
            boolean r0 = r0.isFastScrollerEnabled
            return r0
    }

    public final boolean isFavoritedArtist() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.detailPageArtist
            if (r0 == 0) goto L9
            boolean r0 = r0.isFavorite()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final boolean isHasConnectivity() {
            r0 = this;
            boolean r0 = r0.isHasConnectivity
            return r0
    }

    public final boolean isHasMixedContentTypes() {
            r0 = this;
            boolean r0 = r0.isHasMixedContentTypes
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> isRefreshingLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.isRefreshingLiveData
            return r0
    }

    public final boolean isShowSearchViewInList() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean isSubHeaderPosition(int r2) {
            r1 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<f9.b>> r1 = r1.libraryResponse
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.T0 r1 = (com.apple.android.music.common.T0) r1
            r0 = 0
            if (r1 == 0) goto L19
            T r1 = r1.f40704c
            f9.b r1 = (p120f9.b) r1
            if (r1 == 0) goto L19
            boolean r1 = r1.t(r2)
            r2 = 1
            if (r1 != r2) goto L19
            return r2
        L19:
            return r0
    }

    public final void loadData() {
            r4 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r2 = r4.loadDataErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.library.LibraryDetailsViewModel$f r2 = new com.apple.android.music.library.LibraryDetailsViewModel$f
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
            r3 = this;
            super.onCleared()
            Ah.a r0 = r3.compositeDisposable
            r0.d()
            Ah.a r0 = r3.compositeDisposable
            boolean r0 = r0.f492b
            if (r0 != 0) goto L13
            Ah.a r0 = r3.compositeDisposable
            r0.dispose()
        L13:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<f9.b>> r0 = r3.libraryResponse
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L2e
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<f9.b>> r0 = r3.libraryResponse
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            if (r0 == 0) goto L2e
            T r0 = r0.f40704c
            f9.b r0 = (p120f9.b) r0
            if (r0 == 0) goto L2e
            r0.release()
        L2e:
            com.apple.android.medialibrary.results.l r0 = r3.songsSearchQueryResultsIndices
            if (r0 == 0) goto L35
            r0.release()
        L35:
            Nj.r0 r0 = r3.updateCurrentPlayingItemJob
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L48
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L48
            Nj.r0 r0 = r3.updateCurrentPlayingItemJob
            if (r0 == 0) goto L48
            r0.a(r1)
        L48:
            Nj.r0 r0 = r3.updateCurrentPlayingItemStateJob
            if (r0 == 0) goto L59
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L59
            Nj.r0 r0 = r3.updateCurrentPlayingItemStateJob
            if (r0 == 0) goto L59
            r0.a(r1)
        L59:
            Nj.r0 r0 = r3.librarySectionSearchResultsJob
            if (r0 == 0) goto L6a
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L6a
            Nj.r0 r0 = r3.librarySectionSearchResultsJob
            if (r0 == 0) goto L6a
            r0.a(r1)
        L6a:
            f9.b r0 = r3.dataSource
            if (r0 == 0) goto L73
            r0.release()
            r3.dataSource = r1
        L73:
            return
    }

    public final void onDownloadedLibraryStateChanged() {
            r2 = this;
            com.apple.android.music.library.model.LibraryQueryHelper r0 = new com.apple.android.music.library.model.LibraryQueryHelper
            boolean r1 = r2.isDownloadedMusicMode
            r0.<init>(r1)
            r2.queryHelper = r0
            boolean r0 = r2.isDownloadedMusicMode
            if (r0 != 0) goto L14
            boolean r0 = r2.isHasConnectivity
            if (r0 != 0) goto L12
            goto L14
        L12:
            r0 = 0
            goto L15
        L14:
            r0 = 1
        L15:
            r2.isDisableNonOfflineContent = r0
            r2.setRefreshLayoutState()
            r2.loadData()
            return
    }

    public final void onNetworkChange() {
            r3 = this;
            gc.d r0 = p144gc.d.d()
            android.content.Context r1 = r3.getContext()
            r0.getClass()
            boolean r0 = p144gc.d.f(r1)
            r3.isHasConnectivity = r0
            boolean r1 = r3.isDownloadedMusicMode
            r2 = 0
            if (r1 != 0) goto L1b
            if (r0 != 0) goto L19
            goto L1b
        L19:
            r0 = r2
            goto L1c
        L1b:
            r0 = 1
        L1c:
            r3.isDisableNonOfflineContent = r0
            boolean r0 = r3.isReinitializeLibraryPending
            if (r0 == 0) goto L27
            r3.isReinitializeLibraryPending = r2
            r3.reinitializeLibrary()
        L27:
            return
    }

    public final void onStart() {
            r3 = this;
            r3.showContent()
            boolean r0 = r3.isArtistDetailPage()
            if (r0 == 0) goto Lc
            r3.queryArtistForFavoriteStatusById()
        Lc:
            Sh.a r0 = r3.getUpdateLibraryObserver()
            r1 = 0
            Kh.o r0 = F9.o.l(r0, r1)
            H6.d r1 = new H6.d
            r2 = 2
            r1.<init>(r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.i r0 = r0.j(r1, r2)
            Ah.a r1 = r3.compositeDisposable
            r1.c(r0)
            boolean r0 = r3.isArtistDetailPage()
            if (r0 == 0) goto L36
            r3.isLibraryArtistFetchable()
        L36:
            return
    }

    public final void onUpdateLibraryEvent(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r6) {
            r5 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r6, r0)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r5.isRefreshingLiveData
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.postValue(r1)
            int r6 = r6.f37761a
            r0 = 30
            if (r6 == r0) goto La6
            r0 = 50
            r1 = 2
            r2 = 1
            r3 = -1
            if (r6 == r0) goto L61
            r0 = 51
            if (r6 == r0) goto L5d
            r0 = 60
            if (r6 == r0) goto L59
            r0 = 61
            if (r6 == r0) goto La6
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
            if (r6 == 0) goto L33
            com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6
            long r0 = r6.q0()
            int r6 = (int) r0
            goto L34
        L33:
            r6 = r3
        L34:
            int r0 = r5.svQueryResultVersionNumber
            if (r0 == 0) goto L3e
            if (r0 == r6) goto L3e
            r5.loadData()
            return
        L3e:
            boolean r6 = r5.isDownloadedMusicMode
            if (r6 == 0) goto La5
            int r6 = r5.downloadsSvQueryResultVersionNumber
            if (r6 == r3) goto La5
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L53
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            long r0 = r0.a0()
            int r3 = (int) r0
        L53:
            if (r6 == r3) goto La5
            r5.loadData()
            return
        L59:
            r5.showError(r2)
            return
        L5d:
            r5.showError(r1)
            return
        L61:
            com.apple.android.music.library.model.LibrarySections r6 = r5.detailTypeSection
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            if (r6 != r0) goto La5
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
            r0 = 0
            if (r6 == 0) goto L74
            r4 = r6
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            goto L75
        L74:
            r4 = r0
        L75:
            if (r6 == 0) goto L7b
            com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6
            com.apple.android.medialibrary.results.h r0 = r6.f37792v
        L7b:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r6 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r4 != r6) goto La5
            if (r0 == 0) goto La5
            com.apple.android.medialibrary.results.h$a r6 = r0.f37822a
            java.util.Objects.toString(r6)
            if (r6 != 0) goto L89
            goto L91
        L89:
            int[] r0 = com.apple.android.music.library.LibraryDetailsViewModel.c.f43670b
            int r3 = r6.ordinal()
            r3 = r0[r3]
        L91:
            if (r3 == r2) goto La1
            if (r3 == r1) goto L99
            java.util.Objects.toString(r6)
            return
        L99:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r5 = r5.dismissFragmentLiveData
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r5.postValue(r6)
            return
        La1:
            r6 = 4
            r5.showError(r6)
        La5:
            return
        La6:
            r5.loadData()
            return
    }

    public final void reinitializeLibrary() {
            r4 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r4.isErrorLayoutVisibleLiveData
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.postValue(r1)
            r0 = 2132019213(0x7f14080d, float:1.9676755E38)
            java.lang.String r0 = r4.getString(r0)
            r4.showProgressLoader(r0)
            zh.m r0 = r4.getReinitializeInstanceSingle()
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            G8.w r1 = new G8.w
            r2 = 4
            r1.<init>(r4, r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            I3.u r3 = new I3.u
            r3.<init>(r4)
            r2.f40435a = r3
            com.apple.android.music.common.D0$a r4 = r2.a()
            r0.j(r1, r4)
            return
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
            r1 = this;
            int r0 = r1.pageContentType
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.apple.android.music.collection.mediaapi.controller.b.c.a(r0)
            if (r0 == 0) goto Lf
            r1.loadData()
        Lf:
            return
    }

    public final void resetSearch() {
            r2 = this;
            int r0 = r2.pageContentType
            r1 = 1
            if (r0 != r1) goto L36
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<f9.b>> r0 = r2.libraryResponse
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            r1 = 0
            if (r0 == 0) goto L15
            T r0 = r0.f40704c
            f9.b r0 = (p120f9.b) r0
            goto L16
        L15:
            r0 = r1
        L16:
            if (r0 == 0) goto L36
            com.apple.android.medialibrary.results.l r0 = r2.songsSearchQueryResultsIndices
            if (r0 == 0) goto L1f
            r0.release()
        L1f:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<f9.b>> r0 = r2.libraryResponse
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            if (r0 == 0) goto L34
            T r0 = r0.f40704c
            f9.b r0 = (p120f9.b) r0
            if (r0 == 0) goto L34
            r1 = 0
            r0.f58019X = r1
            com.apple.android.medialibrary.results.l r1 = r0.f58023c
        L34:
            r2.songsSearchQueryResultsIndices = r1
        L36:
            r2.loadData()
            return
    }

    public final void setAdapterPosition(int r1) {
            r0 = this;
            r0.adapterPosition = r1
            return
    }

    public final void setAddItemToPlaylistMode(boolean r1) {
            r0 = this;
            r0.isAddItemToPlaylistMode = r1
            return
    }

    public final void setArtworkBgColor(int r1) {
            r0 = this;
            r0.artworkBgColor = r1
            return
    }

    public final void setArtworkUrl(java.lang.String r1) {
            r0 = this;
            r0.artworkUrl = r1
            return
    }

    public final void setConnectivity(boolean r1) {
            r0 = this;
            r0.isHasConnectivity = r1
            r0.showContent()
            return
    }

    public final void setDisableArtistDetailPageHeaderLiveData(androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.disableArtistDetailPageHeaderLiveData = r2
            return
    }

    public final void setDisableNonOfflineContent(boolean r1) {
            r0 = this;
            r0.isDisableNonOfflineContent = r1
            return
    }

    public final void setDownloadedMusicMode(boolean r1) {
            r0 = this;
            r0.isDownloadedMusicMode = r1
            return
    }

    public final void setDownloadsSvQueryResultVersionNumber(int r1) {
            r0 = this;
            r0.downloadsSvQueryResultVersionNumber = r1
            return
    }

    public final void setErrorDescriptionLiveData(androidx.lifecycle.MutableLiveData<java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.errorDescriptionLiveData = r2
            return
    }

    public final void setErrorLayoutVisibleLiveData(androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.isErrorLayoutVisibleLiveData = r2
            return
    }

    public final void setErrorTitleLiveData(androidx.lifecycle.MutableLiveData<java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.errorTitleLiveData = r2
            return
    }

    public final void setFastScrollerEnabled(boolean r1) {
            r0 = this;
            r0.isFastScrollerEnabled = r1
            return
    }

    public final void setForceReloadData(boolean r1) {
            r0 = this;
            r0.forceReloadData = r1
            return
    }

    public final void setHasConnectivity(boolean r1) {
            r0 = this;
            r0.isHasConnectivity = r1
            return
    }

    public final void setHasMixedContentTypes(boolean r1) {
            r0 = this;
            r0.isHasMixedContentTypes = r1
            return
    }

    public final void setLibrarySearchAdamId(java.lang.String r1) {
            r0 = this;
            r0.librarySearchAdamId = r1
            return
    }

    public final void setPageContentType(int r1) {
            r0 = this;
            r0.pageContentType = r1
            return
    }

    public final void setPageTitle(java.lang.String r1) {
            r0 = this;
            r0.pageTitle = r1
            return
    }

    public final void setParentPidForNewPlaylists(long r1) {
            r0 = this;
            r0.parentPidForNewPlaylists = r1
            return
    }

    public final void setPidToDetail(long r1) {
            r0 = this;
            r0.pidToDetail = r1
            return
    }

    public final void setPlaybackFilterContentType(int r1) {
            r0 = this;
            r0.playbackFilterContentType = r1
            return
    }

    public final void setPlaybackFilterId(long r1) {
            r0 = this;
            r0.playbackFilterId = r1
            return
    }

    public final void setPlaylistsLoaderVisibleLiveData(androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.playlistsLoaderVisibleLiveData = r2
            return
    }

    public final void setRefreshLayoutState() {
            r1 = this;
            boolean r0 = r1.isDownloadedMusicMode
            if (r0 != 0) goto L13
            boolean r0 = r1.isAddMusicToPlaylistMode()
            if (r0 == 0) goto Lb
            goto L13
        Lb:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.refreshLayoutEnabledLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.postValue(r0)
            return
        L13:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.refreshLayoutEnabledLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.postValue(r0)
            return
    }

    public final void setSearchWordFilter(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "searchWordFilter"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = Gj.A.Q(r2)
            if (r0 != 0) goto L14
            java.lang.String r0 = r1.searchWordFilter
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L14
            return
        L14:
            r1.searchWordFilter = r2
            r1.loadData()
            return
    }

    public final void setSvQueryResultVersionNumber(int r1) {
            r0 = this;
            r0.svQueryResultVersionNumber = r1
            return
    }

    public final void setUserVisibleHint(boolean r3, android.os.Bundle r4) {
            r2 = this;
            if (r3 == 0) goto L40
            if (r4 == 0) goto L40
            java.lang.String r3 = "intent_key_library_downloaded_music"
            boolean r0 = r2.isDownloadedMusicMode
            boolean r3 = r4.getBoolean(r3, r0)
            boolean r4 = r2.isDownloadedMusicMode
            if (r3 == r4) goto L27
            if (r4 != 0) goto L19
            boolean r3 = r2.isHasConnectivity
            if (r3 != 0) goto L17
            goto L19
        L17:
            r3 = 0
            goto L1a
        L19:
            r3 = 1
        L1a:
            r2.isDisableNonOfflineContent = r3
            com.apple.android.music.library.model.LibraryQueryHelper r3 = new com.apple.android.music.library.model.LibraryQueryHelper
            r3.<init>(r4)
            r2.queryHelper = r3
            r2.loadData()
            return
        L27:
            if (r4 == 0) goto L40
            int r3 = r2.downloadsSvQueryResultVersionNumber
            r4 = -1
            if (r3 == r4) goto L40
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L3b
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            long r0 = r0.a0()
            int r4 = (int) r0
        L3b:
            if (r3 == r4) goto L40
            r2.loadData()
        L40:
            return
    }

    public final void showError(int r3) {
            r2 = this;
            if (r3 != 0) goto Lf
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.isErrorLayoutVisibleLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r2.playlistsLoaderVisibleLiveData
            r2.postValue(r0)
            return
        Lf:
            r0 = 1
            if (r3 != r0) goto L2d
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.isErrorLayoutVisibleLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.playlistsLoaderVisibleLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.String> r3 = r2.playlistLoaderTextLiveData
            r0 = 2132019213(0x7f14080d, float:1.9676755E38)
            java.lang.String r2 = r2.getString(r0)
            r3.postValue(r2)
            return
        L2d:
            r0 = 2
            if (r3 != r0) goto L44
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.isErrorLayoutVisibleLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.playlistsLoaderVisibleLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r2.errorPageButtonVisible
            r2.postValue(r0)
            return
        L44:
            r0 = 3
            r1 = 0
            if (r3 != r0) goto Lad
            r2.isLoadInProgress = r1
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.isErrorLayoutVisibleLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.postValue(r0)
            com.apple.android.music.library.model.LibrarySections r3 = r2.detailTypeSection
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            if (r3 != r0) goto L5b
            r2.customizeErrorForPlaylist()
            return
        L5b:
            boolean r3 = r2.isDownloadedMusicMode
            if (r3 == 0) goto L78
            androidx.lifecycle.MutableLiveData<java.lang.String> r3 = r2.errorTitleLiveData
            r0 = 2132018326(0x7f140496, float:1.9674955E38)
            java.lang.String r0 = r2.getString(r0)
            r3.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.String> r3 = r2.errorDescriptionLiveData
            r0 = 2132018325(0x7f140495, float:1.9674953E38)
            java.lang.String r0 = r2.getString(r0)
            r3.postValue(r0)
            goto La5
        L78:
            androidx.lifecycle.MutableLiveData<java.lang.String> r3 = r2.errorTitleLiveData
            r0 = 2132018331(0x7f14049b, float:1.9674966E38)
            java.lang.String r0 = r2.getString(r0)
            r3.postValue(r0)
            com.apple.android.music.library.model.LibrarySections r3 = r2.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            if (r3 != r0) goto L99
            androidx.lifecycle.MutableLiveData<java.lang.String> r3 = r2.errorDescriptionLiveData
            r0 = 2132018332(0x7f14049c, float:1.9674968E38)
            java.lang.String r0 = r2.getString(r0)
            r3.postValue(r0)
            goto La5
        L99:
            androidx.lifecycle.MutableLiveData<java.lang.String> r3 = r2.errorDescriptionLiveData
            r0 = 2132018329(0x7f140499, float:1.9674962E38)
            java.lang.String r0 = r2.getString(r0)
            r3.postValue(r0)
        La5:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r2.errorPageButtonVisible
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.postValue(r3)
            return
        Lad:
            r0 = 4
            if (r3 != r0) goto Lde
            r2.isLoadInProgress = r1
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.isErrorLayoutVisibleLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.String> r3 = r2.errorTitleLiveData
            r1 = 2132018660(0x7f1405e4, float:1.9675633E38)
            java.lang.String r1 = r2.getString(r1)
            r3.postValue(r1)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.errorDescriptionVisible
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r3.postValue(r1)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.errorPageButtonVisible
            r3.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.String> r3 = r2.playlistErrorButtonLabelLiveData
            r0 = 2132018683(0x7f1405fb, float:1.967568E38)
            java.lang.String r2 = r2.getString(r0)
            r3.postValue(r2)
            return
        Lde:
            r0 = 5
            if (r3 != r0) goto L103
            r2.isLoadInProgress = r1
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.isErrorLayoutVisibleLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.String> r3 = r2.errorTitleLiveData
            r0 = 2132019073(0x7f140781, float:1.967647E38)
            java.lang.String r0 = r2.getString(r0)
            r3.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.errorDescriptionVisible
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r2.errorPageButtonVisible
            r2.postValue(r0)
            return
        L103:
            r0 = 6
            if (r3 != r0) goto L133
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.isErrorLayoutVisibleLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.String> r3 = r2.errorTitleLiveData
            r1 = 2132019441(0x7f1408f1, float:1.9677217E38)
            java.lang.String r1 = r2.getString(r1)
            r3.postValue(r1)
            androidx.lifecycle.MutableLiveData<java.lang.String> r3 = r2.errorDescriptionLiveData
            java.lang.String r1 = r2.getFilterOnSearchWithNoResultsErrorDescription()
            r3.postValue(r1)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r2.errorPageButtonVisible
            r3.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.String> r3 = r2.playlistErrorButtonLabelLiveData
            r0 = 2132018665(0x7f1405e9, float:1.9675643E38)
            java.lang.String r2 = r2.getString(r0)
            r3.postValue(r2)
        L133:
            return
    }

    public final void startStation(android.app.Activity r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.detailPageArtist
            if (r1 == 0) goto L11
            r0 = 0
            com.apple.android.music.model.CollectionItemView r1 = r1.toCollectionItemView(r0)
            com.apple.android.music.player.L0.n(r2, r1)
        L11:
            return
    }

    public final void unfavoriteArtist() {
            r3 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.detailPageArtist
            r1 = 0
            if (r0 == 0) goto L9
            com.apple.android.music.model.CollectionItemView r1 = r0.toCollectionItemView(r1)
        L9:
            if (r1 == 0) goto L25
            com.apple.android.music.model.BaseContentItem r1 = (com.apple.android.music.model.BaseContentItem) r1
            r0 = 1
            com.apple.android.medialibrary.library.MediaLibrary$f r2 = com.apple.android.medialibrary.library.MediaLibrary.f.a(r0)
            F9.o.v(r1, r2, r0, r0)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.detailPageArtist
            if (r1 == 0) goto L22
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            if (r1 == 0) goto L22
            r1.setLikeState(r0)
        L22:
            r3.invalidateOptionsMenu()
        L25:
            return
    }

    public final void updateAdapterAtPos(int r2, boolean r3) {
            r1 = this;
            r0 = -1
            if (r2 == r0) goto L22
            f9.b r0 = r1.dataSource
            if (r0 == 0) goto L22
            com.apple.android.music.model.CollectionItemView r2 = r0.getItemAtIndex(r2)
            if (r2 != 0) goto Le
            goto L22
        Le:
            r2.setPlaying(r3)
            r2.getTitle()
            f9.b r2 = r1.dataSource
            if (r2 == 0) goto L1d
            r3 = 244(0xf4, float:3.42E-43)
            r2.notifyPropertyChanged(r3)
        L1d:
            f9.b r2 = r1.dataSource
            r1.invalidateStructureController(r2)
        L22:
            return
    }

    public final void updateCurrentPlayingItem(long r9, java.lang.String r11) {
            r8 = this;
            java.lang.String r0 = "newCurrentPlayingId"
            kotlin.jvm.internal.l.g(r11, r0)
            java.util.concurrent.atomic.AtomicReference<kotlin.Pair<java.lang.Long, java.lang.String>> r0 = r8.reportedPlayingTrack
            java.lang.Long r1 = java.lang.Long.valueOf(r9)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r1, r11)
            r0.set(r2)
            f9.b r0 = r8.dataSource
            if (r0 == 0) goto L3a
            u3.a r0 = androidx.lifecycle.c0.a(r8)
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            Oj.e r1 = r1.z0()
            Nj.D r2 = r8.updateCurrentPlayingItemErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.library.LibraryDetailsViewModel$p r2 = new com.apple.android.music.library.LibraryDetailsViewModel$p
            r7 = 0
            r3 = r8
            r4 = r9
            r6 = r11
            r2.<init>(r3, r4, r6, r7)
            r8 = 2
            r9 = 0
            Nj.J0 r8 = Nj.C1699g.c(r0, r1, r9, r2, r8)
            r3.updateCurrentPlayingItemJob = r8
        L3a:
            return
    }

    public final void updateCurrentPlayingItemState(boolean r5) {
            r4 = this;
            f9.b r0 = r4.dataSource
            if (r0 == 0) goto L23
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            Oj.e r1 = r1.z0()
            Nj.D r2 = r4.updateCurrentPlayingItemErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.library.LibraryDetailsViewModel$q r2 = new com.apple.android.music.library.LibraryDetailsViewModel$q
            r3 = 0
            r2.<init>(r4, r5, r3)
            r5 = 2
            Nj.J0 r5 = Nj.C1699g.c(r0, r1, r3, r2, r5)
            r4.updateCurrentPlayingItemStateJob = r5
        L23:
            return
    }

    public final void updateDownloadMusicMode(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "args"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r2.isLibraryDownloadedMusicMode()
            r1 = 0
            if (r0 == 0) goto L15
            java.lang.String r0 = "intent_key_ignore_downloadd_mode"
            boolean r3 = r3.getBoolean(r0, r1)
            if (r3 != 0) goto L15
            r1 = 1
        L15:
            r2.isDownloadedMusicMode = r1
            return
    }
}
