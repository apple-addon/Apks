package com.apple.android.music.model.extensions;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0010\u001f\n\u0002\u0010\u001e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010%\n\u0002\u0010$\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u0093\u00022\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002:\u0002\u0093\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u000f\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001dJ\u0018\u0010 \u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\b#\u0010$J\u0018\u0010&\u001a\n \u001f*\u0004\u0018\u00010%0%H\u0096\u0001¢\u0006\u0004\b&\u0010'J\u0018\u0010(\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\b(\u0010!J\u0010\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001¢\u0006\u0004\b,\u0010!J'\u0010,\u001a\t\u0018\u00010\u0006¢\u0006\u0002\b-2\u000e\u0010\u0015\u001a\n \u001f*\u0004\u0018\u00010\u00140\u0014H\u0097\u0001¢\u0006\u0004\b,\u0010.J\u0018\u0010/\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\b/\u0010!J'\u0010/\u001a\t\u0018\u00010\u0006¢\u0006\u0002\b-2\u000e\u0010\u0015\u001a\n \u001f*\u0004\u0018\u00010\u00140\u0014H\u0097\u0001¢\u0006\u0004\b/\u0010.J\u0018\u00100\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\b0\u0010!JR\u00102\u001a\n \u001f*\u0004\u0018\u00010\u00060\u000628\u00101\u001a(\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\b\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005\"\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\b2\u00103J6\u00104\u001a(\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\b\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0097\u0001¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\b6\u0010$J\u0018\u00108\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\b:\u0010$J\u0018\u0010<\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\b<\u00109J\u0018\u0010?\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020=H\u0096\u0001¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020=H\u0096\u0001¢\u0006\u0004\bA\u0010BJ\u0018\u0010C\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bC\u0010!J\u0018\u0010D\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001¢\u0006\u0004\bD\u0010!J\u0018\u0010E\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001¢\u0006\u0004\bE\u0010!J\u0018\u0010F\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001¢\u0006\u0004\bF\u0010!J\u0018\u0010G\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001¢\u0006\u0004\bG\u0010!J\u0018\u0010H\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001¢\u0006\u0004\bH\u0010!J\u0018\u0010I\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bI\u0010!J \u0010K\u001a\u00020\u000e2\u000e\u0010J\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bK\u0010\u0010J\u0010\u0010L\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\bL\u0010MJ\u0018\u0010N\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bN\u0010!J\u0010\u0010O\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\bO\u0010MJ\u0010\u0010P\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\bP\u0010MJ\u0010\u0010Q\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\bQ\u0010MJ\u0010\u0010R\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\bR\u0010$J \u0010T\u001a\u00020\u000e2\u000e\u0010S\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bT\u0010\u0010J0\u0010T\u001a\u00020\u000e2\u000e\u0010S\u001a\n \u001f*\u0004\u0018\u00010\u00060\u00062\u000e\u0010\u0015\u001a\n \u001f*\u0004\u0018\u00010\u00140\u0014H\u0096\u0001¢\u0006\u0004\bT\u0010\u0016J\u0010\u0010U\u001a\u00020=H\u0096\u0001¢\u0006\u0004\bU\u0010BJ\u0010\u0010V\u001a\u00020=H\u0096\u0001¢\u0006\u0004\bV\u0010BJ\u0018\u0010X\u001a\u00020\u000e2\u0006\u0010W\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\bX\u0010YJ\u0018\u0010[\u001a\u00020\u000e2\u0006\u0010Z\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b[\u0010YJ\u0010\u0010\\\u001a\u00020\"H\u0097\u0001¢\u0006\u0004\b\\\u0010$J\u0010\u0010]\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\b]\u0010$J\u0010\u0010^\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b^\u0010MJ\u0017\u0010`\u001a\t\u0018\u00010_¢\u0006\u0002\b-H\u0097\u0001¢\u0006\u0004\b`\u0010aJ!\u0010c\u001a\u00020\u000e2\u000f\b\u0001\u0010b\u001a\t\u0018\u00010\u0006¢\u0006\u0002\b-H\u0096\u0001¢\u0006\u0004\bc\u0010\u0010J\u0010\u0010d\u001a\u00020)H\u0097\u0001¢\u0006\u0004\bd\u0010+J\u0018\u0010f\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020)H\u0096\u0001¢\u0006\u0004\bf\u0010gJ\u0018\u0010h\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bh\u0010!J\u0018\u0010i\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bi\u0010!J \u0010k\u001a\u00020\u000e2\u000e\u0010j\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bk\u0010\u0010J\u0010\u0010l\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\bl\u0010MJ\u0010\u0010m\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\bm\u0010MJ\u0018\u0010o\u001a\u00020\u000e2\u0006\u0010n\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\bo\u0010YJ \u0010q\u001a\u00020\u000e2\u000e\u0010p\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bq\u0010\u0010J \u0010s\u001a\u00020\u000e2\u000e\u0010r\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bs\u0010\u0010J\u0010\u0010t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\bt\u0010MJ\u0010\u0010u\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\bu\u0010MJ\u0010\u0010v\u001a\u00020=H\u0096\u0001¢\u0006\u0004\bv\u0010BJ\u0010\u0010w\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\bw\u0010MJ\u0010\u0010x\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\bx\u0010MJ\u0018\u0010y\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\by\u0010!J \u0010{\u001a\u00020\u000e2\u000e\u0010z\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\b{\u0010\u0010J\u0010\u0010|\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b|\u0010MJ\u0010\u0010}\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b}\u0010MJ\u0018\u0010~\u001a\u00020\u000e2\u0006\u0010}\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b~\u0010YJ\u0010\u0010\u007f\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u007f\u0010MJ\u001b\u0010\u0081\u0001\u001a\u00020\u000e2\u0007\u0010\u0080\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b\u0081\u0001\u0010YJ\u0012\u0010\u0082\u0001\u001a\u00020\bH\u0097\u0001¢\u0006\u0005\b\u0082\u0001\u0010MJ\u0012\u0010\u0083\u0001\u001a\u00020)H\u0096\u0001¢\u0006\u0005\b\u0083\u0001\u0010+J\u001b\u0010\u0085\u0001\u001a\u00020\u000e2\u0007\u0010\u0084\u0001\u001a\u00020)H\u0096\u0001¢\u0006\u0005\b\u0085\u0001\u0010gJ\u001a\u0010\u0086\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u0086\u0001\u0010!J#\u0010\u0088\u0001\u001a\u00020\u000e2\u000f\u0010\u0087\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u0088\u0001\u0010\u0010J\u001a\u0010\u0089\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u0089\u0001\u0010!J#\u0010\u008b\u0001\u001a\u00020\u000e2\u000f\u0010\u008a\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u008b\u0001\u0010\u0010J\u001a\u0010\u008c\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u008c\u0001\u0010!J#\u0010\u008e\u0001\u001a\u00020\u000e2\u000f\u0010\u008d\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u008e\u0001\u0010\u0010J\u0012\u0010\u008f\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b\u008f\u0001\u0010$J\u001b\u0010\u0091\u0001\u001a\u00020\u000e2\u0007\u0010\u0090\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b\u0091\u0001\u00109J\u001b\u0010\u0093\u0001\u001a\u00020\u000e2\u0007\u0010\u0092\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b\u0093\u0001\u00109J\u0012\u0010\u0094\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b\u0094\u0001\u0010MJ\u001b\u0010\u0096\u0001\u001a\u00020\u000e2\u0007\u0010\u0095\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b\u0096\u0001\u0010YJ\u0012\u0010\u0097\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b\u0097\u0001\u0010$J\u001a\u0010\u0098\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u0098\u0001\u0010!J#\u0010\u009a\u0001\u001a\u00020\u000e2\u000f\u0010\u0099\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u009a\u0001\u0010\u0010J\u0012\u0010\u009b\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b\u009b\u0001\u0010$J\u0012\u0010\u009c\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b\u009c\u0001\u0010MJ#\u0010\u009e\u0001\u001a\u00020\u000e2\u000f\u0010\u009d\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00010\u0001H\u0096\u0001¢\u0006\u0005\b\u009e\u0001\u0010\fJ9\u0010¡\u0001\u001a(\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00010\u0001 \u001f*\u0013\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00010\u0001\u0018\u00010 \u00010\u009f\u0001H\u0096\u0001¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001b\u0010¤\u0001\u001a\u00020\u000e2\u0007\u0010£\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b¤\u0001\u00109J\u0012\u0010¥\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b¥\u0001\u0010$J#\u0010¦\u0001\u001a\u00020\u000e2\u000f\u0010£\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b¦\u0001\u0010\u0010J\u0019\u0010§\u0001\u001a\t\u0018\u00010\u0006¢\u0006\u0002\b-H\u0097\u0001¢\u0006\u0005\b§\u0001\u0010!J8\u0010¨\u0001\u001a(\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\b\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0096\u0001¢\u0006\u0005\b¨\u0001\u00105JA\u0010ª\u0001\u001a\u00020\u000e2-\u0010©\u0001\u001a(\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\b\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0096\u0001¢\u0006\u0005\bª\u0001\u0010\u0013J\u001d\u0010¬\u0001\u001a\f \u001f*\u0005\u0018\u00010«\u00010«\u0001H\u0096\u0001¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J&\u0010¯\u0001\u001a\u00020\u000e2\u0011\u0010®\u0001\u001a\f \u001f*\u0005\u0018\u00010«\u00010«\u0001H\u0096\u0001¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u001d\u0010²\u0001\u001a\f \u001f*\u0005\u0018\u00010±\u00010±\u0001H\u0096\u0001¢\u0006\u0006\b²\u0001\u0010³\u0001J&\u0010µ\u0001\u001a\u00020\u000e2\u0011\u0010´\u0001\u001a\f \u001f*\u0005\u0018\u00010±\u00010±\u0001H\u0096\u0001¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0012\u0010·\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b·\u0001\u0010MJ\u001b\u0010¹\u0001\u001a\u00020\u000e2\u0007\u0010¸\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b¹\u0001\u0010YJ\u001b\u0010»\u0001\u001a\u00020\u000e2\u0007\u0010º\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b»\u0001\u0010YJ\u0012\u0010¼\u0001\u001a\u00020\bH\u0097\u0001¢\u0006\u0005\b¼\u0001\u0010MJ\u0012\u0010½\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b½\u0001\u0010MJ\u001b\u0010¿\u0001\u001a\u00020\u000e2\u0007\u0010¾\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b¿\u0001\u0010YJ#\u0010Á\u0001\u001a\u00020\u000e2\u000f\u0010À\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÁ\u0001\u0010\u0010J\u001a\u0010Â\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÂ\u0001\u0010!J\u0012\u0010Ã\u0001\u001a\u00020=H\u0096\u0001¢\u0006\u0005\bÃ\u0001\u0010BJ\u001b\u0010Å\u0001\u001a\u00020\u000e2\u0007\u0010Ä\u0001\u001a\u00020=H\u0096\u0001¢\u0006\u0005\bÅ\u0001\u0010@J\u001a\u0010Æ\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÆ\u0001\u0010!J#\u0010È\u0001\u001a\u00020\u000e2\u000f\u0010Ç\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÈ\u0001\u0010\u0010J\u001a\u0010É\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÉ\u0001\u0010!J\u001a\u0010Ê\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÊ\u0001\u0010!J\u001a\u0010Ë\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bË\u0001\u0010!J\u001a\u0010Ì\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÌ\u0001\u0010!J\u001a\u0010Í\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÍ\u0001\u0010!J\u001a\u0010Î\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÎ\u0001\u0010!J\u001a\u0010Ï\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÏ\u0001\u0010!J#\u0010Ñ\u0001\u001a\u00020\u000e2\u000f\u0010Ð\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÑ\u0001\u0010\u0010J\u001a\u0010Ò\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÒ\u0001\u0010!J#\u0010Ô\u0001\u001a\u00020\u000e2\u000f\u0010Ó\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÔ\u0001\u0010\u0010J8\u0010Õ\u0001\u001a(\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\b\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0096\u0001¢\u0006\u0005\bÕ\u0001\u00105JA\u0010×\u0001\u001a\u00020\u000e2-\u0010Ö\u0001\u001a(\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\b\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0096\u0001¢\u0006\u0005\b×\u0001\u0010\u0013J\u0012\u0010Ø\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bØ\u0001\u0010MJ\u001a\u0010Ù\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÙ\u0001\u0010!J#\u0010Û\u0001\u001a\u00020\u000e2\u000f\u0010Ú\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÛ\u0001\u0010\u0010J3\u0010Û\u0001\u001a\u00020\u000e2\u000e\b\u0001\u0010Ü\u0001\u001a\u00070\u0014¢\u0006\u0002\b-2\u000e\b\u0001\u0010Ý\u0001\u001a\u00070\u0006¢\u0006\u0002\b-H\u0096\u0001¢\u0006\u0006\bÛ\u0001\u0010Þ\u0001J\u001a\u0010ß\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bß\u0001\u0010!J]\u0010â\u0001\u001aL\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00140\u0014\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*$\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00140\u0014\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u00060á\u0001¢\u0006\u0002\b-0à\u0001¢\u0006\u0002\b-H\u0097\u0001¢\u0006\u0006\bâ\u0001\u0010ã\u0001J\u0012\u0010ä\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bä\u0001\u0010MJ\u001b\u0010å\u0001\u001a\u00020\u000e2\u0007\u0010ä\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bå\u0001\u0010YJ\u001b\u0010ç\u0001\u001a\u00020\u000e2\u0007\u0010æ\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bç\u0001\u0010YJ\u0012\u0010è\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bè\u0001\u0010MJ\u001a\u0010é\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bé\u0001\u0010!J\u001b\u0010ë\u0001\u001a\u00020\u000e2\u0007\u0010ê\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bë\u0001\u00109J\u0012\u0010ì\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bì\u0001\u0010$J\u001b\u0010î\u0001\u001a\u00020\u000e2\u0007\u0010í\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bî\u0001\u00109J\u0012\u0010ï\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bï\u0001\u0010$J\u001b\u0010ñ\u0001\u001a\u00020\u000e2\u0007\u0010ð\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bñ\u0001\u0010YJ\u0012\u0010ò\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bò\u0001\u0010MJ\u0012\u0010ó\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bó\u0001\u0010MJ\u001b\u0010õ\u0001\u001a\u00020\u000e2\u0007\u0010ô\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bõ\u0001\u0010YJ\u0012\u0010ö\u0001\u001a\u00020=H\u0096\u0001¢\u0006\u0005\bö\u0001\u0010BJ\u001b\u0010ø\u0001\u001a\u00020\u000e2\u0007\u0010÷\u0001\u001a\u00020=H\u0096\u0001¢\u0006\u0005\bø\u0001\u0010@J\u001b\u0010ù\u0001\u001a\u00020\u000e2\u0007\u0010í\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bù\u0001\u00109J\u0012\u0010ú\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bú\u0001\u0010$J\u001b\u0010ü\u0001\u001a\u00020\u000e2\u0007\u0010û\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bü\u0001\u00109J\u0012\u0010ý\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bý\u0001\u0010$J\u0012\u0010þ\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bþ\u0001\u0010MJ\u001b\u0010\u0080\u0002\u001a\u00020\u000e2\u0007\u0010ÿ\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b\u0080\u0002\u0010YJ\u0012\u0010ÿ\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bÿ\u0001\u0010MJ\u0012\u0010\u0081\u0002\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b\u0081\u0002\u0010$J\u001b\u0010\u0083\u0002\u001a\u00020\u000e2\u0007\u0010\u0082\u0002\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b\u0083\u0002\u00109J\u0012\u0010\u0084\u0002\u001a\u00020=H\u0096\u0001¢\u0006\u0005\b\u0084\u0002\u0010BJ\u001b\u0010\u0085\u0002\u001a\u00020\u000e2\u0007\u0010\u0084\u0002\u001a\u00020=H\u0096\u0001¢\u0006\u0005\b\u0085\u0002\u0010@J\u0012\u0010\u0086\u0002\u001a\u00020=H\u0096\u0001¢\u0006\u0005\b\u0086\u0002\u0010BJ\u001b\u0010\u0088\u0002\u001a\u00020\u000e2\u0007\u0010\u0087\u0002\u001a\u00020=H\u0096\u0001¢\u0006\u0005\b\u0088\u0002\u0010@J&\u0010\u008b\u0002\u001a\u00020\u000e2\u0011\u0010\u008a\u0002\u001a\f \u001f*\u0005\u0018\u00010\u0089\u00020\u0089\u0002H\u0096\u0001¢\u0006\u0006\b\u008b\u0002\u0010\u008c\u0002J&\u0010\u008d\u0002\u001a\u00020\u000e2\u0011\u0010\u008a\u0002\u001a\f \u001f*\u0005\u0018\u00010\u0089\u00020\u0089\u0002H\u0096\u0001¢\u0006\u0006\b\u008d\u0002\u0010\u008c\u0002J\u001b\u0010\u008e\u0002\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0005\b\u008e\u0002\u0010\u0010J \u0010\u008e\u0002\u001a\u00020\u000e2\r\u0010\u008f\u0002\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0005\b\u008e\u0002\u0010\u0013R\u0015\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0090\u0002R!\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0091\u0002R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0092\u0002¨\u0006\u0094\u0002"}, d2 = {"Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;", "Lcom/apple/android/music/model/CollectionItemView;", "Lcom/apple/android/music/model/extensions/Delegator;", "item", "Landroidx/lifecycle/MutableLiveData;", "", "", "liveImageUrls", "", "alwaysPostImageUrls", "<init>", "(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;Z)V", "(Lcom/apple/android/music/model/CollectionItemView;)V", "imageUrl", "", "setImageUrl", "(Ljava/lang/String;)V", "urls", "setImageUrls", "([Ljava/lang/String;)V", "Lcom/apple/android/music/model/ArtworkVariantType;", "variantType", "(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V", "getDelegate", "()Lcom/apple/android/music/model/CollectionItemView;", "Landroidx/lifecycle/H;", "getLiveImageUrls", "()Landroidx/lifecycle/H;", "notifyInitialImageUrl", "()V", "notifyWithoutArtworkToken", "kotlin.jvm.PlatformType", "getCaption", "()Ljava/lang/String;", "", "getContentType", "()I", "Landroid/graphics/drawable/Drawable;", "getIconDrawable", "()Landroid/graphics/drawable/Drawable;", "getId", "", "getImageAspectRatio", "()F", "getImageUrl", "Lkotlin/jvm/internal/EnhancedNullability;", "(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;", "getImageUrlCacheKey", "getSecondaryImageUrl", "types", "getImageUrlWithEditorialType", "([Ljava/lang/String;)Ljava/lang/String;", "getImageUrls", "()[Ljava/lang/String;", "getPosition", "position", "setPosition", "(I)V", "getPositionInPlaylist", "positionInPlaylist", "setPositionInPlaylist", "", "playlistItemPersistentId", "setPlaylistItemPersistentId", "(J)V", "getPlaylistItemPersistentId", "()J", "getShortUrl", "getSubTitle", "getSecondarySubTitle", "getStationProviderName", "getTitle", "getDescription", "getUrl", "url", "setUrl", "isDownloaded", "()Z", "getLabel", "isExplicit", "isPlayableContent", "isInLibrary", "getLibraryContainerState", "cacheKey", "setImageUrlCacheKey", "getPersistentId", "getCollectionPersistentId", "inLibrary", "setInLibrary", "(Z)V", "downloaded", "setDownloaded", "getLikeState", "getPinAction", "isPinned", "Lcom/apple/android/music/model/ArtworkVariantsInfo;", "getArtworkVariantsInfo", "()Lcom/apple/android/music/model/ArtworkVariantsInfo;", "artworkVariantsInfo", "setArtworkVariantsInfo", "getProgress", "progress", "setProgress", "(F)V", "getRoomUrl", "getShortDescription", "subTitle", "setSubTitle", "isFollowing", "isLoading", "following", "setFollowing", "description", "setDescription", "title", "setTitle", "isAvailable", "isFolder", "getParentPersistentId", "isLinkExternal", "isSmart", "getRecommendationId", "recommendationId", "setRecommendationId", "isCompact", "isSmartGenius", "setIsSmartGenius", "isDividerVisible", "visible", "setDividerVisible", "isPopular", "getPopularity", "popularity", "setPopularity", "getWorkName", "workName", "setWorkName", "getMovementName", "movementName", "setMovementName", "getPieceId", "pieceId", "setPieceId", "getShowWorkAsDisplayName", "showWorkAsDisplayName", "setShowWorkAsDisplayName", "number", "setMovementNumber", "isImpressionEnabled", "enabled", "setImpressionEnabled", "getKind", "getWorkArtistName", "workArtist", "setWorkArtist", "getMovementNumber", "isGroupedCollection", "profile", "addSocialProfile", "", "", "getSocialProfiles", "()Ljava/util/Collection;", "color", "setBackgroundColor", "getBackgroundColor", "setArtworkBGColor", "getArtworkBGColor", "getArtworkJoeColors", "joeColors", "setArtworkJoeColors", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "getCoverArtworkRecipe", "()Lcom/apple/android/music/model/CoverArtworkRecipe;", "recipe", "setCoverArtworkRecipe", "(Lcom/apple/android/music/model/CoverArtworkRecipe;)V", "Lcom/apple/android/music/model/SocialProfileStatus;", "getSocialProfileFollowStatus", "()Lcom/apple/android/music/model/SocialProfileStatus;", "status", "setSocialProfileFollowStatus", "(Lcom/apple/android/music/model/SocialProfileStatus;)V", "isSharedPlaylist", "isPublic", "setSharedPlaylist", "editable", "setEditable", "isEditable", "isHiddenOnSocialProfile", "isHidden", "setHiddenOnSocialProfile", "reason", "setReason", "getReason", "getFileSize", "fileSize", "setFileSize", "getCropCode", "cropCode", "setCropCode", "getContentTitle1", "getContentBody1", "getContentTitle2", "getContentBody2", "getContentTitle3", "getContentBody3", "getSectionName", "sectionName", "setSectionName", "getSectionTitle", "sectionTitle", "setSectionTitle", "getFormerIds", "formerIds", "setFormerIds", "isPreOrder", "getCollectionId", "artworkToken", "setArtworkToken", "type", "token", "(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V", "getArtworkToken", "", "", "getAllArtworkTokens", "()Ljava/util/Map;", "isPlaying", "setPlaying", "hasExtraBackgroundColor", "setHasExtraBackgroundColor", "getHasExtraBackgroundColor", "getNameRaw", "searchWeight", "setSearchWeight", "getSearchWeight", "audioTraits", "setAudioTraits", "getAudioTraits", "IsMediaKindVideo", "setIsMediaKindVideo", "getIsMediaKindVideo", "getIsMasteredForItunes", "isMasteredForItunes", "setIsMasteredForItunes", "getReportingAdamId", "reportingAdamId", "setReportingAdamId", "setCachedAudioTraits", "getCachedAudioTraits", "audioTrait", "setDownloadedAudioTrait", "getDownloadedAudioTrait", "isArtistUploadedContent", "isFromCollaborativeContainer", "setIsFromCollaborativeContainer", "containerCollaboratorStatus", "collaboratorStatus", "setContainerCollaboratorStatus", "reactionCount", "setReactionCount", "getAssetAdamId", "assetAdamId", "setAssetAdamId", "Landroidx/databinding/h$a;", "callback", "addOnPropertyChangedCallback", "(Landroidx/databinding/h$a;)V", "removeOnPropertyChangedCallback", "post", "imageUrls", "Lcom/apple/android/music/model/CollectionItemView;", "Landroidx/lifecycle/MutableLiveData;", "Z", "Companion", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DelegatingCollectionItemView implements com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.extensions.Delegator<com.apple.android.music.model.CollectionItemView> {
    public static final com.apple.android.music.model.extensions.DelegatingCollectionItemView.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private final boolean alwaysPostImageUrls;
    private final com.apple.android.music.model.CollectionItemView item;
    private final androidx.lifecycle.MutableLiveData<java.lang.String[]> liveImageUrls;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.model.extensions.DelegatingCollectionItemView$Companion r0 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.extensions.DelegatingCollectionItemView.Companion = r0
            java.lang.String r0 = "DelegatingCollectionItemView"
            com.apple.android.music.model.extensions.DelegatingCollectionItemView.TAG = r0
            return
    }

    public DelegatingCollectionItemView(com.apple.android.music.model.CollectionItemView r8) {
            r7 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r8, r0)
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r5 = 4
            r6 = 0
            r4 = 0
            r1 = r7
            r2 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public DelegatingCollectionItemView(com.apple.android.music.model.CollectionItemView r2, androidx.lifecycle.MutableLiveData<java.lang.String[]> r3, boolean r4) {
            r1 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "liveImageUrls"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.item = r2
            r1.liveImageUrls = r3
            r1.alwaysPostImageUrls = r4
            return
    }

    public /* synthetic */ DelegatingCollectionItemView(com.apple.android.music.model.CollectionItemView r1, androidx.lifecycle.MutableLiveData r2, boolean r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.<init>(r1, r2, r3)
            return
    }

    private final void post(java.lang.String r2) {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r0 = r1.liveImageUrls
            boolean r0 = r0.hasObservers()
            if (r0 != 0) goto L13
            boolean r0 = r1.alwaysPostImageUrls
            if (r0 == 0) goto Ld
            goto L13
        Ld:
            com.apple.android.music.model.CollectionItemView r1 = r1.item
            r1.getTitle()
            return
        L13:
            if (r2 == 0) goto L1f
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r1 = r1.liveImageUrls
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.postValue(r2)
            return
        L1f:
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r1 = r1.liveImageUrls
            r2 = 0
            r1.postValue(r2)
            return
    }

    private final void post(java.lang.String[] r7) {
            r6 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r0 = r6.liveImageUrls
            boolean r0 = r0.hasObservers()
            if (r0 != 0) goto Lc
            boolean r0 = r6.alwaysPostImageUrls
            if (r0 == 0) goto Le
        Lc:
            r0 = r7
            goto L1e
        Le:
            com.apple.android.music.model.CollectionItemView r6 = r6.item
            r6.getTitle()
            r3 = 0
            r4 = 0
            r1 = 0
            r2 = 0
            r5 = 63
            r0 = r7
            p042bi.n.b0(r0, r1, r2, r3, r4, r5)
            return
        L1e:
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r6 = r6.liveImageUrls
            r6.postValue(r0)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView, androidx.databinding.h
    public void addOnPropertyChangedCallback(androidx.databinding.h.a r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.addOnPropertyChangedCallback(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void addSocialProfile(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.addSocialProfile(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int containerCollaboratorStatus() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.containerCollaboratorStatus()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> getAllArtworkTokens() {
            r1 = this;
            com.apple.android.music.model.CollectionItemView r1 = r1.item
            java.util.Map r1 = r1.getAllArtworkTokens()
            java.lang.String r0 = "getAllArtworkTokens(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getArtworkBGColor() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getArtworkBGColor()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String[] getArtworkJoeColors() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String[] r0 = r0.getArtworkJoeColors()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getArtworkToken() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getArtworkToken()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public com.apple.android.music.model.ArtworkVariantsInfo getArtworkVariantsInfo() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            com.apple.android.music.model.ArtworkVariantsInfo r0 = r0.getArtworkVariantsInfo()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getAssetAdamId() {
            r2 = this;
            com.apple.android.music.model.CollectionItemView r2 = r2.item
            long r0 = r2.getAssetAdamId()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getAudioTraits() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.getAudioTraits()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getBackgroundColor() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.getBackgroundColor()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getCachedAudioTraits() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.getCachedAudioTraits()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getCaption()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getCollectionId() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getCollectionId()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getCollectionPersistentId() {
            r2 = this;
            com.apple.android.music.model.CollectionItemView r2 = r2.item
            long r0 = r2.getCollectionPersistentId()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getContentBody1() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getContentBody1()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getContentBody2() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getContentBody2()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getContentBody3() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getContentBody3()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getContentTitle1() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getContentTitle1()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getContentTitle2() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getContentTitle2()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getContentTitle3() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getContentTitle3()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.getContentType()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public com.apple.android.music.model.CoverArtworkRecipe getCoverArtworkRecipe() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            com.apple.android.music.model.CoverArtworkRecipe r0 = r0.getCoverArtworkRecipe()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getCropCode() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getCropCode()
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.android.music.model.extensions.Delegator
    public com.apple.android.music.model.CollectionItemView getDelegate() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            return r0
    }

    @Override // com.apple.android.music.model.extensions.Delegator
    public /* bridge */ /* synthetic */ com.apple.android.music.model.CollectionItemView getDelegate() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.getDelegate()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getDescription()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getDownloadedAudioTrait() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.getDownloadedAudioTrait()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getFileSize() {
            r2 = this;
            com.apple.android.music.model.CollectionItemView r2 = r2.item
            long r0 = r2.getFileSize()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String[] getFormerIds() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String[] r0 = r0.getFormerIds()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean getHasExtraBackgroundColor() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.getHasExtraBackgroundColor()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public android.graphics.drawable.Drawable getIconDrawable() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            android.graphics.drawable.Drawable r0 = r0.getIconDrawable()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getId() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getId()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            float r0 = r0.getImageAspectRatio()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getImageUrl()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl(com.apple.android.music.model.ArtworkVariantType r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getImageUrl(r1)
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrlCacheKey() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getImageUrlCacheKey()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrlCacheKey(com.apple.android.music.model.ArtworkVariantType r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getImageUrlCacheKey(r1)
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrlWithEditorialType(java.lang.String... r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getImageUrlWithEditorialType(r1)
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String[] getImageUrls() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String[] r0 = r0.getImageUrls()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean getIsMasteredForItunes() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.getIsMasteredForItunes()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean getIsMediaKindVideo() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.getIsMediaKindVideo()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getKind() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.getKind()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getLabel() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getLabel()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getLibraryContainerState() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.getLibraryContainerState()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getLikeState() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.getLikeState()
            return r0
    }

    public final androidx.lifecycle.H<java.lang.String[]> getLiveImageUrls() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r0 = r0.liveImageUrls
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getMovementName() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getMovementName()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getMovementNumber() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.getMovementNumber()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getNameRaw() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getNameRaw()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getParentPersistentId() {
            r2 = this;
            com.apple.android.music.model.CollectionItemView r2 = r2.item
            long r0 = r2.getParentPersistentId()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem
    public long getPersistentId() {
            r2 = this;
            com.apple.android.music.model.CollectionItemView r2 = r2.item
            long r0 = r2.getPersistentId()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getPieceId() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getPieceId()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getPinAction() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.getPinAction()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getPlaylistItemPersistentId() {
            r2 = this;
            com.apple.android.music.model.CollectionItemView r2 = r2.item
            long r0 = r2.getPlaylistItemPersistentId()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public float getPopularity() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            float r0 = r0.getPopularity()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getPosition() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.getPosition()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getPositionInPlaylist() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.getPositionInPlaylist()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public float getProgress() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            float r0 = r0.getProgress()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getReason() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getReason()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getRecommendationId() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getRecommendationId()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getReportingAdamId() {
            r2 = this;
            com.apple.android.music.model.CollectionItemView r2 = r2.item
            long r0 = r2.getReportingAdamId()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getRoomUrl() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getRoomUrl()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getSearchWeight() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.getSearchWeight()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondaryImageUrl() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getSecondaryImageUrl()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondarySubTitle() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getSecondarySubTitle()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getSectionName() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getSectionName()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getSectionTitle() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getSectionTitle()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortDescription() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getShortDescription()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortUrl() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getShortUrl()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getShowWorkAsDisplayName() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            int r0 = r0.getShowWorkAsDisplayName()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public com.apple.android.music.model.SocialProfileStatus getSocialProfileFollowStatus() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            com.apple.android.music.model.SocialProfileStatus r0 = r0.getSocialProfileFollowStatus()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.util.Collection<com.apple.android.music.model.CollectionItemView> getSocialProfiles() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.util.Collection r0 = r0.getSocialProfiles()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getStationProviderName() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getStationProviderName()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getSubTitle()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getTitle()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getUrl() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getUrl()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getWorkArtistName() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getWorkArtistName()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getWorkName() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            java.lang.String r0 = r0.getWorkName()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isArtistUploadedContent() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isArtistUploadedContent()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isAvailable() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isAvailable()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isCompact() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isCompact()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isDividerVisible() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isDividerVisible()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isDownloaded() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isDownloaded()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isEditable() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isEditable()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isExplicit()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isFolder() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isFolder()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isFollowing() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isFollowing()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isFromCollaborativeContainer() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isFromCollaborativeContainer()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isGroupedCollection() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isGroupedCollection()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isHiddenOnSocialProfile() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isHiddenOnSocialProfile()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isImpressionEnabled() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isImpressionEnabled()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isInLibrary() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isInLibrary()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isLinkExternal() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isLinkExternal()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isLoading() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isLoading()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPinned() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isPinned()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPlayableContent() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isPlayableContent()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPlaying() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isPlaying()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPopular() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isPopular()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPreOrder() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isPreOrder()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isSharedPlaylist() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isSharedPlaylist()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isSmart() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isSmart()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isSmartGenius() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            boolean r0 = r0.isSmartGenius()
            return r0
    }

    public final void notifyInitialImageUrl() {
            r3 = this;
            com.apple.android.music.model.CollectionItemView r0 = r3.item
            r0.getArtworkToken()
            com.apple.android.music.model.CollectionItemView r0 = r3.item
            r0.getImageUrl()
            com.apple.android.music.model.CollectionItemView r0 = r3.item
            java.lang.String[] r0 = r0.getImageUrls()
            java.util.Arrays.toString(r0)
            com.apple.android.music.model.CollectionItemView r0 = r3.item
            java.lang.String r0 = r0.getImageUrl()
            if (r0 == 0) goto L28
            r0 = 1
            java.lang.String[] r0 = new java.lang.String[r0]
            com.apple.android.music.model.CollectionItemView r1 = r3.item
            java.lang.String r1 = r1.getImageUrl()
            r2 = 0
            r0[r2] = r1
            goto L2e
        L28:
            com.apple.android.music.model.CollectionItemView r0 = r3.item
            java.lang.String[] r0 = r0.getImageUrls()
        L2e:
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r3 = r3.liveImageUrls
            r3.postValue(r0)
            return
    }

    public final void notifyWithoutArtworkToken() {
            r1 = this;
            com.apple.android.music.model.CollectionItemView r0 = r1.item
            r0.getArtworkToken()
            com.apple.android.music.model.CollectionItemView r0 = r1.item
            r0.getImageUrl()
            com.apple.android.music.model.CollectionItemView r0 = r1.item
            java.lang.String[] r0 = r0.getImageUrls()
            java.util.Arrays.toString(r0)
            com.apple.android.music.model.CollectionItemView r0 = r1.item
            java.lang.String[] r0 = r0.getImageUrls()
            if (r0 == 0) goto L27
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r0 = r1.liveImageUrls
            com.apple.android.music.model.CollectionItemView r1 = r1.item
            java.lang.String[] r1 = r1.getImageUrls()
            r0.postValue(r1)
            return
        L27:
            com.apple.android.music.model.CollectionItemView r0 = r1.item
            java.lang.String r0 = r0.getImageUrl()
            r1.post(r0)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long reactionCount() {
            r2 = this;
            com.apple.android.music.model.CollectionItemView r2 = r2.item
            long r0 = r2.reactionCount()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView, androidx.databinding.h
    public void removeOnPropertyChangedCallback(androidx.databinding.h.a r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.removeOnPropertyChangedCallback(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkBGColor(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setArtworkBGColor(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkJoeColors(java.lang.String[] r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setArtworkJoeColors(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkToken(com.apple.android.music.model.ArtworkVariantType r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "token"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.model.CollectionItemView r1 = r1.item
            r1.setArtworkToken(r2, r3)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkToken(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setArtworkToken(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkVariantsInfo(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setArtworkVariantsInfo(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setAssetAdamId(long r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setAssetAdamId(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setAudioTraits(int r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setAudioTraits(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setBackgroundColor(int r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setBackgroundColor(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setCachedAudioTraits(int r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setCachedAudioTraits(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setContainerCollaboratorStatus(int r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setContainerCollaboratorStatus(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setCoverArtworkRecipe(com.apple.android.music.model.CoverArtworkRecipe r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setCoverArtworkRecipe(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setCropCode(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setCropCode(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setDescription(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setDescription(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setDividerVisible(boolean r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setDividerVisible(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setDownloaded(boolean r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setDownloaded(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setDownloadedAudioTrait(int r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setDownloadedAudioTrait(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setEditable(boolean r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setEditable(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setFileSize(long r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setFileSize(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setFollowing(boolean r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setFollowing(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setFormerIds(java.lang.String[] r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setFormerIds(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setHasExtraBackgroundColor(boolean r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setHasExtraBackgroundColor(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setHiddenOnSocialProfile(boolean r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setHiddenOnSocialProfile(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrl(java.lang.String r2) {
            r1 = this;
            if (r2 == 0) goto La
            com.apple.android.music.model.CollectionItemView r0 = r1.item
            r0.setImageUrl(r2)
            r1.post(r2)
        La:
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrl(java.lang.String r2, com.apple.android.music.model.ArtworkVariantType r3) {
            r1 = this;
            com.apple.android.music.model.CollectionItemView r0 = r1.item
            r0.setImageUrl(r2, r3)
            r1.post(r2)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrlCacheKey(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setImageUrlCacheKey(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrlCacheKey(java.lang.String r1, com.apple.android.music.model.ArtworkVariantType r2) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setImageUrlCacheKey(r1, r2)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrls(java.lang.String[] r2) {
            r1 = this;
            java.lang.String r0 = "urls"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.model.CollectionItemView r0 = r1.item
            r0.setImageUrls(r2)
            r1.post(r2)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImpressionEnabled(boolean r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setImpressionEnabled(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setInLibrary(boolean r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setInLibrary(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsFromCollaborativeContainer(boolean r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setIsFromCollaborativeContainer(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsMasteredForItunes(boolean r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setIsMasteredForItunes(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsMediaKindVideo(boolean r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setIsMediaKindVideo(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsSmartGenius(boolean r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setIsSmartGenius(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setMovementName(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setMovementName(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setMovementNumber(int r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setMovementNumber(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPieceId(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setPieceId(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPlaying(boolean r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setPlaying(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPlaylistItemPersistentId(long r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setPlaylistItemPersistentId(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPopularity(float r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setPopularity(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPosition(int r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setPosition(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPositionInPlaylist(int r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setPositionInPlaylist(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setProgress(float r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setProgress(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setReactionCount(long r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setReactionCount(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setReason(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setReason(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setRecommendationId(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setRecommendationId(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setReportingAdamId(long r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setReportingAdamId(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSearchWeight(int r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setSearchWeight(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSectionName(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setSectionName(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSectionTitle(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setSectionTitle(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSharedPlaylist(boolean r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setSharedPlaylist(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setShowWorkAsDisplayName(int r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setShowWorkAsDisplayName(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSocialProfileFollowStatus(com.apple.android.music.model.SocialProfileStatus r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setSocialProfileFollowStatus(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setSubTitle(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setTitle(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setTitle(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setUrl(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setUrl(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setWorkArtist(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setWorkArtist(r1)
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setWorkName(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.item
            r0.setWorkName(r1)
            return
    }
}
